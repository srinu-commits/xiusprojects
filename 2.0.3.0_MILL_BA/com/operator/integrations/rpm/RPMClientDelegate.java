package com.operator.integrations.rpm;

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

public class RPMClientDelegate implements OperatorInterfaceDelegate{

	private static org.apache.log4j.Logger log = org.apache.log4j.Logger.getLogger(RPMClientDelegate.class);
	
	 ServiceSoapStub rpmstub=null;
	 String  errorCode=null; 
	
	public RPMClientDelegate()
	{	
		
		log.info("Trying to Connect RPM WSDL URL....");
		
		try{
			
		ServiceLocator locator=new ServiceLocator();
		
		URL wsdlUrl=new URL(Configuarations.rpmConfiguarations.getWsdlUrl());
		
		rpmstub=(ServiceSoapStub)locator.getServiceSoap(wsdlUrl);
		
		log.info("Acquired  Connection to RPM Server::"+rpmstub);

		if(rpmstub==null)
			errorCode=InternalErrorCodes.UNABLE_TO_CONNECT;

		
		}catch(Exception ex)
		{
			errorCode=InternalErrorCodes.UNABLE_TO_CONNECT;
			log.error("Error Occured While Conencting to RPM Server");
		}
	}

	public boolean validateCredentials()
	{
		boolean isAuthenticated=false;
		try
		{
			
				log.info("***************Calling Validate Credentials request********");
			
				Credentials credentials=new Credentials();
				credentials.setClientId(Integer.parseInt(Configuarations.rpmConfiguarations.getCustomerIdentifier()));
				credentials.setStoreId(Integer.parseInt(Configuarations.rpmConfiguarations.getBranchIdentifier()));
				credentials.setPosId(Integer.parseInt(Configuarations.rpmConfiguarations.getBoxIdentifier()));
				credentials.setClerkCode(Configuarations.rpmConfiguarations.getCashierPassword());
				rpmstub.setTimeout(Integer.parseInt(Configuarations.rpmConfiguarations.getDoTransactionTimeout())*1000);

				isAuthenticated=rpmstub.validateCredentials(credentials);
				
				RPMConfiguarations.isAuthenticated=isAuthenticated;
			
				log.info("*************** Validate Credentials response********"+isAuthenticated);

		}catch(Exception ex)
		{
			log.error("Error Occured While validateCredentials to RPM Server"+ex.getMessage());
			parseError(ex);

		}
		return isAuthenticated;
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
		TransactionRequest reqeust=null;
		TransactionResponse response=null;
		String transactionType=altamiraAgentDTO.getValue(AgentDTOConstants.TRANSTYPEID);
		String transId=altamiraAgentDTO.getValue(AgentDTOConstants.TRANSID);
		String subscriberId=altamiraAgentDTO.getValue(AgentDTOConstants.SUBSCRIBER_ID);
		String customerAccountId=altamiraAgentDTO.getValue(AgentDTOConstants.CUSTOMER_ACCOUNT_ID);
		String amount=altamiraAgentDTO.getValue(AgentDTOConstants.PAYMENT_AMOUNT);
		String productId=altamiraAgentDTO.getValue(AgentDTOConstants.PLANENAME);
		
		try
		{
				log.info("Calling rpm doTransactionRetPosTrxId() service...");

				if(rpmstub!=null)
				{
					
					if(!InternalErrorCodes.UNABLE_TO_CONNECT.equalsIgnoreCase(errorCode))
					{
						
						if(RPMConfiguarations.isAuthenticated)
						{
		
							 reqeust=new TransactionRequest();
							 
							 reqeust.setClientId(Integer.parseInt(Configuarations.rpmConfiguarations.getCustomerIdentifier()));
							 reqeust.setStoreId(Integer.parseInt(Configuarations.rpmConfiguarations.getBranchIdentifier()));
							 reqeust.setPosId(Integer.parseInt(Configuarations.rpmConfiguarations.getBoxIdentifier()));
							 reqeust.setClerkCode(Configuarations.rpmConfiguarations.getCashierPassword());
							 
							 reqeust.setAmount(Double.parseDouble(amount));
							 reqeust.setPosTransactionId(Integer.parseInt(transId));
							 
							 reqeust.setReference1((String)ObjectUtility.invokedMethod(altamiraAgentDTO, "getValue", altamiraAgentDTO.getValue(AgentDTOConstants.REFERENCE1)));
							 reqeust.setReference2((String)ObjectUtility.invokedMethod(altamiraAgentDTO, "getValue", altamiraAgentDTO.getValue(AgentDTOConstants.REFERENCE2)));
							 reqeust.setReference3((String)ObjectUtility.invokedMethod(altamiraAgentDTO, "getValue", altamiraAgentDTO.getValue(AgentDTOConstants.REFERENCE3)));
							 
						   try{ reqeust.setProductId(Integer.parseInt(productId)); }catch(Exception e){log.info("Invalid Product Code only Numeric are allowed");}
							
							 rpmstub.setTimeout(Integer.parseInt(Configuarations.rpmConfiguarations.getDoTransactionTimeout())*1000);
							
							 log.info("doTransactionRetPosTrxId request Transation date::"+new Date());
							 log.info("TransactionId::"+transId);
							 log.info("TransactionType::"+transactionType);
							 log.info("SubscriberId::"+subscriberId);
							 log.info("ProductId::"+productId);
							 log.info("CustomerAccountId::"+customerAccountId);
							 log.info("Amount::"+Double.parseDouble(amount));
							 log.info("Reference1::"+reqeust.getReference1());
							 log.info("Reference2::"+reqeust.getReference2());
							 log.info("Reference3::"+reqeust.getReference3());
							 
							 response=rpmstub.doTransactionRetPosTrxId(reqeust);
							
							
							log.info("**********doTransactionRetPosTrxId() TransactionId::"+transactionId+"\n::doTransactionRetPosTrxId service....response::"+response);

							if(response!=null)
							{
								mapResponse(altamiraAgentDTO,response.getResponseCode(),response.getProviderAuthorization()+"");
								log.info("**********doTransactionRetPosTrxId() PM TransactionId::"+transactionId+"::ResponseCode::"+response.getResponseCode()+"::ResponseMessage::"+response.getResponseMessage()+"::OperatorAuthorizationId::"+response.getProviderAuthorization()+"::OperatorTransactionId::"+response.getTransactionId());
							}else
								mapResponse(altamiraAgentDTO,InternalErrorCodes.UNABLE_TO_CONNECT,null);
						
							}
							else
								mapResponse(altamiraAgentDTO,InternalErrorCodes.AUTHENTICATION_FAILED,null);
						
					}else
						mapResponse(altamiraAgentDTO,InternalErrorCodes.UNABLE_TO_CONNECT,null);
					
					
				}else
					mapResponse(altamiraAgentDTO,errorCode,null);
			
		}catch(Exception ex)
		{
			log.error("Error Occured While recharge to RPM Server::"+ex.getMessage());

			parseError(ex);
			
			if(InternalErrorCodes.TRANSACTION_TIMEOUT.equalsIgnoreCase(errorCode))
				checkTransaction(reqeust,altamiraAgentDTO);
			else
				mapResponse(altamiraAgentDTO,errorCode,null);
			
			ex.printStackTrace();

		}
		finally
		{
			if(InternalErrorCodes.SUCCESS.equalsIgnoreCase(altamiraAgentDTO.getValue("ERROR_NUMBER")))
				new OperatorsDataDAO().save("RPM"+","+reqeust.getClientId()+","+reqeust.getReference1()+","+reqeust.getReference2()+","+reqeust.getReference3()+","+response.getProviderAuthorization()+","+new SimpleDateFormat("dd/MM/yyyy HH:mm:ss").format(response.getTransactionDate().getTime())+","+reqeust.getProductId()+""+","+reqeust.getAmount()+""+","+reqeust.getPosTransactionId());
		}
		return altamiraAgentDTO;
	}
	
	
	private void checkTransaction(TransactionRequest reqeust,AltamiraAgentDTO altamiraAgentDTO)
	{
		
		int count=1;


			log.info("Check Transaction retries count::"+Configuarations.rpmConfiguarations.getCheckTransactionRetries());
			
			while(count<(Integer.parseInt(Configuarations.rpmConfiguarations.getCheckTransactionRetries())+1))
			{
				
				try
				{
			
				log.info("Retry::"+count+"*********Initiating CheckTransaction request for dotransation() timeout*******TransactionId::"+reqeust.getPosTransactionId());
				
				rpmstub.setTimeout(Integer.parseInt(Configuarations.rpmConfiguarations.getCheckTransactionTimeout())*1000);
				
				log.info("Check Transaction request Transation date::"+new Date());
				TransactionResponse response=rpmstub.checkTransaction(reqeust);
				log.info("Check Transaction responese Transation date::"+new Date());

				log.info("checkTransaction TransactionId::"+reqeust.getPosTransactionId()+"::checkTransaction() service....response::"+response);

				if(response!=null)
				{
					mapResponse(altamiraAgentDTO,response.getResponseCode(),response.getProviderAuthorization()+"");
					log.info("checkTransaction PM TransactionId::"+reqeust.getPosTransactionId()+"::ResponseCode::"+response.getResponseCode()+"::ResponseMessage::"+response.getResponseMessage()+"::OperatorTransactionId::"+response.getTransactionId());
					
					if(InternalErrorCodes.TRANSACTION_NOT_FOUND.equalsIgnoreCase(response.getResponseCode()))
					{
						int transNotFoundWiatingTime=Integer.parseInt(Configuarations.rpmConfiguarations.getRetryCheckTransactionWiatingTime()!=null?Configuarations.rpmConfiguarations.getRetryCheckTransactionWiatingTime():"0");
						
						log.info("*********waiting for configure time to retry checktransaction******"+transNotFoundWiatingTime);

						Thread.sleep(transNotFoundWiatingTime*1000);
						continue;
					}
					else 
						break;
				}else
					mapResponse(altamiraAgentDTO,InternalErrorCodes.UNABLE_TO_CONNECT,null);
				
				
				}
				catch(Exception ex)
				{
					log.info("Check Transaction response Transation date::"+new Date());
					parseError(ex);
					
					mapResponse(altamiraAgentDTO,errorCode,null);
					
					log.error("Error Occured While recharge to RPM Server::"+ex.getMessage());
					ex.printStackTrace();
			
				}
				
				count++;

			}
		
	}

	
	private AltamiraAgentDTO mapResponse(AltamiraAgentDTO altamiraAgentDTO, String errorCode,String operatorTransactionId)
	{
		   ResponseMapping mapping=Configuarations.rpmConfiguarations.getResponsecodesMapping().get(errorCode);
		   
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
	
	
	
	
	/*
	 * 
	 *  log.info("******retry checkTransaction TransactionId::"+reqeust.getPosTransactionId()+"::checkTransaction() service....response::"+response);
	
						 
						 	if(response!=null)
							{
								mapResponse(altamiraAgentDTO,response.getResponseCode(),response.getTransactionId()+"");
								log.info("checkTransaction PM TransactionId::"+reqeust.getPosTransactionId()+"::ResponseCode::"+response.getResponseCode()+"::ResponseMessage::"+response.getResponseMessage()+"::OperatorTransactionId::"+response.getTransactionId());
							}else
								mapResponse(altamiraAgentDTO,InternalErrorCodes.UNABLE_TO_CONNECT,null);
	
	 */
	
	
	
}
