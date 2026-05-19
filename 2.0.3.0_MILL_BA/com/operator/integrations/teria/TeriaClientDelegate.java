package com.operator.integrations.teria;

import java.net.URL;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.apache.axis.AxisFault;

import com.agent.utilities.ObjectUtility;
import com.operator.integrations.Configuarations;
import com.operator.integrations.InternalErrorCodes;
import com.operator.integrations.OperatorInterfaceDelegate;
import com.operator.integrations.OperatorsDataDAO;
import com.operator.integrations.ResponseMapping;
import com.xius.tuxedo.jatmi.constants.AgentDTOConstants;
import com.xius.tuxedo.jatmi.dto.AltamiraAgentDTO;

public class TeriaClientDelegate implements OperatorInterfaceDelegate{

	private static org.apache.log4j.Logger log = org.apache.log4j.Logger.getLogger(TeriaClientDelegate.class);
	
	TeriaPortBindingStub teriaStub=null;
	 String  errorCode=null; 
	
	public TeriaClientDelegate()
	{	
		
		log.info("Trying to Connect Teria WSDL URL....");
		
		try{
			
		TeriaServiceLocator locator=new TeriaServiceLocator();
		
		URL wsdlUrl=new URL(Configuarations.teriaConfigurations.getWsdlUrl());
		
		teriaStub= (TeriaPortBindingStub)locator.getteriaPort(wsdlUrl);		
		
		teriaStub.setTimeout(Integer.parseInt(Configuarations.teriaConfigurations.getTimeOut())*1000);
		
		log.info("Acquired  Connection Teria Server::"+teriaStub);
		
		if(teriaStub==null)
			errorCode=InternalErrorCodes.UNABLE_TO_CONNECT;
		
		}catch(Exception ex)
		{
			errorCode=InternalErrorCodes.UNABLE_TO_CONNECT;
			log.error("Error Occured While Conencting to AT&T Server");
		}
	}

	public TeriaDTO login()
	{
		TeriaDTO loginDTO = null;
		
			do{
				try
				{
						if(teriaStub!=null)
						{			
							log.info("login service....request");
		
							String result=teriaStub.login(Configuarations.teriaConfigurations.getCompany(), Configuarations.teriaConfigurations.getUserKey(), Configuarations.teriaConfigurations.getPassWord());				
							log.info("login service....response in xml::"+result);
							loginDTO = (TeriaDTO)ObjectUtility.XMLObject(TeriaDTO.class,result);
							log.info("login service....response::"+loginDTO);
		
						}else
							errorCode=InternalErrorCodes.UNABLE_TO_CONNECT;
	
			}catch(Exception ex)
			{
				log.error("Error Occured While login to Teria Server"+ex.getMessage());
				parseError(ex);
	
			}finally{
			
					if(loginDTO!=null&&loginDTO.getTicket()!=null)
					{
						TeriaConfigurations.sessionId =loginDTO.getTicket(); 		
						TeriaConfigurations.accountNo=loginDTO.getAccountNo();
						TeriaConfigurations.storeId=loginDTO.getStoreId()+"";
					}else
						try {
							Thread.sleep(5000);
						} catch (InterruptedException e) {
							// TODO Auto-generated catch block
							e.printStackTrace();
						}
					
			}
			
			}while(loginDTO==null||loginDTO.getTicket()==null);
			
			
		return loginDTO;
	}
	
	private void parseError(Exception ex)
	{
		
		errorCode=InternalErrorCodes.UNABLE_TO_CONNECT;		
		
		if(ex instanceof AxisFault)
		{
			AxisFault wse=(AxisFault)ex;
			
			if(wse.getFaultString().contains("SocketTimeoutException"))
				errorCode=InternalErrorCodes.TRANSACTION_TIMEOUT;
		}
		ex.printStackTrace();
	}
		

	@Override
	public AltamiraAgentDTO recharge(AltamiraAgentDTO altamiraAgentDTO) {
		// TODO Auto-generated method stub
		String transactionId=altamiraAgentDTO.getValue(AgentDTOConstants.TRANSID);
		//String transactionType=altamiraAgentDTO.getValue(AgentDTOConstants.TRANSTYPEID);		
		String subscriberId=altamiraAgentDTO.getValue(AgentDTOConstants.SUBSCRIBER_ID);
		//String customerAccountId=altamiraAgentDTO.getValue(AgentDTOConstants.CUSTOMER_ACCOUNT_ID);
		String amount=altamiraAgentDTO.getValue(AgentDTOConstants.PAYMENT_AMOUNT);
		String productId=altamiraAgentDTO.getValue(AgentDTOConstants.PLANENAME);		
		TeriaDTO teriaDTO = null;
		try
		{
			
			if(teriaStub!=null)
			{
				
				//teriaDTO=login();
				
				if(TeriaConfigurations.sessionId !=null)
				{
				
					log.info("Calling Teria saleRequest service....TransactionId::"+transactionId+"::SubscriberId::"+subscriberId+"::Amount::"+amount+"::SessionId::"+TeriaConfigurations.sessionId+"::productId::"+productId);
					
					String response=teriaStub.saleRequest(TeriaConfigurations.sessionId,Integer.parseInt(TeriaConfigurations.storeId), TeriaConfigurations.accountNo,Configuarations.teriaConfigurations.getExternalPrefix()+transactionId,productId, subscriberId, amount);
					
					log.info("Response from Teria saleRequest service....TransactionId::"+transactionId+"response::"+response);

					
					if(response != null  && !"".equalsIgnoreCase(response)){
						teriaDTO = (TeriaDTO)ObjectUtility.XMLObject(TeriaDTO.class,response);
						teriaDTO.setExternalId(transactionId);
						log.info("TransactionId::"+transactionId+"Recharge service....response::"+teriaDTO);
					
						String responseCode=teriaDTO.getTrnresponse();
						String responseId=teriaDTO.getTrntelcel();
						
						mapResponse(altamiraAgentDTO,responseCode,responseId);
			
						log.info("PM TransactionId::"+transactionId+"::Response Id::"+responseId+"::ResponseCode::"+responseCode);
					}else{
						log.info("PM TransactionId::"+transactionId+"Unable to Connect to Teria Server");
						
						mapResponse(altamiraAgentDTO,InternalErrorCodes.UNABLE_TO_CONNECT,null);
					}
				}else
					mapResponse(altamiraAgentDTO,InternalErrorCodes.INVALID_SESSION,null);
			}else
			{
				log.info("PM TransactionId::"+transactionId+"Unable to Connect to Teria Server");
				
				mapResponse(altamiraAgentDTO,InternalErrorCodes.UNABLE_TO_CONNECT,null);
			}
			
		}catch(Exception ex)
		{
			parseError(ex);
			
			if(InternalErrorCodes.TRANSACTION_TIMEOUT.equalsIgnoreCase(errorCode))
				transactionEnquiry(altamiraAgentDTO);
			else
				mapResponse(altamiraAgentDTO,errorCode,null);
			
			log.error(altamiraAgentDTO.getValue(AgentDTOConstants.TRANSID)+"Error Occured While saleRequest to Teria System::"+ex.getMessage());
			ex.printStackTrace();

		}		
		finally
		{
			if(InternalErrorCodes.SUCCESS.equalsIgnoreCase(altamiraAgentDTO.getValue("ERROR_NUMBER")))
				ObjectUtility.service.execute((new OperatorsDataDAO("TERIA"+","+altamiraAgentDTO.getValue("BILLING_SYSTEM_RECHARGE_TRANS_ID")+","+new SimpleDateFormat("dd/MM/yyyy HH:mm:ss").format(new Date().getTime())+","+subscriberId+","+amount+","+Configuarations.teriaConfigurations.getCurrencyId()+","+productId+","+teriaDTO.getCompanyId()+","+teriaDTO.getStoreId()+","+teriaDTO.getTerminalId()+","+Configuarations.teriaConfigurations.getExternalPrefix()+transactionId)));
		}
		return altamiraAgentDTO;
	}

	
	private AltamiraAgentDTO mapResponse(AltamiraAgentDTO altamiraAgentDTO, String errorCode,String operatorTransactionId)
	{
		   ResponseMapping mapping=Configuarations.teriaConfigurations.getResponsecodesMapping().get(errorCode);
		   
		   if(InternalErrorCodes.SUCCESS.equalsIgnoreCase(mapping.getMappedResponseCode())){
		   		altamiraAgentDTO.setValue(AgentDTOConstants.RESULT_STATUS, "Success");
		   		altamiraAgentDTO.setValue(AgentDTOConstants.BILLING_SYSTEM_RECHARGE_TRANS_ID, operatorTransactionId);
		   }
		   else
			    altamiraAgentDTO.setValue(AgentDTOConstants.RESULT_STATUS, "failure");
		   
		   altamiraAgentDTO.setValue(AgentDTOConstants.ERROR_NUMBER, mapping.getMappedResponseCode());
		   altamiraAgentDTO.setValue(AgentDTOConstants.ERROR_DESC, mapping.getMappedResponseDescription());
		   altamiraAgentDTO.setValue(AgentDTOConstants.ERROR_MSG, mapping.getMappedResponseDescription());
		   
		   return altamiraAgentDTO;
	}

	private void transactionEnquiry(AltamiraAgentDTO altamiraAgentDTO)
	{ 
		TeriaDTO teriaDTO=null;
		try
		{	
				log.info(altamiraAgentDTO.getValue(AgentDTOConstants.TRANSID)+"::SaleRequest timeout Occurs Initiating saleCheck************** ");
				log.info("Calling Teria saleCheck service request....TransactionId::"+altamiraAgentDTO.getValue(AgentDTOConstants.TRANSID)+"::SessionId::"+TeriaConfigurations.sessionId);
				teriaStub.setTimeout(Integer.parseInt(Configuarations.teriaConfigurations.getSaleCheckTimeout())*1000);

				String enquiryResponse=teriaStub.saleCheck(TeriaConfigurations.sessionId, Configuarations.teriaConfigurations.getExternalPrefix()+altamiraAgentDTO.getValue(AgentDTOConstants.TRANSID));	
				log.info(altamiraAgentDTO.getValue(AgentDTOConstants.TRANSID)+"::saleCheck  response  .............."+enquiryResponse);

				if(enquiryResponse != null  && !"".equalsIgnoreCase(enquiryResponse)){
					teriaDTO = (TeriaDTO)ObjectUtility.XMLObject(TeriaDTO.class,enquiryResponse);
					String responseCode=teriaDTO.getTrnresponse();
					String responseId=teriaDTO.getTrntelcel();
					
					log.info("saleCheck response TransactionId::"+altamiraAgentDTO.getValue(AgentDTOConstants.TRANSID)+"::responseCode::"+responseCode+"::responseId::"+responseCode);

					mapResponse(altamiraAgentDTO,responseCode,responseId);
				}
				else{
					mapResponse(altamiraAgentDTO,InternalErrorCodes.UNABLE_TO_CONNECT,null);
				}
					
					
			}
			catch(Exception ex)
			{
				parseError(ex);
				
				mapResponse(altamiraAgentDTO,errorCode,null);
				
				log.error(altamiraAgentDTO.getValue(AgentDTOConstants.TRANSID)+"Error Occured While getting saleCheck response ::"+ex.getMessage());
				ex.printStackTrace();
		
			}
	
	}

	@Override
	public AltamiraAgentDTO subscriberEnquiry(AltamiraAgentDTO altamiraAgentDTO) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public AltamiraAgentDTO packetRecharge(AltamiraAgentDTO altamiraAgentDTO) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public AltamiraAgentDTO packetReversal(AltamiraAgentDTO altamiraAgentDTO) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public AltamiraAgentDTO rechargeReversal(AltamiraAgentDTO altamiraAgentDTO) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public AltamiraAgentDTO rechargePartialReversal(AltamiraAgentDTO altamiraAgentDTO) {
		// TODO Auto-generated method stub
		return null;
	}
}
