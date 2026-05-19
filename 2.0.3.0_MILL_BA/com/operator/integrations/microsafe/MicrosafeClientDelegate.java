package com.operator.integrations.microsafe;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.StringTokenizer;

import org.apache.log4j.Logger;
import org.json.JSONObject;

import com.agent.utilities.InitiateAll;
import com.operator.integrations.Configuarations;
import com.operator.integrations.InternalErrorCodes;
import com.operator.integrations.OperatorInterfaceDelegate;
import com.operator.integrations.ResponseMapping;
import com.xius.tuxedo.jatmi.constants.AgentDTOConstants;
import com.xius.tuxedo.jatmi.dto.AltamiraAgentDTO;



public class MicrosafeClientDelegate implements OperatorInterfaceDelegate{

	private static Logger Log=Logger.getLogger(MicrosafeClientDelegate.class);
	@Override
	public AltamiraAgentDTO recharge(AltamiraAgentDTO altamiraAgentDTO) {
		// TODO Auto-generated method stub
		
		JSONObject requestJson = new JSONObject();
		RestClient client=new RestClient();
		JSONObject responseJson=null;
 	    try {
 	    	
 			String transactionType=altamiraAgentDTO.getValue(AgentDTOConstants.TRANSTYPEID);
			String transId=altamiraAgentDTO.getValue(AgentDTOConstants.TRANSID);
			String subscriberId=altamiraAgentDTO.getValue(AgentDTOConstants.SUBSCRIBER_ID);
			String customerAccountId=altamiraAgentDTO.getValue(AgentDTOConstants.CUSTOMER_ACCOUNT_ID);
			String amount=altamiraAgentDTO.getValue(AgentDTOConstants.PAYMENT_AMOUNT);
			String skuprefix=null;
			String skusuffix=null;
 			System.out.println("TransactionType::"+transactionType);
 			System.out.println("TransactionId::"+transId);
 			System.out.println("subscriberId::"+subscriberId);
 			System.out.println("packetCode::"+altamiraAgentDTO.getValue(AgentDTOConstants.PLANENAME));
 			System.out.println("customerAccountId::"+altamiraAgentDTO.getValue(AgentDTOConstants.CUSTOMER_ACCOUNT_ID));
 			
 			
 			if(altamiraAgentDTO.getValue(AgentDTOConstants.PLANENAME)!=null)
 			{
 				StringTokenizer tokens=new StringTokenizer(altamiraAgentDTO.getValue(AgentDTOConstants.PLANENAME),"|");
 				skuprefix=tokens.hasMoreTokens()?tokens.nextToken():null;
 				skusuffix=tokens.hasMoreTokens()?tokens.nextToken():null;
 			}

 	    	requestJson.put("id", Integer.parseInt(Configuarations.microsafeConfiguarations.getTransactionTypeServiceMapping().get(transactionType).getServiceId()));
 	    	
 	    	String serviceName=Configuarations.microsafeConfiguarations.getTransactionTypeServiceMapping().get(transactionType).getServiceName();
 	    	
 	    	if(serviceName!=null&& serviceName.length()>0)
 	    		requestJson.put("id_str", serviceName);
 	    	
 	    	requestJson.put("version", Configuarations.microsafeConfiguarations.getVersion());
 	    	requestJson.put("idProduct", skuprefix);
 	    	requestJson.put("idService", skusuffix);
 	    	requestJson.put("account", customerAccountId!=null&&customerAccountId.length()>0?customerAccountId:subscriberId);
 	    	requestJson.put("amount", amount);
 	    	requestJson.put("requestTime", new SimpleDateFormat("yyMMddHHmmss").format(new Date()));
 	    	requestJson.put("format", Configuarations.microsafeConfiguarations.getTransactionTypeServiceMapping().get(transactionType).getFormat());
 	    	requestJson.put("clientTransactionId", transId);
 	    	//requestJson.put("Type","card");
			
 	    	responseJson=client.getResponse(requestJson);
 	    	
 	    	System.out.println("Response::"+responseJson);
 	    	
 	    	if(responseJson==null)
 	    		mapResponse(altamiraAgentDTO,InternalErrorCodes.UNABLE_TO_CONNECT,null);
 	    	else
 	    	{
 	    		String transactionId=null;
			
 	    		try{transactionId=responseJson.getString("idTransaction");}catch(Exception ex){};
 	    		mapResponse(altamiraAgentDTO,responseJson.getString("responseCode"),transactionId);
 	    	}
			
 	   } catch (Exception e) {
			// TODO Auto-generated catch blocko
			e.printStackTrace();
			mapResponse(altamiraAgentDTO,InternalErrorCodes.GENERAL_ERROR,null);
		}
		
		return altamiraAgentDTO;
	}

	
	private AltamiraAgentDTO mapResponse(AltamiraAgentDTO altamiraAgentDTO, String errorCode,String operatorTransactionId)
	{
		   ResponseMapping mapping=Configuarations.microsafeConfiguarations.getResponsecodesMapping().get(errorCode);
		   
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
		Log.info("subscriberEnquiry Called"+altamiraAgentDTO);
		System.out.println("Hit");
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
