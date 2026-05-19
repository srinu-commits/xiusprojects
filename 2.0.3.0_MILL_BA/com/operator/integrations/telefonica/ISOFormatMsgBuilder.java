package com.operator.integrations.telefonica;

import java.util.TimeZone;

import org.apache.log4j.Logger;
import org.jpos.iso.ISOField;
import org.jpos.iso.ISOMsg;

import com.operator.integrations.Configuarations;
import com.xius.tuxedo.jatmi.constants.AgentDTOConstants;
import com.xius.tuxedo.jatmi.dto.AltamiraAgentDTO;


public class ISOFormatMsgBuilder 
{
	private static Logger log = Logger.getLogger(ISOFormatMsgBuilder.class);

	
	public static ISOMsg buildRechargeRequest(AltamiraAgentDTO altamiraAgentDTO)
	{
		ISOMsg isoMsg = new ISOMsg();
		try
		{
			isoMsg.setMTI ("0200");
			String transactionType=altamiraAgentDTO.getValue(AgentDTOConstants.TRANSTYPEID);
			
			isoMsg.set(ISOFieldConstants.PROCESSING_CODE,Configuarations.config.getTransactionTypeRequestMappings().get(transactionType).getProcessingCode());

			isoMsg.set(new ISOField(ISOFieldConstants.AMOUNT,ISOUtility.getISOFormatAmount(altamiraAgentDTO.getValue(AgentDTOConstants.PAYMENT_AMOUNT))));
			isoMsg.set(new ISOField(ISOFieldConstants.TRANS_DATETIME,ISOUtility.getTodaysDate(TimeZone.getTimeZone("GMT"), "MMddhhmmss")));
			isoMsg.set(new ISOField(ISOFieldConstants.SYSTEM_TRACE_AUDIT_NUMBER,ISOUtility.generateNumber(6)));
			isoMsg.set(new ISOField(ISOFieldConstants.LOCAL_TRANS_TIME,ISOUtility.getTransactionTime()));
			isoMsg.set(new ISOField(ISOFieldConstants.LOCAL_TRANS_DATE,ISOUtility.getTransactionDate()));
			isoMsg.set(new ISOField(ISOFieldConstants.SETTLEMENT_DATE, ISOUtility.getTransactionDate()));
			isoMsg.set(new ISOField(ISOFieldConstants.CAPTURE_DATE, ISOUtility.getTransactionDate()));
			isoMsg.set(new ISOField(ISOFieldConstants.ACQUIRING_INSTITUION_ID,altamiraAgentDTO.getValue(AgentDTOConstants.POINTPURCHASE)));
			isoMsg.set(new ISOField(ISOFieldConstants.TRACK2_DATA,Configuarations.config.getTrack2data()));
			String transId=altamiraAgentDTO.getValue(AgentDTOConstants.TRANSID);
			String immediatePartnerParent=altamiraAgentDTO.getValue(AgentDTOConstants.ORIGIN);
			isoMsg.set(new ISOField(ISOFieldConstants.RRN,ISOUtility.padDelimiterToData(transId,12-transId.length(),false,"0")));
			isoMsg.set(new ISOField(ISOFieldConstants.TERMINAL_ID,ISOUtility.padDelimiterToData(altamiraAgentDTO.getValue(AgentDTOConstants.POINTPURCHASE),16-altamiraAgentDTO.getValue(AgentDTOConstants.POINTPURCHASE).length(),true," ")));
			
			isoMsg.set(new ISOField(ISOFieldConstants.CARD_ACCEPTOR_NAME_LOC,Configuarations.config.getCardAcceptorLocationName()+ISOUtility.padDelimiterToData(immediatePartnerParent,13-immediatePartnerParent.length(),true," ")+"   MX"));//constant
			isoMsg.set(new ISOField(ISOFieldConstants.ADDITIONAL_DATA,Configuarations.config.getAdditionalData()));
			isoMsg.set(new ISOField(ISOFieldConstants.TRANS_CURRENCY_CODE,"484"));
			isoMsg.set(new ISOField(ISOFieldConstants.ATM_TERMINAL_DATA,Configuarations.config.getAtmTerminalData()));
			isoMsg.set(new ISOField(ISOFieldConstants.CARD_ISSUER_AND_AUTHORIZER,Configuarations.config.getCardIssuerAndAuthorizer()));
			isoMsg.set(new ISOField(ISOFieldConstants.RECEIVING_INSTITUION_ID,Configuarations.config.getReceivingInstitutionId()));
			isoMsg.set(new ISOField(ISOFieldConstants.ACCOUNT_IDENTIFICATION_1,Configuarations.config.getAccountIdentification()));
			
			 String packetCode=altamiraAgentDTO.getValue(AgentDTOConstants.PLANENAME);
			 String subscriberId=altamiraAgentDTO.getValue(AgentDTOConstants.SUBSCRIBER_ID);
			
			isoMsg.set(new ISOField(ISOFieldConstants.TOKEN,ISOUtility.tokenFormation(subscriberId, packetCode,transactionType)));
   
			    
		}
		catch(Exception ex)
		{
			log.debug("Exception in buildRechargeRequest builder=="+ex);
			ex.printStackTrace();
		}		
		return isoMsg;
	}
	public static ISOMsg buildReversalRequest(AltamiraAgentDTO altamiraAgentDTO)
	{
		ISOMsg isoMsg = new ISOMsg();
		try
		{
			
			isoMsg.setMTI ("0420");
			String transactionType=altamiraAgentDTO.getValue(AgentDTOConstants.TRANSTYPEID);
			
			isoMsg.set(ISOFieldConstants.PROCESSING_CODE,Configuarations.config.getTransactionTypeRequestMappings().get(transactionType).getProcessingCode());

			isoMsg.set(new ISOField(ISOFieldConstants.AMOUNT,ISOUtility.getISOFormatAmount(altamiraAgentDTO.getValue(AgentDTOConstants.PAYMENT_AMOUNT))));
			isoMsg.set(new ISOField(ISOFieldConstants.TRANS_DATETIME,ISOUtility.getTodaysDate(TimeZone.getTimeZone("GMT"), "MMddhhmmss")));
			isoMsg.set(new ISOField(ISOFieldConstants.SYSTEM_TRACE_AUDIT_NUMBER,ISOUtility.generateNumber(6)));
			isoMsg.set(new ISOField(ISOFieldConstants.LOCAL_TRANS_TIME,ISOUtility.getTransactionTime()));
			isoMsg.set(new ISOField(ISOFieldConstants.LOCAL_TRANS_DATE,ISOUtility.getTransactionDate()));
			isoMsg.set(new ISOField(ISOFieldConstants.SETTLEMENT_DATE, ISOUtility.getTransactionDate()));
			isoMsg.set(new ISOField(ISOFieldConstants.CAPTURE_DATE, ISOUtility.getTransactionDate()));
			isoMsg.set(new ISOField(ISOFieldConstants.ACQUIRING_INSTITUION_ID,Configuarations.config.getAcquiringInstitutionId()));

			isoMsg.set(new ISOField(ISOFieldConstants.TRACK2_DATA,Configuarations.config.getTrack2data()));
			String transId=altamiraAgentDTO.getValue(AgentDTOConstants.TRANSID);
		    isoMsg.set(new ISOField(ISOFieldConstants.RRN,ISOUtility.padDelimiterToData(transId,12-transId.length(),false,"0")));

			isoMsg.set(new ISOField(ISOFieldConstants.TERMINAL_ID,Configuarations.config.getTerminalId()));
			isoMsg.set(new ISOField(ISOFieldConstants.CARD_ACCEPTOR_NAME_LOC,Configuarations.config.getCardAcceptorLocationName()));//constant
			isoMsg.set(new ISOField(ISOFieldConstants.ADDITIONAL_DATA,Configuarations.config.getAdditionalData()));
			isoMsg.set(new ISOField(ISOFieldConstants.TRANS_CURRENCY_CODE,"484"));
			isoMsg.set(new ISOField(ISOFieldConstants.ATM_TERMINAL_DATA,Configuarations.config.getAtmTerminalData()));
			isoMsg.set(new ISOField(ISOFieldConstants.CARD_ISSUER_AND_AUTHORIZER,Configuarations.config.getCardIssuerAndAuthorizer()));
			isoMsg.set(new ISOField(ISOFieldConstants.RECEIVING_INSTITUION_ID,Configuarations.config.getReceivingInstitutionId()));
			isoMsg.set(new ISOField(ISOFieldConstants.ACCOUNT_IDENTIFICATION_1,Configuarations.config.getAccountIdentification()));
			isoMsg.set(new ISOField(ISOFieldConstants.AUTH_ID_RESPONSE,altamiraAgentDTO.getValue(AgentDTOConstants.BILLING_SYSTEM_RECHARGE_TRANS_ID)));
			String packetCode=altamiraAgentDTO.getValue(AgentDTOConstants.PLANENAME);
			 String subscriberId=altamiraAgentDTO.getValue(AgentDTOConstants.SUBSCRIBER_ID);

			isoMsg.set(new ISOField(ISOFieldConstants.TOKEN,ISOUtility.tokenFormation(subscriberId, packetCode,transactionType)));
			
		}
					catch(Exception ex)
		{
			log.debug("Exception in buildReversalRequest builder=="+ex);
		}		
		return isoMsg;		
	}
	
	public static ISOMsg buildAutoReversalRequest(AltamiraAgentDTO altamiraAgentDTO)
	{
		ISOMsg isoMsg = new ISOMsg();
		try
		{
			
			isoMsg.setMTI ("0421");
			String transactionType=altamiraAgentDTO.getValue(AgentDTOConstants.TRANSTYPEID);
			
			isoMsg.set(ISOFieldConstants.PROCESSING_CODE,Configuarations.config.getTransactionTypeRequestMappings().get(transactionType).getProcessingCode());

			isoMsg.set(new ISOField(ISOFieldConstants.AMOUNT,ISOUtility.getISOFormatAmount(altamiraAgentDTO.getValue(AgentDTOConstants.PAYMENT_AMOUNT))));
			isoMsg.set(new ISOField(ISOFieldConstants.TRANS_DATETIME,ISOUtility.getTodaysDate(TimeZone.getTimeZone("GMT"), "MMddhhmmss")));
			isoMsg.set(new ISOField(ISOFieldConstants.SYSTEM_TRACE_AUDIT_NUMBER,ISOUtility.generateNumber(6)));
			isoMsg.set(new ISOField(ISOFieldConstants.LOCAL_TRANS_TIME,ISOUtility.getTransactionTime()));
			isoMsg.set(new ISOField(ISOFieldConstants.LOCAL_TRANS_DATE,ISOUtility.getTransactionDate()));
			isoMsg.set(new ISOField(ISOFieldConstants.SETTLEMENT_DATE, ISOUtility.getTransactionDate()));
			isoMsg.set(new ISOField(ISOFieldConstants.CAPTURE_DATE, ISOUtility.getTransactionDate()));
			isoMsg.set(new ISOField(ISOFieldConstants.ACQUIRING_INSTITUION_ID,Configuarations.config.getAcquiringInstitutionId()));

			isoMsg.set(new ISOField(ISOFieldConstants.TRACK2_DATA,Configuarations.config.getTrack2data()));
			String transId=altamiraAgentDTO.getValue(AgentDTOConstants.TRANSID);
			isoMsg.set(new ISOField(ISOFieldConstants.RRN,ISOUtility.padDelimiterToData(transId,12-transId.length(),false,"0")));
			isoMsg.set(new ISOField(ISOFieldConstants.TERMINAL_ID,Configuarations.config.getTerminalId()));
			isoMsg.set(new ISOField(ISOFieldConstants.CARD_ACCEPTOR_NAME_LOC,Configuarations.config.getCardAcceptorLocationName()));//constant
			isoMsg.set(new ISOField(ISOFieldConstants.ADDITIONAL_DATA,Configuarations.config.getAdditionalData()));
			isoMsg.set(new ISOField(ISOFieldConstants.TRANS_CURRENCY_CODE,"484"));
			isoMsg.set(new ISOField(ISOFieldConstants.ATM_TERMINAL_DATA,Configuarations.config.getAtmTerminalData()));
			isoMsg.set(new ISOField(ISOFieldConstants.CARD_ISSUER_AND_AUTHORIZER,Configuarations.config.getCardIssuerAndAuthorizer()));
			isoMsg.set(new ISOField(ISOFieldConstants.RECEIVING_INSTITUION_ID,Configuarations.config.getReceivingInstitutionId()));
			isoMsg.set(new ISOField(ISOFieldConstants.ACCOUNT_IDENTIFICATION_1,Configuarations.config.getAccountIdentification()));
			
			isoMsg.set(new ISOField(ISOFieldConstants.AUTH_ID_RESPONSE,"000000"));

			String packetCode=altamiraAgentDTO.getValue(AgentDTOConstants.PLANENAME);
			 String subscriberId=altamiraAgentDTO.getValue(AgentDTOConstants.SUBSCRIBER_ID);
			
			isoMsg.set(new ISOField(ISOFieldConstants.TOKEN,ISOUtility.tokenFormation(subscriberId, packetCode,transactionType)));

			
		}
					catch(Exception ex)
		{
			log.debug("Exception in buildReversalRequest builder=="+ex);
		}		
		return isoMsg;		
	}
}