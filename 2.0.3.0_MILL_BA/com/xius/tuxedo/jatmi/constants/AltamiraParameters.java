package com.xius.tuxedo.jatmi.constants;

/**
 * This class provides common static final varaibles for other classes.
 * Copyright (c) 2005 by BCGI All Rights Reserved.
 *
 */

public class AltamiraParameters
{
	public static final String TOKEN_SEPERATOR		= "|";
	public static final String RETURN_CODE			= "RETURN_CODE";
	public static final String SUBSCRIBER_TYPE		= "SUBSCRIBER_TYPE";
	public static final String PASSCODE				= "PASSCODE";
	public static final String CREATION_DATE		= "CREATION_DATE";
	public static final String SUBSCRIBER_STATUS	= "SUBSCRIBER_STATUS";
	public static final String COS                  = "COS";
	public static final String SUBSCRIBER_ID        = "SUBSCRIBER_ID";
	public static final String PAYMENT_AMOUNT       = "PAYMENT_AMOUNT";
	public static final String PROMOTION_AMOUNT     = "PROMOTION_AMOUNT";
	public static final String ERROR_CODE     		= "ERROR_CODE";
	public static final String SUCCESS			    = "SUCCESS";
	public static final String TRANS_ID       		= "TRANS_ID";
	public static final String ACCOUNT_INQUIRE      = "ACCOUNT_INQUIRE";
	public static final String ADJUST_ACCNT_BAL     = "ADJUST_ACCNT_BAL";
        // Added by Vamsi K on 15th May'08: RAMP#5338
	public static final String PARTIAL_REV_TRANS     = "PARTIAL_REV_TRANS";
	public static final String ANULAREC_REV_TRANS   = "ANULAREC_REV_TRANS";
	public static final String SUB_INQUIRY		    = "SUB_INQUIRY";
	public static final String SUB_DETAILS		    = "SUB_DETAILS";
	public static final String TRANS_ENQUIRY_DETAILS= "TRANS_ENQUIRY_DETAILS";
	public static final String TRANSX_STATUS      	= "TRANSX_STATUS";
	public static final String SUBSCRIBER_RECHARGE  = "SUBSCRIBER_RECHARGE";
	public static final String PIN_CANCEL           = "PIN_CANCEL";
	public static final String ANRECSEC_ADJUST_ACCNT_BAL	= "PP_GA_ANRECSEC_SUB_REVERSAL";

	//Added by Phani Ankani on 15th Feb 2006 for PP_GA_RCCAJERO service call (RAMP# 5136)
	public static final String MX_SUB_RECHARGE		= "PP_GA_RCCAJERO_SUB_RECHARGE";
	public static final String MX_SUB_REVERSAL  	= "PP_GA_RCCAJERO_SUB_REVERSAL";

	/**
	  *The following numbers are coresponding to service method to be called
	  * These numbers are defined in serv_config file located in native folder
	  */
	public static final String ACCOUNT_INQUIRE_SERV	  = "100"; // getAccount balance
	public static final String ADJUST_ACCNT_BAL_SERV  = "101"; //SERVICE_REVERSE_REPLENISHMENT ,SERVICE_ROLLBACK_REVERSAL
	public static final String SUB_DETAILS_SERV		  = "102";//SERVICE_ACCOUNT_INQUIRY
	public static final String TRANS_OPERAT_STATUS	  = "105"; //recharge status
	public static final String SUB_RECHARGE	  		  = "103"; //SERVICE_REPLENISHMENT_ACCOUNT
	public static final String PIN_REVERSAL	  		  = "107"; //SERVICE_PIN_REVERSAL

	public static final String ANRECSEC_REVERSAL	  = "108"; //REVERSAL THROUGH ANRECSEC
	// Added by Vamsi K on 15th May'08: RAMP#5338
	public static final String PARTIAL_REVERSAL		  = "108";
	public static final String MEXICO_INQUIRY		  = "109";
	public static final String TRANS_ENQUIRY		  = "110";
    public static final String ANULAREC_REVERSAL	          = "111";
    public static final String RECARGA4_RECHARGE	          = "115";


	//Added by Phani Ankani on 15th Feb 2006 for PP_GA_RCCAJERO service call (RAMP# 5136)
	public static final String MX_SUB_REC_OR_REV_SERV	= "106";
	public static final String VCFECPREACTIVA		   	= "VCFECPREACTIVA";
	public static final String VCFECACTIVA 			    = "VCFECACTIVA";
	public static final String SUB_BALANCE				= "SUB_BALANCE";
	public static final String VCLISTAICC				= "VCLISTAICC";
	public static final String SUB_STATUS				= "SUB_STATUS";
	public static final String VCSBESTAPREP			    = "VCSBESTAPREP";
	public static final String VCESTAREC	        	= "VCESTAREC";
	public static final String VCPERFIL	           	    = "VCPERFIL";
	public static final String VCNUMPUK	           	    = "VCNUMPUK";
	public static final String VCNUMPUK2	     		= "VCNUMPUK2";
	public static final String VCDESPREPAGO	     	    = "VCDESPREPAGO";
	public static final String VCDESTIPTARJETA	    	= "VCDESTIPTARJETA";
	public static final String VCDESPERFTARJETA	   	    = "VCDESPERFTARJETA";
	public static final String VCNOMZONAOPER	  		= "VCNOMZONAOPER";
	public static final String VCDESCLASETARJETA		= "VCDESCLASETARJETA";
	public static final String VCDESSUBCLASETARJETA	    = "VCDESSUBCLASETARJETA";
	public static final String VCFECBAJA				= "VCFECBAJA";
	public static final String PDNUMORDEN  			    = "PDNUMORDEN";
	public static final String VCFECESTAPREP			= "VCFECESTAPREP";
	public static final String VCCODCELULA				= "VCCODCELULA";
	public static final String VCDESCAUSBAJA			= "VCDESCAUSBAJA";
	public static final String FLG_DATPER	 			= "FLG_DATPER";
	public static final String SNUM_CARRIER	 		    = "SNUM_CARRIER";
	public static final String LDIF_PRIORIDAD			= "LDIF_PRIORIDAD";
	public static final String TAX_ID					= "TAX_ID";
	public static final String COD_PERFILABO		 	= "COD_PERFILABO";
	public static final String FEC_PERFILABO			= "FEC_PERFILABO";
	public static final String COD_PERFILSDP			= "COD_PERFILSDP";
	public static final String SSCOD_TECNOLOGIA		    = "SSCOD_TECNOLOGIA";
	public static final String SNUM_MIN	       		    = "SNUM_MIN";
	public static final String RPR_RET	       			= "RPR_RET";

	//Subscriber deatils Service
	public static final String  N_REGS					 = "1";
	public static final String  ULT_REG					 = "-1";
	public static final String  CREATED_DATE			 = " ";  // if there is no value  then one space is sent
	public static final String  END_DATE				 = " ";	// if there is no value  then one space is sent
	public static final String  NO_ICC				     = " "; // if there is no value  then one space is sent

	// Adjust accnt balance  Service
	public static final String  PAY_AMOUNT			 = "6";
	public static final String  STACK_MARKET_CODE		 = "1";
	public static final String  NO_OF_DAYS				 = "30"; // if there is no value  then one space is sent
	public static final String  OPER_MODE				 = "00";
	public static final String  OPER_USER				 = "bcgi";
	public static final String  CONCERN_FLAG             = "D";
	public static final String  CONCERN_FLAG_I           = "I";
	public static final String  RECHARGE_TYPE            = "O";

	public static final String  SUB_TYPE             	 = "1";

    //Added on 081806 for AltamiraImpl changes -- Venkatesh
	public static final String ALTAMIRA_SUCCESS	    	= "ok";
	public static final String TRANS_STATUS	    		= "EJ";
	public static final String CURRENCY_CODE			= "0";
	public static final String BILLING_SYSTEM_SUCCESS   = "SUCCESS";

	//Added on 01232007 to handle unexpected errors -- Phani Ankani

         // while merging from pm2 changes to jatmi the below st is commented and 
         // considered  pm2 statement and ingrnong jatmi stat
	//public static final String UN_EXPECTED_ERROR 		= "ERR_1";
public static final String UN_EXPECTED_ERROR 		= "ERR_UN_EXP";

	//Added by Phani Ankani on 15th Feb 2006 for PP_GA_RCCAJERO service call (RAMP# 5136)
	
	public static final String MX_DATEFORMAT			="ddMMHHmmss";
	public static final String MX_CURRENCY_CODE			="0";
	public static final String MX_CARD_NUMBER			= " ";   	// Debit or Credit card number
	public static final String MX_RECHARGE_TRANS_TYPE	="980065";  // MEXICO Recharge Transaction type Id
	public static final String MX_REVERSAL_TRANS_TYPE 	="982065";  // MEXICO Reversal Transaction type Id
	public static final String MX_USER_APPEN_SERIES		= "0";		// appender of the country code
	public static final String MX_REC_ATM_ID_ORI		= "-1";		// Original Recharge ATM ID
	public static final String MX_CARD_BANK_CODE		= " ";		// Unique Bank Code that identifies the card
	public static final String MX_BANK_ACCOUNT			= " ";		// Clinet Bank acoount
	public static final String MX_ATM_ID				= "0";		// ATM Identifier
	public static final String MX_CARD_TYPE				= " ";		// Field that describes whether it is Credit or Debit card.
	public static final String MX_BILLING_DATE			= " ";		// Billing date of Transaction
	public static final String ALTAMIRA_DATE_TIMEFORMAT	= "yyMMddHHmmss"; //Payment Manager used ot send the transaction date in this format only.


	
	/*added by phani on 05-10-2007*/
	public static final String ANRECSEC_SERV	  	 	= "108";
	public static final String ANRECSEC_FLAG	  	  	= "0";

	public static final String TRANS_ID_DATE_TIME = "dd/MM/yyyy hh:mi:ss am";
	public static final String LOCAL_TIME_FORMAT = "HHmmss";
	public static final String LOCAL_DATE_FORMAT = "MMdd";
	public static final String STATUS_ACTIVE = "10";
	//GA_CONSULTREC
	public static final String GA_CONULTREC	          = "112";
	public static final String CONULTREC_INQUIRY		    = "CONULTREC_INQUIRY";

    //CONABO21
	public static final String CONABO21_INQUIRY		  = "109";

}
