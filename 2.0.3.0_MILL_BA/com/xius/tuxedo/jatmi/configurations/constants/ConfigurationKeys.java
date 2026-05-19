package com.xius.tuxedo.jatmi.configurations.constants;

public interface ConfigurationKeys
{
	//Log4j properties file name
	public static final String ALTAMIRAAGENTBUNDLE = "AltamiraAgentBundle";
	public static final String ALTAMIRA_SERVICE_METATDATA = "AltamiraServiceMetadata";
	public static final String APP_MONITOR = "appmonitor";
	public static final String ISO_ALTAMIRA_CONFIG = "ISOAltamiraConfig";
	public static final String ISO_FIELD_CONFIG = "ISOFieldConfig";
	//Common properties constants
	public static final String COMMON_ALTAMIRA_SERVER_IP   = "ALTAMIRA_SERVER_IP";
	public static final String COMMON_ALTAMIRA_SERVER_PORT = "ALTAMIRA_SERVER_PORT";
	public static final String COMMON_ALTAMIRA_AGENT_PORT  = "ALTAMIRA_AGENT_PORT";
	public static final String COMMON_LOG4J                = "LOG4J";
	public static final String COMMON_COMMIT_VARIABLE  = "DEPLOYMENT.MODE";
	public static final String COMMON_GC_SCHEDULER_PERIOD = "GC.SCHEDULER.PERIOD";

    //Domestic properties constants
	public static final String DOMESTIC_ALTAMIRA_USERNAME = "DOMESTIC_ALTAMIRA_USERNAME";
	public static final String DOMESTIC_CR_GE_MODTAR_CODESTADOFIN_VALUE = "DOMESTIC_CR_GE_MODTAR.CODESTADOFIN.VALUE";
	public static final String DOMESTIC_ALTAMIRA_CR_GE_MODTAR_CODESTADOINI_VALUE = "DOMESTIC_ALTAMIRA.CR_GE_MODTAR.CODESTADOINI.VALUE";
	public static final String DOMESTIC_CR_GE_MODTAR_CODDESTINO_VALUE= "DOMESTIC_CR_GE_MODTAR.CODDESTINO.VALUE";
    public static final String DOMESTIC_CR_GE_MODTAR_CODIDIOMA_VALUE = "DOMESTIC_CR_GE_MODTAR.CODIDIOMA.VALUE";
	public static final String DOMESTIC_PP_GA_RECARGA3_STIPO_RECARGA_DOMESTIC_VALUE = "DOMESTIC_PP_GA_RECARGA3.STIPO_RECARGA.DOMESTIC.VALUE";
	public static final String DOMESTIC_PP_GA_RECARGA3_STIPO_RECARGA_IR_VALUE = "DOMESTIC_PP_GA_RECARGA3.STIPO_RECARGA.IR.VALUE";
	public static final String DOMESTIC_CR_GE_MODTAR_CODE_USUARIO_VALUE       = "DOMESTIC_CR_GE_MODTAR.CODE_USUARIO.VALUE";
	public static final String DOMESTIC_HT_DATA_REM_SCHEDULER_PERIOD = "HT.DATA.SCHEDULER.PERIOD";
	public static final String DOMESTIC_HT_DATA_REM_RESP_AGE = "HT.DATA.REMOVER.RESPONSE.AGE";
	public static final String DOMESTIC_REVERSAL_API = "DOMESTIC_REVERSAL_API";
	public static final String DOMESTIC_IS_SPECIFIC_CALL = "DOMESTIC_IS_SPECIFIC_CALL";
	public static final String AUTO_RETRY_ENABLED = "AUTO_RETRY_ENABLED";
	
	

	//IR properties constants
	public static final String IR_OPER_USER = "OPER_USER";
	public static final String IR_PP_GA_RCCAJERO_USERS = "PP_GA_RCCAJERO_USERS";
	public static final String IR_PP_GA_ANRECSEC_USERS = "PP_GA_ANRECSEC_USERS";
	public static final String IR_RCCAJERO_CURRENCY_CODE = "RCCAJERO_CURRENCY_CODE";
	public static final String IR_RCCAJERO_DATEFORMAT = "RCCAJERO_DATEFORMAT";
	public static final String IR_RCCAJERO_CARD_NUMBER = "RCCAJERO_CARD_NUMBER";
	public static final String IR_RCCAJERO_RECHARGE_TRANS_TYPE = "RCCAJERO_RECHARGE_TRANS_TYPE";
	public static final String IR_RCCAJERO_REVERSAL_TRANS_TYPE = "RCCAJERO_REVERSAL_TRANS_TYPE";
	public static final String IR_RCCAJERO_USER_APPEN_SERIES = "RCCAJERO_USER_APPEN_SERIES";
	public static final String IR_RCCAJERO_REC_ATM_ID_ORI = "RCCAJERO_REC_ATM_ID_ORI";
	public static final String IR_RCCAJERO_CARD_BANK_CODE = "RCCAJERO_CARD_BANK_CODE";
	public static final String IR_RCCAJERO_BANK_ACCOUNT = "RCCAJERO_BANK_ACCOUNT";
	public static final String IR_RCCAJERO_ATM_ID = "RCCAJERO_ATM_ID";
	public static final String IR_RCCAJERO_CARD_TYPE = "RCCAJERO_CARD_TYPE";
	public static final String IR_RCCAJERO_BILLING_DATE = "RCCAJERO_BILLING_DATE";
	public static final String IR_STIPO_RECARGA = "STIPO_RECARGA";

	//Service MetaData constants
	public static final String SMD_SERVICE_IDS = "service.ids";

	//Application Monitor Configurations key constants

	public static final String ENABLE_APPMONITOR = "ENABLE_APPMONITOR";
    public static final String APP_NAME      = "APP_NAME";
	public static final String MODULE_NAME   = "MODULE_NAME";
	public static final String CONFIG_DIR    = "CONFIG_DIR";
	public static final String CONFIG_FILE   = "CONFIG_FILE";
	public static final String MBEAN_SERVER  = "MBEAN_SERVER";

	public static final String ALTAMIRA_TIMEZONE="ALTAMIRA_TIMEZONE";
	public static final String DEFAULT_ALTAMIRA_TIMEZONE="GMT";
    public static final String DOMESTIC_PP_GA_ANULAREC_SFLAG_VALUE="DOMESTIC_PP_GA_ANULAREC.SFLAG.VALUE";

        public static final String DOMESTIC_PP_GA_ANRECSEC_PP_GA_ANREC_FLAG_VALUE="DOMESTIC_PP_GA_ANRECSEC.PP_GA_ANREC_FLAG.VALUE";
    public static final String ISO_ALTAMIRA_SERVER_IP="ISO_ALTAMIRA_SERVER_IP";
    public static final String ISO_ALTAMIRA_SERVER_PORT="ISO_ALTAMIRA_SERVER_PORT";
    public static final String AGENT_ISO_LISTNER_PORT="AGENT_ISO_LISTNER_PORT";
    public static final String ECHO_SERVICE_SCHEDULER="ECHO_SERVICE_SCHEDULER";
    public static final String RETRY_REVERSAL_SERVICE_SCHEDULER="RETRY_REVERSAL_SERVICE_SCHEDULER";
    public static final String REVERSAL_RETRY_THREAD_POOL_SIZE="REVERSAL_RETRY_THREAD_POOL_SIZE";
    public static final String NUMBER_SECONDS_WAIT_BS_RESPONSE="NUMBER_SECONDS_WAIT_BS_RESPONSE";
    public static final String NUMBER_MILLISECONDS_DELAY="NUMBER_MILLISECONDS_DELAY";
    
    
    public static final String PROCESSING_CODE="PROCESSING_CODE";
/*    public static final String CURRENCY_CODE="CURRENCY_CODE";
    public static final String TERMINAL_DATA="TERMINAL_DATA";
*/    
    
    public static final String ISO_SERVICES_FLAG = "ISO_SERVICES_FLAG";
    public static final String TIME_OUT = "TIME_OUT";
    public static final String ISO_LOG_PATH = "ISO_LOG_PATH";
    public static final String MAX_RETRY_REVERSAL_REQUEST_COUNT = "MAX_RETRY_REVERSAL_REQUEST_COUNT";
    public static final String NETWORK_MANAGEMENT_INFORMATION_CODE = "NETWORK_MANAGEMENT_INFORMATION_CODE";
    public static final String RETRY_REVERSAL_GET_RECORDS_AGE = "RETRY_REVERSAL_GET_RECORDS_AGE";
    public static final String ISO_SERVER_LISTENER_MIN_THREAD_CNT = "ISO_SERVER_LISTENER_MIN_THREAD_CNT";
    public static final String ISO_SERVER_LISTENER_MAX_THREAD_CNT = "ISO_SERVER_LISTENER_MAX_THREAD_CNT";
    public static final String ISO_RESPONSE_PROCESS_THREAD_POOL_CNT = "ISO_RESPONSE_PROCESS_THREAD_POOL_CNT";
    public static final String ISO_MESSAGE_HEADER = "ISO_MESSAGE_HEADER";
    public static final String REQ_SEND_ATTEMPTS_CNT = "REQ_SEND_ATTEMPTS_CNT";
    
    public static final String CV = "CV";
    public static final String CODE_ENTE = "CODE_ENTE";
    public static final String DESCR_COMPANY_29 = "DESCR_COMPANY_29";
    public static final String HOST = "HOST";
    public static final String DPC = "DPC";
    public static final String STATE = "STATE";
    public static final String CEL_SEQ_NUM = "CEL_SEQ_NUM";
    public static final String AUTO_REVERSAL_REASON_ID = "AUTO_REVERSAL_REASON_ID";
    public static final String MANUAL_REVERSAL_REASON_ID = "MANUAL_REVERSAL_REASON_ID";
        
    public static final String MPAY_AUTO_REVERSAL_REASON_ID = "MPAY_AUTO_REVERSAL_REASON_ID";
    public static final String MPAY_MANUAL_REVERSAL_REASON_ID = "MPAY_MANUAL_REVERSAL_REASON_ID";
        
    public static final String N_REGS = "N_REGS";
    public static final String ULT_REG = "ULT_REG";
    public static final String ICC_NUMB = "ICC_NUMB";
    public static final String START_END_DATE_REQ = "START_END_DATE_REQ";
    public static final String BILLING_SYSTEM_TIMEOUT_VALUE = "BILLING_SYSTEM_TIMEOUT_VALUE";

    public static final String ENQUIRY_OPTIM_SERVICE_ID = "ENQUIRY_OPTIM_SERVICE_ID";
    public static final String RECHARGE_OPTIM_SERVICE_ID = "RECHARGE_OPTIM_SERVICE_ID";
    
    public static final String PORT_OUT_NOT_ALLOWED_LIST = "PORT_OUT_NOT_ALLOWED_LIST";
    public static final String PORT_OUT_NOT_ALLOWED_VALUE = "PORT_OUT_NOT_ALLOWED_VALUE";
    public static final String REVERSAL_OPTIM_SERVICE_ID = "REVERSAL_OPTIM_SERVICE_ID";

public static final String RECHARGE_PROCESSING_CODE = "RECHARGE_PROCESSING_CODE";
    public static final String REVERSAL_PROCESSING_CODE = "REVERSAL_PROCESSING_CODE";
    public static final String MODE_OF_DATA_ENTRY = "MODE_OF_DATA_ENTRY";
    public static final String CHANNEL = "CHANNEL";
    
    // 48 field
    public static final String FORMAT_CODE = "FORMAT_CODE";
    public static final String PROCESSOR = "PROCESSOR";
    public static final String TELCO = "TELCO";    
    public static final String PRODUCT = "PRODUCT";
    
    public static final String DOCUMENT_TYPE = "DOCUMENT_TYPE";
    public static final String DOCUMENT_NO = "DOCUMENT_NO";
    public static final String CORPORATE_NAME = "CORPORATE_NAME";
    public static final String RECEIPT_TYPE = "RECEIPT_TYPE";
    public static final String RECEIPT_NO = "RECEIPT_NO";
    public static final String POS_TELEPHONE_NO = "POS_TELEPHONE_NO";
    public static final String CUM = "CUM";
    public static final String STRING_CODE = "STRING_CODE";
    public static final String ACQUIRER_BIN = "ACQUIRER_BIN";

    public static final String CURR_CODE   = "CURR_CODE";
    public static final String CARD_NUMBER = "CARD_NUMBER";
    public static final String TRAN_TYPE   = "TRAN_TYPE";
    public static final String RECORIGNALATMID   = "RECORIGNALATMID";
    public static final String DISTRIBUTORID   = "DISTRIBUTORID";
    public static final String CARDBANKCODE   = "CARDBANKCODE";
    public static final String BANKACCOUNT   = "BANKACCOUNT";
    public static final String ATMID   = "ATMID";
    public static final String CARDTYPE   = "CARDTYPE";
    public static final String BILLINGDATE   = "BILLINGDATE";
    public static final String DATEFORMAT   = "DATEFORMAT";
    public static final String MEDIA_TYPE   = "MEDIA_TYPE";
    public static final String ER_REFERENCE   = "ER_REFERENCE";
    public static final String TUXEDO_JNDI_NAME = "TUXEDO_JNDI_NM";
    public static final String ALTAMIRA_AGENT_IP = "ALTAMIRA_AGENT_IP";
    public static final String ALTAMIRA_AGENT_MAXTRANS_LIMIT = "ALTAMIRA_AGENT_MAXTRANS_LIMIT";
    //public static final String ALTAMIRA_AGENT_ACTIVELIMIT = "ALTAMIRA_AGENT_ACTIVELIMIT";
    public static final String AHC_SERVICE_URL = "AHC_SERVICE_URL";
    public static final String APP_PROCESS_THREAD_POOL_CNT = "APP_PROCESS_THREAD_POOL_CNT";
    public static final String CALL_AGENT_AHC_ENABLED = "CALL_AGENT_AHC_ENABLED";
    //consultrec
    public static final String scod_moneda="scod_moneda";
	public static final String scod_estarec_in="scod_estarec_in";
	public static final String lnum_origreca="lnum_origreca";
	public static final String ascod_origreca="ascod_origreca";
	
   //for Mexico Webservice's
   public static final String BILLINGAGENT_WS = "BillingAgentWS";
   public static final String SIMFO_ERR_MSGS= "SimfonicsErrorMessages";
   public static final String PP_GA_CONBOLSAS_LN_REGS="PP_GA_CONBOLSAS_LN_REGS";
   public static final String GA_SOLBONO7_SFECHA_INI="GA_SOLBONO7_SFECHA_INI";
   public static final String GA_SOLBONO7_SFECHA_FIN="GA_SOLBONO7_SFECHA_FIN";
   public static final String GA_SOLBONO7_LNUM_DIAS="GA_SOLBONO7_LNUM_DIAS";
   public static final String GA_SOLBONO7_LNUM_HORAS="GA_SOLBONO7_LNUM_HORAS";
   public static final String GA_SOLBONO7_LCAN_BONIFICA2="GA_SOLBONO7_LCAN_BONIFICA2";
   public static final String GA_SOLBONO7_LNUM_SESIONES="GA_SOLBONO7_LNUM_SESIONES";
   public static final String CURRENCY_CODE = "CURRENCY_CODE";
   public static final String APPMONITOR_PROCESS_THREAD_POOL_SIZE = "APP_MONITOR_PROCESS_THREAD_POOL_CNT";  	
	
}