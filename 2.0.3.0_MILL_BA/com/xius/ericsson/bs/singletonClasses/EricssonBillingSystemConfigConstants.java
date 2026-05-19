package com.xius.ericsson.bs.singletonClasses;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

import org.apache.log4j.Logger;

import com.agent.utilities.ServerConfigConstant;
import com.xius.ericsson.bs.integrationImpl.EricssonTopUpRecharge;


public class EricssonBillingSystemConfigConstants {
	private static 	Logger 	log	 = Logger.getLogger(EricssonBillingSystemConfigConstants.class);
	private static EricssonBillingSystemConfigConstants instance;
	private final Properties properties;
	 public static String configfilePath = ServerConfigConstant.ERICSSION_BILLING_AGENT_PATH + ServerConfigConstant.ERICSSION_BILLING_FILE_NAME;
	private EricssonBillingSystemConfigConstants() {
		this.properties = new Properties();
		try {
			properties.load(new FileInputStream(configfilePath));
			
			log.info("configfilePath::"+configfilePath);
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
}

	public static EricssonBillingSystemConfigConstants getInstance() {
		if (instance == null) {
			synchronized (EricssonBillingSystemConfigConstants.class) {
				if (instance == null) {
					instance = new EricssonBillingSystemConfigConstants();
				}
			}
		}
		return instance;
	}

	public String get(String key) {
		return properties.getProperty(key).trim();
	}

	public String getOriginNodeType() {
		return get("ORIGINNODETYPE");
	}

	public String getOriginHostname() {
		return get("ORIGINHOSTNAME");
	}

	public String getTopUpTransactionType() {
		return get("TOPUP_TRANSACTIONTYPE");
	}

	public String getOriginOperatorID() {
		return get("ORIGINOPERATORID");
	}

	public String getSubscriberNumberNAI() {
		return get("SUBSCRIBERNUMBERNAI");
	}

	public String getTransactionCurrency() {
		return get("TRANSACTIONCURRENCY");
	}

	public String getRequestRefillAccountBeforeFlag() {
		return get("REQUESTREFILLACCOUNTBEFOREFLAG");
	}

	public String getRequestRefillAccountAfterFlag() {
		return get("REQUESTREFILLACCOUNTAFTERFLAG");
	}

	public String getRequestSubscriberInformationFlag() {
		return get("REQUESTSUBSCRIBERINFORMATIONFLAG");
	}

	public String getRequestOfferInformationFlag() {
		return get("REQUESTOFFERINFORMATIONFLAG");
	}

	public String getRequestActiveOffersFlag() {
		return get("REQUESTACTIVEOFFERSFLAG");
	}

	public String getUsageThresholdsAndCountersFlag() {
		return get("GETUSAGETHRESHOLDSANDCOUNTERSFLAG");
	}

	public String getRequestDedicatedAccountInformationFlag() {
		return get("REQUESTDEDICATEDACCOUNTINFORMATIONFLAG");
	}

	public String getRequestAccumulatorsFlag() {
		return get("REQUESTACCUMULATORSFLAG");
	}

	public String getRequestPamInformationFlag() {
		return get("REQUESTPAMINFORMATIONFLAG");
	}

	public String getMessageCapabilityFlag() {
		return get("MESSAGECAPABILITYFLAG");
	}
	
	public String getRequestAttributesFlag() {
		return get("REQUESTATTRIBUTESFLAG");
	}
	
	public String getActivationStatusFlag() {
		return get("ACTIVATIONSTATUSFLAG");
	}
	
	public String getTemporaryBlockedFlag() {
		return get("TEMPORARYBLOCKEDFLAG");
	}
	
	public String getEDOne() {
		return get("ED1");
	}

	public String getEDTWO() {
		return get("ED2");
	}

	public String getEDTHREE() {
		return get("ED3");
	}

	public String getEDFOUR() {
		return get("ED4");
	}

	public String getRefillPrfileID() {
		return get("REFILLPRFILEID");
	}
	public String getERICSSION_BILLING_SYSTEM_ENABLED() {
		return get("ERICSSION_BILLING_SYSTEM_ENABLED");
	}
	
	public String getURL() {
		return get("ERICCSION_BILLING_SYSTEM_URL");
	}
	
	public String getAuthUserName() {
		return get("ERICSSION_AUTH_USERNAME");
	}
	
	
	public String getAuthPassword() {
		return get("ERICSSION_AUTH_PASSWORD");
	}
	
	public String getRECHARGE_CONFIGURED_AMOUNT() {
		return get("RECHARGE_CONFIGURED_AMOUNT");
	}
	
	public String getTOP_RECHARGE_TRANSACTIONTYPE() {
		return get("TOPUP_REVERSE_TRANSACTIONTYPE");
	}
	
	
	public String getNegotiatedcapabilities_one() {
		return get("NEGOTIATEDCAPABILITIES_ONE");
	}
	public String getNegotiatedcapabilities_two() {
		return get("NEGOTIATEDCAPABILITIES_TWO");
	}
	
	public String getBillingSystemTimeoutConfiguration() {
		return get("BILLING_SYSTEM_TIMEOUT_CONFIGURATION");
		}
	public String getByteSize() {
		return get("RESPONSE_BYTE_SIZE");
		}
	
	public String getTimeZone() {
		return get("TIME_ZONE");
		}
	
	public String getInActiveLineErrNo() {
		return get("INACTIVE_LINES_ERR_NO");
			
	}
	
	public String getInActiveLineErrDesc() {
		return get("INACTIVE_LINES_ERR_DESC");
			
	}

	
	public String getRefillNotAllowedErrNo() {
		
		return get("REFILL_NOT_ALLOWED_ERR_NO");
	}
	

	public String getRefillNotAllowedErrDesc() {
		
		return get("REFILL_NOT_ALLOWED_ERR_DESC");
	}
	
	public String getSubEnqGeneralError() {
		
		return get("SUB_ENQ_GENERAL_ERROR");
	}
	
    public String getSubEnqGeneralErrorDesc() {
		
		return get("SUB_ENQ_GENERAL_ERRORDESC");
	}
	
	
}
