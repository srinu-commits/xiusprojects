package com.xius.tuxedo.jatmi.constants;

import java.util.ArrayList;

public class AgentDTOConstants {
	//Input Params
	public static String TRANSID = "TRANSID";
	public static String ISASYNCHRONOUSRECHARGE = "ISASYNCHRONOUSRECHARGE";
	public static String NO_OF_DAYS = "NO_OF_DAYS";
	public static String PAYMENT_AMOUNT = "PAYMENT_AMOUNT"; // For recharge amount and reversals
	public static String REQUEST_TYPE = "REQUEST_TYPE";// DOMESTIC or IRSPAIN
	public static String TRANSTIME = "TRANSTIME";
	public static String TYPE = "TYPE"; //stipo value or origin code
    public static String TAXAMOUNT = "TAXAMOUNT"; 		
	public static String PM_MANAGER_ID = "PM_MANAGER_ID"; //this value may contain PM1,PM2, IRP
	//For Mexico - GA_SOLOBONO7 - SMS PROMOTION 
	public static String BONUS_CODE = "BONUS_CODE";
	public static String BONUS_COST = "BONUS_COST";
	
	//Output Params
	public static String RESULT_STATUS = "RESULT_STATUS"; //ResponseStatus
	public static String ERROR_MSG = "ERROR_MSG";
	public static String ERROR_NUMBER = "ERROR_NUMBER";
	public static String ERROR_DESC  = "ERROR_DESC"; 
	public static String TAXID = "TAXID"; //ServicePlanInd(inquiry)
	public static String SUBSTATUS = "SUBSTATUS";//Status(inquiry)
	public static String BALANCE = "BALANCE";//inquiry balance
	public static String EXPIRYDATE = "EXPIRYDATE";//Expiry Date
	
	//For Mexico - CONBALSAS - Public Telephone Inquiry
	public static String BAGVALIDITY = "BAGVALIDITY";//BAG Validity 
	public static String BAGCODE = "BAGCODE"; // BAG Code
	public static String PUBLICTELEPHONESINQLIST = "PUBLICTELEPHONESINQLIST";
	public static String PUBLICTELEINQRECORDSTOEXTRACT = "PUBLICTELEINQRECORDSTOEXTRACT";
	
	//IN&Out Param
	public static String SUBSCRIBER_ID = "SUBSCRIBER_ID"; // mdn for i/P & min for o/p(inquiry).
	public static String BILLING_SYSTEM_RECHARGE_TRANS_ID = "BILLING_SYSTEM_RECHARGE_TRANS_ID";//Recharge&Reversal
	
	//the below constant only for PM2 but not PM1
	public static String ALTAMIRA_USER_NAME = "ALTAMIRA_USER_NAME";
	//request initiated time from PM
	public static String AGENT_REQ_INITIATED_TIME_IN_PM = "AGENT_REQ_INITIATED_TIME_IN_PM";
	//added for Nichorgauva
	public static String MEDIA_TYPE = "MEDIA_TYPE";
	public static String ER_REFERENCE = "ER_REFERENCE";
	public static String BS_PROMO = "BS_PROMO";
       
        //CONSULTREC
	public static String  SSECACTUACION = "SSECACTUACION";
	public static String  SFECRECARGA  = "SFECRECARGA";
	public static String  DIMP_RECARGA = "DIMP_RECARGA";
	public static String  DVAL_IMPUESTO = "DVAL_IMPUESTO";
	public static String  SCOD_USUARIO  = "SCOD_USUARIO";
	public static String  SCOD_ADMIN   = "SCOD_ADMIN";
	public static String  SCOD_ORIGRECA  = "SCOD_ORIGRECA";
	public static String  SCOD_ESTAREC  = "SCOD_ESTAREC";

	//Added for Simfonics
	public static String SYSTEM_TYPE = "SYSTEM_TYPE";
	public static String OPERATION_STATUS = "OPERATION_STATUS";
	//Simfonics Webservice Input's
	public static String MVNO = "MVNO";
	public static String CURRENCY = "CURRENCY";
	public static String ORIGIN = "ORIGIN";
	public static String CREDITCARD = "CREDITCARD";
	public static String TRANSTYPEID = "TRANSTYPEID";
	public static String ZIPCODE = "ZIPCODE";
	public static String CITY = "CITY";
	public static String STATE = "STATE";
	public static String POINTPURCHASE = "POINTPURCHASE";
	//Data Portal
	public static String PLANENAME = "PLANENAME";
	public static String RESOURCE = "RESOURCE";
	//JDBC Call
	public static String COD_TIPPREPA = "COD_TIPPREPA";
	public static String COD_TECNOLOGIA = "COD_TECNOLOGIA";
	public static String COD_ESTAPREP = "COD_ESTAPREP";
	public static String COD_SBESTAPREP = "COD_SBESTAPREP";
	public static String CONNECTION_FLAG = "CONNECTION_FLAG";
	public static String TOPUPID = "TOPUPID";
	public static String PARTNER_ORIGIN_CODE = "PARTNER_ORIGIN_CODE";
	
	//IVR PacketSale
	public static final String SUBSCRIPTION_ID = "SUBSCRIPTION_ID";
	public static final String SYSTEM_ID_OR	= "SYSTEM_ID_OR";
	public static final String PRODUCTS = "PRODUCTS";
	public static final String BRAND_ID = "BRAND_ID";
	public static final String COUNTRY = "COUNTRY";
	public static final String LANGUAGE = "LANGUAGE";
	public static final String MSISDN = "MSISDN";
	public static final String INTERFACE_NAME="INTERFACE_NAME";
	public static final String CUSTOMER_ACCOUNT_ID="CUSTOMER_ACCOUNT_ID";
	//only for rpm
	public static final String REFERENCE1="REFERENCE1";
	public static final String REFERENCE2="REFERENCE2";
	public static final String REFERENCE3="REFERENCE3";
	public static final String ADDITIONAL3="ADDITIONAL3";

	public static final String RECHARGE_SESSION_ID="RECHARGE_SESSION_ID";
	public static final String RETRY_COUNT="RETRY_COUNT";
	public static String PARTIAL_FLAG="PARTIAL_FLAG";//NEW
	
	//Partial Reversal
	public static String BENEFITID = "BENEFITID";//Recharge&Reversal
	public static String BENEFITVALUE = "BENEFITVALUE";//Recharge&Reversal
	
	// Account Information Before and After Refil objects
	public static String AFTER_REFIL="AFTER_REFIL";
	public static String BEFOR_REFIL="BEFOR_REFIL";
	public static String REVERSAL_ENQUIRY_FLAG ="REVERSAL_ENQUIRY_FLAG";
	public static String GENERAL_GET_DEDICATED_ACCOUNT_LIST = "GENERAL_GET_DEDICATED_ACCOUNT_LIST";
	public static String ED1 = "ED1";
	public static String ED2 = "ED2";
	public static String ED3 = "ED3";
	public static String ED4 = "ED4";
	public static String REFIL_PROFILE_ID = "REFIL_PROFILE_ID";
	public static String RECHARGED_CONFIG_AMOUNT = "RECHARGED_CONFIG_AMOUNT";
	public static String SUCCESS="0";
	


}
