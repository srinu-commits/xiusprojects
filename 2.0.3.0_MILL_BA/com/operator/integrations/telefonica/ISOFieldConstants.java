package com.operator.integrations.telefonica;

public class ISOFieldConstants {
	
	//AUTHORIZE MANDATORY FIELDS
	public static final int SECONDARY_BIT_MAP=1;
	public static final int MESSAGE_TYPE_ID 			= 0;

	public static final int PROCESSING_CODE=3;
	public static final int AMOUNT=4;
	public static final int TRANS_DATETIME=7;
	public static final int SYSTEM_TRACE_AUDIT_NUMBER	= 11;
	public static final int LOCAL_TRANS_TIME=12;
	public static final int LOCAL_TRANS_DATE=13;
	public static final int CAPTURE_DATE=17;
	public static final int POINT_SERVICE_ENTRY_MODE=22;
	public static final int NETWORK_INTERNATIONAL_ID	= 24;

	public static final int ACQUIRING_INSTITUION_ID		= 32;

	public static final int TRACK2_DATA=35;
	public static final int RRN=37;								
	public static final int TERMINAL_ID=41;						
	public static final int CARD_ACCEPTOR_NAME_LOC=43;
	public static final int ADDITIONAL_DATA=48;					
	public static final int TRANS_CURRENCY_CODE=49;	
	public static final int ATM_TERMINAL_DATA=60;
	public static final int CARD_ISSUER_AND_AUTHORIZER=61;
	public static final int POS_ADDITIONAL_DATA=63;	
	public static final int RECEIVING_INSTITUION_ID=100;
	public static final int ACCOUNT_IDENTIFICATION_1=102;
	public static final int TOKEN=126;
	
	//REVERSAL MANDATORY PARAMETERS
	public static final int AUTH_ID_RESPONSE=38;				
	public static final int SETTLEMENT_DATE=15;
	public static final int ORGINAL_DATA_ELEMENTS=90;
	public static final int RESPONSE_CODE=39;


	
	
	
	
	
	
	
	
	
}
