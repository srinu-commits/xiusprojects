package com.xius.tuxedo.jatmi.constants;


public class AltamiraAgentConstants {

	public static final String ALTAMIRASERVICE                  = "javaAltamiraService";
	public static final String SERVICE_ACCOUNT_INQUIRY 			= "accreq";
	public static final String SERVICE_REPLENISHMENT_ACCOUNT 	= "replacctreq";
	public static final String SERVICE_REVERSE_REPLENISHMENT 	= "revreplacctreq";
	public static final String SERVICE_PIN_REVERSAL             = "pinreversal";
	public static final String SERVICE_ROLLBACK_REVERSAL        = "rollbackreversal";
	//added by krishna D
	public static final String SERVICE_TRANSACTION_STATUS       = "transactionstatus";//this to fiind the transaction status (i.e status is PE or EJ)
	public static final String SERVICE_UNAVAILABLE              = "SERVICE_UNAVAILABLE";
	public static final String ERR_TRANS_UNDER_PROCESS          = "ERR_TRANS_UNDER_PROCESS";
	public static final String ERR_SNS                          = "ERR_SNS";
	public static final String IRSPAIN                          = "IRSPAIN";
	public static final String HASH_SYMBOL                      = "#";
	public static final String TUXCLIENT                        = "tuxClient";
	public static final String ALTAMIRA_ERROR                   = "ALTAMIRA_ERROR";
	public static final String SERVICE_METADATA_SERVICE_ID_SEPERATOR = ",";
	public static final String ALTAMIRA_AGENT_RECHARGE_RESULT    = "PMLS_AGENT-ALTAMIRA_RECHARGE_RECHARGE_RTT_";
    public static final String ALTAMIRA_AGENT_ENQUIRY_RESULT     = "PMLS_AGENT-ALTAMIRA_ENQUIRY_ENQUIRY_RTT_";
    public static final String ALTAMIRA_AGENT_REVERSAL_RESULT    = "PMLS_AGENT-ALTAMIRA_REVERSAL_REVERSAL_RTT_";
    public static final String ALTAMIRA_AGENT_PIN_REVERSAL_RESULT = "PMLS_AGENT-ALTAMIRA_PIN_REVERSAL_REVERSAL_RTT_";
    public static final String PM_CARRIER_ID                     = "1000";
    // added by Vamsi K on 15th May'08: RAMP#5338
    public static final String PARTIAL_REVERSAL					= "partialreversal";
    public static final String ANULAREC_REVERSAL				= "anularecreversal";
    public static final String RCCARJERO_REVERSAL				= "rccarjeroreversal";
    public static final String ALTAMIRA_AGENT_PARTIAL_REVERSAL_RESULT    = "PMLS_AGENT-ALTAMIRA_PARTIAL_REVERSAL_RTT_";
    public static final String ALTAMIRA_AGENT_ANULAREC_REVERSAL_RESULT    = "PMLS_AGENT-ALTAMIRA_ANULAREC_REVERSAL_RTT_";
    public static final String RECHARGE_TIMEOUT_CALLING_REVERSAL = "TimeoutCase";
    public static final String COLUMBIA_COUNTRY = "COL";
    public static final String SERVICE_RECARGA4 = "pp_ga_recarga4";

    
    //Added following for ISO related
    
    //Message Ids
    public static final String ALTAMIRA_FORMAT_ISO = "ISO";
    public static final String ALTAMIRA_FORMAT_TUXEDO = "TUXEDO";
    public static final String ALTAMIRA_FORMAT_MPAY = "MPAY";
    public static final String ISO_ECHO_REQUEST_MESSAGE_ID  = "0800";
    public static final String ISO_ECHO_RESPONSE_MESSAGE_ID = "0810";
    public static final String ISO_RECHARGE_REQUEST_MESSAGE_ID = "0200";
    public static final String ISO_RECHARGE_RESPONSE_MESSAGE_ID = "0210";
    public static final String ISO_REVERSAL_REQUEST_MESSAGE_ID = "0420";
    public static final String ISO_REVERSAL_RETRY_REQUEST_MESSAGE_ID = "0421";
    public static final String ISO_REVERSAL_OR_RETRY_RESPONSE_MESSAGE_ID = "0430";
    
    public static final String MPAY_REVERSAL_MESSAGE_ID = "0400";
    
    
    //Transaction Types
    public static final String TRANSACTION_RECHARGE = "1";
    public static final String TRANSACTION_REVERSAL = "7";
    
    //ISO Results
    public static final String RESULT_SUCCESS = "00";
    public static final String ERR_DISABLED_BS_COMMUNICATION="ERR_BS_DISABLED";
    public static final String ERR_EXCEPTION = "ERR_EXCEPTION";
    public static final String ERR_DB_ERROR = "ERR_DB_ERROR";
    public static final String ERR_RECHARGE_DETAILS_NOT_FOUND = "ERR_NOT_FOUND";
    public static final String ERR_CF ="ERR_CF";
 /*   public static final String AUTO_REVERSAL_REASON_ID = "90";
    public static final String EXP_REVERSAL_REASON_ID = "24";
 */ public static final String ERR_BS_TIMEOUT = "ERR_BS_TIMEOUT";
    public static final String ERR_ISO_ = "ERR_ISO_";
    public static final String SERVICE_PORTOUT = "SERVICE_PORTOUT";
    //CONSULTREC
    public static final String CONULTREC_INQUIRY = "consultrecreq";
    public static final String DEFAULT_APPMON_TRHEAD_POOL_SIZE   = "30";
    public static final String ALTAMIRA_AGENT_CONSULTREC_ENQUIRY_RESULT     = "PMLS_AGENT-ALTAMIRA_CONSULTREC_ENQUIRY_ENQUIRY_RTT_";
    
    //CONABO21
    public static final String SERVICE_CONABO21_INQUIRY = "conabo21accreq";
    public static final String SUSBCRIBER_SUSPENDED = "SUB_SUSPENDED";
    public static final String SUSBCRIBER_PORTOUT = "SUB_PORTOUT";
    public static final String ERR_CONABO21_SUSPENDED  = "ALT_340";
    public static final String ERR_CONABO21_PORTOUT  = "ALT_341";
    public static final String SUSBCRIBER_SUSPENDED_DESC_MSG = "Subscriber is suspended";
    public static final String SUSBCRIBER_PORTOUT_DESC_MSG = "Subscriber is ported out";
    //Simfonics Webservice
	 public static String SYSTEM_SIMFONICS = "simfonics";
	 public static final String ALTAMIRA_AGENT_SIMFONICS_WS_RESULT     = "BILLING_AGENT_SIMFONICS_WS_RTT_";
	 
	//DataPortal WebService
		public static String SYSTEM_DATAPORTAL = "dataportal";
		public static final String ALTAMIRA_AGENT_DATA_PORTAL_WS_RESULT     = "BILLING_AGENT_DATA_PORTAL_RTT_";
		
		public static final String BILLINGSYSTEM_ERROR   = "failure";
		public static final String TRANS_FAILED   = "Transaction failed";
		//public static final String DEFAULT_APPMON_TRHEAD_POOL_SIZE   = "10";
		public static final String BA_WS_CALL = "Billing Agent Web Servcie Call";
		public static final String BA_JDBC_CALL = "Billing Agent JDBC Servcie Call";
		public static String MVNO = "MVNO";
		public static String TOPUP="topuprequest";
		public static String TOPUP_REV="topupcancellation";
		public static String ASYNCH_TOPUP_REV="anularecreversal";		
		public static String PACKET_REC="packetsale";
		public static String PACKET_ENQ="validatepacket";
		
		
		
		
}
