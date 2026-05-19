package com.operator.integrations.att;

import java.net.URL;
import javax.xml.namespace.QName;
import org.apache.axis.AxisFault;
import org.apache.axis.message.MessageElement;

import com.agent.utilities.ObjectUtility;
import com.operator.integrations.Configuarations;
import com.operator.integrations.InternalErrorCodes;
import com.operator.integrations.OperatorInterfaceDelegate;
import com.operator.integrations.OperatorsDataDAO;
import com.operator.integrations.ResponseMapping;
import com.xius.tuxedo.jatmi.constants.AgentDTOConstants;
import com.xius.tuxedo.jatmi.dto.AltamiraAgentDTO;

public class ATTClientDelegate implements OperatorInterfaceDelegate,Runnable{

	private static org.apache.log4j.Logger log = org.apache.log4j.Logger.getLogger(ATTClientDelegate.class);
	
	 WSTDSTSoapStub attstub=null;
	 String  errorCode=null; 
	 AltamiraAgentDTO rechargeRequestDTO=null;
	
	public ATTClientDelegate()
	{	
		loadStub();
	}

	
	public ATTClientDelegate(AltamiraAgentDTO rechargeRequestDTO)
	{
		this.rechargeRequestDTO=rechargeRequestDTO;
		loadStub();
	}
		
	private void loadStub()
	{
		log.info("Trying to Connect AT&T WSDL URL....");
		
		try{
			
		WSTDSTLocator locator=new WSTDSTLocator();
		
		URL wsdlUrl=new URL(Configuarations.attConfigurations.getWsdlUrl());
		
		attstub=(WSTDSTSoapStub)locator.getWSTDSTSoap(wsdlUrl);
		
		attstub.setTimeout(Integer.parseInt(Configuarations.attConfigurations.getTimeOut())*1000);
		
		
		log.info("Acquired  Connection AT&T Server::"+attstub);
		
		if(attstub==null)
			errorCode=InternalErrorCodes.UNABLE_TO_CONNECT;
		
		}catch(Exception ex)
		{
			errorCode=InternalErrorCodes.UNABLE_TO_CONNECT;
			log.error("Error Occured While Conencting to AT&T Server");
		}
	}

	
	public String login(String tranasactionId)
	{
		String sessionId=null;
		
		try
		{
			
			
			if(attstub!=null)
			{
				log.info("Calling login service....TransactionId::"+tranasactionId);
				
				LGNResponseLGNResult response=attstub.LGN(Configuarations.attConfigurations.getUserKey(), Configuarations.attConfigurations.getPassWord(), tranasactionId);
				
				log.info("login service....response::"+response);
			
				sessionId=response.get_any()[1].getChildElement(new QName("NewDataSet")).getChildElement(new QName("LogID")).getChildElement(new QName("SessionId")).getValue();
				
				log.info("PM TransactionId::"+tranasactionId+"::SessionId::"+sessionId);
				
				
				try{
					Long session=Long.parseLong(sessionId);
					
					if(session==0)
						sessionId=null;
				}catch(Exception ex){}
			}else
				errorCode=InternalErrorCodes.UNABLE_TO_CONNECT;

		}catch(Exception ex)
		{
			log.error("Error Occured While login to AT&T Server"+ex.getMessage());
			parseError(ex);

		}
		return sessionId;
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
		String sessionId=null; 
		try
		{
			
			if(attstub!=null)
			{
				
				sessionId=login(transactionId);
				
				if(sessionId!=null)
				{
					log.info("Calling airtime TRQ service....TransactionId::"+transactionId+"::SubscriberId::"+altamiraAgentDTO.getValue(AgentDTOConstants.SUBSCRIBER_ID)+"::Carrier::"+altamiraAgentDTO.getValue(AgentDTOConstants.MVNO)+"::Amount::"+altamiraAgentDTO.getValue(AgentDTOConstants.PAYMENT_AMOUNT)+"::SessionId::"+sessionId);
					
					TRQResponseTRQResult response=attstub.TRQ(Configuarations.attConfigurations.getUserKey(),altamiraAgentDTO.getValue(AgentDTOConstants.SUBSCRIBER_ID),altamiraAgentDTO.getValue(AgentDTOConstants.MVNO),altamiraAgentDTO.getValue(AgentDTOConstants.PAYMENT_AMOUNT),sessionId );
					
					
					log.info("TransactionId::"+transactionId+"Recharge service....response::"+response);
				
					MessageElement element=response.get_any()[1].getChildElement(new QName("NewDataSet")).getChildElement(new QName("DsAbono"));
					
					String responseCode=element.getChildElement(new QName("ResponseCode")).getValue();
					String responseId=element.getChildElement(new QName("ResponseId")).getValue();
					
					mapResponse(altamiraAgentDTO,responseCode,responseId);
		
					log.info("PM TransactionId::"+transactionId+"::Response Id::"+responseId+"::ResponseCode::"+responseCode);
				}else
					mapResponse(altamiraAgentDTO,errorCode,null);
			}else
			{
				log.info("PM TransactionId::"+transactionId+"Unable to Connect to ATT Server");
				
				mapResponse(altamiraAgentDTO,InternalErrorCodes.UNABLE_TO_CONNECT,null);
			}
			
		}catch(Exception ex)
		{
			parseError(ex);
			mapResponse(altamiraAgentDTO,errorCode,null);
			
			log.error("Error Occured While recharge to AT&T Server::"+ex.getMessage());
			ex.printStackTrace();

		}finally
		{
			//calling autoreversal for no response or timeout case
			if(Configuarations.attConfigurations.isAutoReversalEnable() && InternalErrorCodes.TRANSACTION_TIMEOUT.equalsIgnoreCase(errorCode))
			{
				log.info("****************Timeout Occured Auto Reversal  is fired****************TransactionId::"+transactionId+"::SessionId::"+sessionId);
			
				new OperatorsDataDAO().save("ATT"+","+transactionId+","+Configuarations.attConfigurations.getUserKey()+","+altamiraAgentDTO.getValue(AgentDTOConstants.SUBSCRIBER_ID)+","+altamiraAgentDTO.getValue(AgentDTOConstants.MVNO)+","+altamiraAgentDTO.getValue(AgentDTOConstants.PAYMENT_AMOUNT)+","+sessionId +","+errorCode);
		
				AltamiraAgentDTO rechargeDTO=null;
				try {
					rechargeDTO=(AltamiraAgentDTO)altamiraAgentDTO.clone();
					rechargeDTO.setValue(AgentDTOConstants.RECHARGE_SESSION_ID,sessionId);
				}catch(Exception e){}
				
				ObjectUtility.service.execute(new ATTClientDelegate(rechargeDTO));

			}
			
			
			if(attstub!=null&& sessionId!=null)
				ObjectUtility.service.execute(new Logout(attstub, sessionId, transactionId));
		}
		
		return altamiraAgentDTO;
	}


	private AltamiraAgentDTO mapResponse(AltamiraAgentDTO altamiraAgentDTO, String errorCode,String operatorTransactionId)
	{
		   ResponseMapping mapping=Configuarations.attConfigurations.getResponsecodesMapping().get(errorCode);
		   
		   if(InternalErrorCodes.SUCCESS.equalsIgnoreCase(mapping.getMappedResponseCode())){
		   		   altamiraAgentDTO.setValue(AgentDTOConstants.RESULT_STATUS, "Success");
		   		altamiraAgentDTO.setValue(AgentDTOConstants.BILLING_SYSTEM_RECHARGE_TRANS_ID, operatorTransactionId);
		   		altamiraAgentDTO.setValue(AgentDTOConstants.BILLING_SYSTEM_RECHARGE_TRANS_ID, operatorTransactionId);
		   }
		   else
			    altamiraAgentDTO.setValue(AgentDTOConstants.RESULT_STATUS, "failure");
		   
		   altamiraAgentDTO.setValue(AgentDTOConstants.ERROR_NUMBER, mapping.getMappedResponseCode());
		   altamiraAgentDTO.setValue(AgentDTOConstants.ERROR_DESC, mapping.getMappedResponseDescription());
		   altamiraAgentDTO.setValue(AgentDTOConstants.ERROR_MSG, mapping.getMappedResponseDescription());
		   
		   return altamiraAgentDTO;
	}
	
	private AltamiraAgentDTO autoReversal() {
		
		// TODO Auto-generated method stub
		String transactionId=null;
		String sessionId=null; 
		String responseCode=null;
		String responseId=null;
		try
		{
			transactionId=rechargeRequestDTO.getValue(AgentDTOConstants.TRANSID);
			
			if(attstub!=null)
			{
				
				sessionId=login(transactionId);
				
				if(sessionId!=null)
				{
					log.info("Calling autoReversal TRS service....TransactionId::"+transactionId+"::SubscriberId::"+rechargeRequestDTO.getValue(AgentDTOConstants.SUBSCRIBER_ID)+"::Carrier::"+rechargeRequestDTO.getValue(AgentDTOConstants.MVNO)+"::Amount::"+rechargeRequestDTO.getValue(AgentDTOConstants.PAYMENT_AMOUNT)+"::SessionId::"+sessionId);
					
					TRSResponseTRSResult response=attstub.TRS(Configuarations.attConfigurations.getUserKey(),rechargeRequestDTO.getValue(AgentDTOConstants.SUBSCRIBER_ID),rechargeRequestDTO.getValue(AgentDTOConstants.MVNO),rechargeRequestDTO.getValue(AgentDTOConstants.PAYMENT_AMOUNT),rechargeRequestDTO.getValue(AgentDTOConstants.RECHARGE_SESSION_ID),rechargeRequestDTO.getValue(AgentDTOConstants.ERROR_NUMBER),sessionId );
					
					log.info("TransactionId::"+transactionId+"Autoreversal service....response::"+response);
				
					MessageElement element=response.get_any()[1].getChildElement(new QName("NewDataSet")).getChildElement(new QName("DsReverso"));
					
					responseCode=element.getChildElement(new QName("ResponseCode")).getValue();
					responseId=element.getChildElement(new QName("ResponseId")).getValue();
					
					mapResponse(rechargeRequestDTO,responseCode,responseId);
		
					log.info("PM TransactionId::"+transactionId+"::Response Id::"+responseId+"::ResponseCode::"+responseCode);
				}else
					mapResponse(rechargeRequestDTO,errorCode,null);
			}else
			{
				log.info("PM TransactionId::"+transactionId+"Unable to Connect to ATT Server");
				
				mapResponse(rechargeRequestDTO,InternalErrorCodes.UNABLE_TO_CONNECT,null);
			}
			
		}catch(Exception ex)
		{
			parseError(ex);
			mapResponse(rechargeRequestDTO,errorCode,null);
			
			log.error("Error Occured While recharge to AT&T Server::"+ex.getMessage());
			ex.printStackTrace();

		}finally
		{	
			String status="R";//retry
			
			if(Configuarations.attConfigurations.getAutoReversalRetryStopErrorCodes().contains(responseCode)||Configuarations.attConfigurations.getAutoReversalRetryMaxCount().equalsIgnoreCase(rechargeRequestDTO.getValue(AgentDTOConstants.RETRY_COUNT)))
			{
				status="C";//completed
			}
				new OperatorsDataDAO().updateATTAutoReversalData(transactionId,status,responseCode);
			
			if(attstub!=null&& sessionId!=null)
				ObjectUtility.service.execute(new Logout(attstub, sessionId, transactionId));
		}
		
		return rechargeRequestDTO;
 
	}
	
	@Override
	public void run() {
		// TODO Auto-generated method stub
		autoReversal();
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
