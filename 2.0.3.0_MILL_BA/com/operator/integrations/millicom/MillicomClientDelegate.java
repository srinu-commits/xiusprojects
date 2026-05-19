package com.operator.integrations.millicom;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TimeZone;

import org.apache.log4j.Logger;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import com.agent.utilities.PropertiesReader;
import com.operator.integrations.Configuarations;
import com.operator.integrations.InternalErrorCodes;
import com.operator.integrations.OperatorInterfaceDelegate;
import com.operator.integrations.ResponseMapping;
import com.sun.org.apache.xerces.internal.impl.xpath.regex.ParseException;
import com.xius.tuxedo.jatmi.constants.AgentDTOConstants;
import com.xius.tuxedo.jatmi.dto.AltamiraAgentDTO;

public class MillicomClientDelegate implements OperatorInterfaceDelegate{

	private static Logger Log=Logger.getLogger(MillicomClientDelegate.class);
	@Override
	public AltamiraAgentDTO recharge(AltamiraAgentDTO altamiraAgentDTO) {
		Log.info("recharge Started"+altamiraAgentDTO);
		processRecharge(altamiraAgentDTO);
		Log.info("recharge End");
		return altamiraAgentDTO;
		//return dummyRechargeResp(altamiraAgentDTO);
	}
	@Override
	public AltamiraAgentDTO packetRecharge(AltamiraAgentDTO altamiraAgentDTO) {
		Log.info("PaketSaleRecharge Started"+altamiraAgentDTO);
		processRecharge(altamiraAgentDTO);
		Log.info("PaketSaleRecharge End");
		return altamiraAgentDTO;
	}

	@Override
	public AltamiraAgentDTO packetReversal(AltamiraAgentDTO altamiraAgentDTO) {
		Log.info("packetReversal service Called"+altamiraAgentDTO);
		processRecharge(altamiraAgentDTO);
		Log.info("packetReversal End");
		return altamiraAgentDTO;
	}

	@Override
	public AltamiraAgentDTO rechargeReversal(AltamiraAgentDTO altamiraAgentDTO) {
		Log.info("RechargeReversal Started"+altamiraAgentDTO);
		processRecharge(altamiraAgentDTO);
		Log.info("RechargeReversal End");
		return altamiraAgentDTO;
	}
	@Override
	public AltamiraAgentDTO rechargePartialReversal(AltamiraAgentDTO altamiraAgentDTO) {
		Log.info("RechargeReversal Started"+altamiraAgentDTO);
		processPartialReversal(altamiraAgentDTO);
		Log.info("RechargeReversal End");
		return altamiraAgentDTO;
	}
	private void processRecharge(AltamiraAgentDTO altamiraAgentDTO)
	{
		/*
		 * JSONObject inputRequestJson = new JSONObject(); JSONObject
		 * includedRequestJson = new JSONObject(); JSONObject newInstanceRequestJson =
		 * new JSONObject(); JSONObject attributesRequestJson = new JSONObject();
		 * JSONObject requestJson = new JSONObject(); RestClient client=new
		 * RestClient(); JSONObject responseJson=null; JSONArray array = new
		 * JSONArray(); try {
		 * 
		 * String transId=altamiraAgentDTO.getValue(AgentDTOConstants.TRANSID); String
		 * subscriberId=altamiraAgentDTO.getValue(AgentDTOConstants.SUBSCRIBER_ID);
		 * requestJson.put("externalCode", transId); requestJson.put("msisdn",
		 * subscriberId); //need to convert to ISO 8061 Format String isoDate
		 * =convertingIntoISODateFormat(altamiraAgentDTO.getValue(AgentDTOConstants.
		 * TRANSTIME)); Log.info("ISO Date:::"+isoDate);
		 * requestJson.put("externalRequestedAt", isoDate);
		 * requestJson.put("sourceChannel", PropertiesReader.getValue("SourceChannel"));
		 * prepareCharacteristicsArray(array,altamiraAgentDTO);
		 * Log.info("Characteristics Array:::"+array);
		 * requestJson.put("characteristics",(Object)array);
		 * attributesRequestJson.put("attributes", requestJson);
		 * newInstanceRequestJson.put("newInstance",attributesRequestJson);
		 * includedRequestJson.put("included",newInstanceRequestJson);
		 * inputRequestJson.put("input", includedRequestJson);
		 * Log.info("RECHARGE Request in Deligate::"+inputRequestJson);
		 * responseJson=client.getRechargeResponse(inputRequestJson);
		 * 
		 * Log.info("RECHARGE Response in Deligate::::"+responseJson);
		 * 
		 * if(responseJson==null || responseJson.toString().equalsIgnoreCase("null"))
		 * mapResponse(altamiraAgentDTO,InternalErrorCodes.UNABLE_TO_CONNECT,null); else
		 * { Log.info("RECHARGE Response is not NULL"); String lifecycleStatus=null;
		 * String transactionId=null;
		 * if("SUCCESS".equalsIgnoreCase(responseJson.getString("status"))) { try{
		 * JSONObject dataJson = responseJson.getJSONObject("data");
		 * Log.info("dataJson::::"+dataJson); JSONObject voucherInvocationCreateJson =
		 * dataJson.getJSONObject("voucherInvocationCreate");
		 * Log.info("voucherInvocationCreateJson::::"+voucherInvocationCreateJson);
		 * lifecycleStatus=voucherInvocationCreateJson.getString("lifecycleStatus");
		 * transactionId=voucherInvocationCreateJson.getString("id");
		 * Log.info("lifecycleStatus::::"+lifecycleStatus);
		 * Log.info("transactionId::::"+transactionId); }catch(Exception ex){};
		 * mapResponse(altamiraAgentDTO,lifecycleStatus!= null &&
		 * lifecycleStatus.trim().length()>0 &&
		 * "completed".equalsIgnoreCase(lifecycleStatus)?InternalErrorCodes.SUCCESS:
		 * InternalErrorCodes.GENERAL_ERROR,transactionId); }else{
		 * mapResponse(altamiraAgentDTO,responseJson.getString("errorCode"),
		 * transactionId); } }
		 * 
		 * } catch (Exception e) {
		 * mapResponse(altamiraAgentDTO,InternalErrorCodes.GENERAL_ERROR,null); }
		 * Log.info("RECHARGE altamiraAgentDTO Response in Rec Service::"
		 * +altamiraAgentDTO.toString());
		 */	}

	private void processPartialReversal(AltamiraAgentDTO altamiraAgentDTO)
	{
		/*
		 * JSONObject inputRequestJson = new JSONObject(); JSONObject
		 * includedRequestJson = new JSONObject(); JSONObject newInstanceRequestJson =
		 * new JSONObject(); JSONObject attributesRequestJson = new JSONObject();
		 * JSONObject requestJson = new JSONObject(); RestClient client=new
		 * RestClient(); JSONObject responseJson=null; JSONArray array = new
		 * JSONArray(); try {
		 * 
		 * String transId=altamiraAgentDTO.getValue(AgentDTOConstants.TRANSID); String
		 * subscriberId=altamiraAgentDTO.getValue(AgentDTOConstants.SUBSCRIBER_ID);
		 * requestJson.put("externalCode", transId); requestJson.put("msisdn",
		 * subscriberId); //need to convert to ISO 8061 Format String isoDate
		 * =convertingIntoISODateFormat(altamiraAgentDTO.getValue(AgentDTOConstants.
		 * TRANSTIME)); Log.info("ISO Date:::"+isoDate);
		 * requestJson.put("externalRequestedAt", isoDate);
		 * requestJson.put("sourceChannel", PropertiesReader.getValue("SourceChannel"));
		 * prepareCharacteristicsArray(array,altamiraAgentDTO);
		 * Log.info("Characteristics Array:::"+array);
		 * requestJson.put("characteristics",(Object)array);
		 * attributesRequestJson.put("attributes", requestJson);
		 * newInstanceRequestJson.put("newInstance",attributesRequestJson);
		 * includedRequestJson.put("included",newInstanceRequestJson);
		 * inputRequestJson.put("input", includedRequestJson);
		 * 
		 * Log.info("Partial Reversal Request in Deligate::"+inputRequestJson);
		 * responseJson=client.getPartialResponse(inputRequestJson);
		 * 
		 * Log.info("Partial Reversal Response in Deligate::::"+responseJson);
		 * 
		 * if(responseJson==null || responseJson.toString().equalsIgnoreCase("null"))
		 * mapPartialResponse(altamiraAgentDTO,InternalErrorCodes.UNABLE_TO_CONNECT,null
		 * ,null,null); else { Log.info("Partial Reversal Response is not NULL"); String
		 * lifecycleStatus=null; String transactionId=null; StringBuilder benefitId=new
		 * StringBuilder(""); StringBuilder benefitValue=new StringBuilder("");
		 * if("SUCCESS".equalsIgnoreCase(responseJson.getString("status"))) {
		 * Log.info("getString(\"status\")::::"+responseJson.getString("status")); try{
		 * JSONObject dataJson = responseJson.getJSONObject("data");
		 * Log.info("dataJson::::"+dataJson); JSONObject voucherInvocationCreateJson =
		 * dataJson.getJSONObject("voucherInvocationCreate");
		 * Log.info("voucherInvocationCreateJson::::"+voucherInvocationCreateJson);
		 * lifecycleStatus=voucherInvocationCreateJson.getString("lifecycleStatus");
		 * transactionId=voucherInvocationCreateJson.getString("id");
		 * Log.info("lifecycleStatus::::"+lifecycleStatus);
		 * Log.info("transactionId::::"+transactionId);
		 * 
		 * if(voucherInvocationCreateJson.has("process") &&
		 * !(voucherInvocationCreateJson.isNull("process")) ) {
		 * 
		 * JSONObject process = voucherInvocationCreateJson.getJSONObject("process");
		 * Log.info("process::::"+process);
		 * 
		 * JSONObject characteristics=process.getJSONObject("characteristics");
		 * Log.info("characteristics::::"+characteristics); JSONArray
		 * entry=characteristics.getJSONArray("entry"); Log.info("entry::::"+entry);
		 * JSONArray arr =characteristics.getJSONArray("entry");
		 * 
		 * for (int i = 0; i < arr.length(); i++) { JSONObject jsonObj =
		 * arr.getJSONObject(i); if (jsonObj.get("offerId")!=null &&
		 * jsonObj.get("reverted")!=null) {
		 * benefitId.append(jsonObj.get("offerId")+",");
		 * benefitValue.append(jsonObj.get("reverted")+","); } } }
		 * 
		 * Log.info("offerId(benefitId):::"+benefitId.toString());
		 * Log.info("reverted(benefitValue):::"+benefitValue.toString());
		 * 
		 * 
		 * }catch(Exception ex){}; mapPartialResponse(altamiraAgentDTO,lifecycleStatus!=
		 * null && lifecycleStatus.trim().length()>0 &&
		 * "completed".equalsIgnoreCase(lifecycleStatus)?InternalErrorCodes.SUCCESS:
		 * InternalErrorCodes.GENERAL_ERROR,transactionId,benefitId.toString(),
		 * benefitValue.toString()); }else{
		 * mapPartialResponse(altamiraAgentDTO,responseJson.getString("errorCode"),
		 * transactionId,null,null); } }
		 * 
		 * } catch (Exception e) {
		 * mapPartialResponse(altamiraAgentDTO,InternalErrorCodes.GENERAL_ERROR,null,
		 * null,null); }
		 * Log.info("Partial Reversal altamiraAgentDTO Response in Rec Service::"
		 * +altamiraAgentDTO.toString());
		 */}

	private void prepareCharacteristicsArray(JSONArray arrayJson,AltamiraAgentDTO altamiraAgentDTO) throws JSONException {
        Log.info("REQ TYPE::"+altamiraAgentDTO.getValue(AgentDTOConstants.TRANSTYPEID));

 

        mapToJsonArray("userCode",altamiraAgentDTO,arrayJson);
        mapToJsonArray("promotionalCode",altamiraAgentDTO,arrayJson);

 

        if("topupcancellation".equalsIgnoreCase(altamiraAgentDTO.getValue(AgentDTOConstants.TRANSTYPEID))|| "anularecreversal".equalsIgnoreCase(altamiraAgentDTO.getValue(AgentDTOConstants.TRANSTYPEID)))
        {
            Log.info("REQ TYPE:REVERSAL:");
            mapToJsonArray("topupId",altamiraAgentDTO,arrayJson);
            mapToJsonArray("flag",altamiraAgentDTO,arrayJson);
            mapToJsonArray("reason",altamiraAgentDTO,arrayJson);
        }else{
            mapToJsonArray("reason",altamiraAgentDTO,arrayJson);
            mapToJsonArray("amount",altamiraAgentDTO,arrayJson);
            mapToJsonArray("method",altamiraAgentDTO,arrayJson);
            mapToJsonArray("currency",altamiraAgentDTO,arrayJson);
            mapToJsonArray("topUpCode",altamiraAgentDTO,arrayJson);
            mapToJsonArray("valididy",altamiraAgentDTO,arrayJson);
        }
    }

	private void mapToJsonArray(String key, AltamiraAgentDTO altamiraAgentDTO,JSONArray arrayJson) {
		JSONObject jsonObj = new JSONObject();
		try {
			Log.info("Country:"+altamiraAgentDTO.getValue(AgentDTOConstants.COUNTRY));
			jsonObj.put("key", key);
			if("reason".equalsIgnoreCase(key))
				jsonObj.put("value", PropertiesReader.getValue(altamiraAgentDTO.getValue(AgentDTOConstants.TRANSTYPEID))==null || PropertiesReader.getValue(altamiraAgentDTO.getValue(AgentDTOConstants.TRANSTYPEID)).trim().length()==0?"":PropertiesReader.getValue(altamiraAgentDTO.getValue(AgentDTOConstants.TRANSTYPEID)));
			else if("topupId".equalsIgnoreCase(key))
				jsonObj.put("value",altamiraAgentDTO.getValue(AgentDTOConstants.BILLING_SYSTEM_RECHARGE_TRANS_ID));
			else if("flag".equalsIgnoreCase(key))
				jsonObj.put("value",PropertiesReader.getValue("flag"));
			else if("amount".equalsIgnoreCase(key))
				jsonObj.put("value",altamiraAgentDTO.getValue(AgentDTOConstants.PAYMENT_AMOUNT));
			else if("method".equalsIgnoreCase(key))
				jsonObj.put("value",PropertiesReader.getValue("Method"));
			else if("currency".equalsIgnoreCase(key))
				jsonObj.put("value",altamiraAgentDTO.getValue(AgentDTOConstants.CURRENCY)==null || altamiraAgentDTO.getValue(AgentDTOConstants.CURRENCY).trim().length()==0?PropertiesReader.getValue("Currency"):altamiraAgentDTO.getValue(AgentDTOConstants.CURRENCY));
			else if("topUpCode".equalsIgnoreCase(key))
				jsonObj.put("value",altamiraAgentDTO.getValue(AgentDTOConstants.TYPE)==null || altamiraAgentDTO.getValue(AgentDTOConstants.TYPE).trim().length()==0?PropertiesReader.getValue("topUpCode"):altamiraAgentDTO.getValue(AgentDTOConstants.TYPE));
			//jsonObj.put("value","O");
			else if("valididy".equalsIgnoreCase(key))
				jsonObj.put("value",altamiraAgentDTO.getValue(AgentDTOConstants.NO_OF_DAYS));
			else if("userCode".equalsIgnoreCase(key))
			{
				if(PropertiesReader.getValue("Counrty").equalsIgnoreCase(altamiraAgentDTO.getValue(AgentDTOConstants.COUNTRY)))
				jsonObj.put("value", altamiraAgentDTO.getValue(AgentDTOConstants.ALTAMIRA_USER_NAME)==null || altamiraAgentDTO.getValue(AgentDTOConstants.ALTAMIRA_USER_NAME).trim().length()==0?PropertiesReader.getValue("UserCode"):altamiraAgentDTO.getValue(AgentDTOConstants.ALTAMIRA_USER_NAME));
				else
					jsonObj.put("value", PropertiesReader.getValue("UserCode"));	
			}
			else if("promotionalCode".equalsIgnoreCase(key))
				jsonObj.put("value", "");

		} catch (JSONException e) {
		}

		arrayJson.put(jsonObj);
	}

	private String convertingIntoISODateFormat(String value) {

		String parsedDate="";
		TimeZone tz=TimeZone.getTimeZone("UTC");
		SimpleDateFormat originalFormat = new SimpleDateFormat("dd-MM-yyyy");
		originalFormat.setTimeZone(tz);

		SimpleDateFormat targetFormat = new SimpleDateFormat("yyyy-MM-dd 'T'HH:mm:00'Z'" );
		targetFormat.setTimeZone(tz);
		Date date;
		String dateInString=null;
		try {
			//dateInString=value==null || value.trim().length()==0?new SimpleDateFormat("dd-MM-yyyy").format(new Date()):"";
			dateInString =new SimpleDateFormat("dd-MM-yyyy").format(new Date());
			date = originalFormat.parse(dateInString);
			Log.info("--->>Before Converting original format Date"+originalFormat.format(date));

			Log.info("Old Format :   " + originalFormat.format(date));
			Log.info("--->>After Converting to ISO8061 format Date"+originalFormat.format(date));

			Log.info("New Format :   " + targetFormat.format(date));
			parsedDate=targetFormat.format(date);

		} catch (java.text.ParseException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return parsedDate;
	}

	private AltamiraAgentDTO mapResponse(AltamiraAgentDTO altamiraAgentDTO,String errorCode,String transId)
	{
		Log.info("mapResponse Called errorCode:::"+errorCode);
		try{
			ResponseMapping mapping=Configuarations.millicomConfigurations.getResponsecodesMapping().get(errorCode);
			if(InternalErrorCodes.SUCCESS.equalsIgnoreCase(mapping.getMappedResponseCode())){
				altamiraAgentDTO.setValue(AgentDTOConstants.RESULT_STATUS, "Success");
				altamiraAgentDTO.setValue(AgentDTOConstants.BILLING_SYSTEM_RECHARGE_TRANS_ID, transId);
			}
			else
				altamiraAgentDTO.setValue(AgentDTOConstants.RESULT_STATUS, "failure");
			Log.info("mapping.getMappedResponseCode():::"+mapping.getMappedResponseCode());
			//altamiraAgentDTO.setValue(AgentDTOConstants.ERROR_NUMBER, mapping.getMappedResponseCode());
           // altamiraAgentDTO.setValue(AgentDTOConstants.ERROR_DESC, mapping.getMappedResponseDescription());
            //altamiraAgentDTO.setValue(AgentDTOConstants.ERROR_MSG, mapping.getMappedResponseDescription());
			altamiraAgentDTO.setValue(AgentDTOConstants.ERROR_NUMBER,errorCode );
			altamiraAgentDTO.setValue(AgentDTOConstants.ERROR_DESC, "");
			altamiraAgentDTO.setValue(AgentDTOConstants.ERROR_MSG, "");
			Log.info("Response altamiraAgentDTO::::"+altamiraAgentDTO);
		}catch(Exception e)
		{
			Log.error("Error Code "+errorCode+" Not Mapped ");
		}
		return altamiraAgentDTO;
	}

	private AltamiraAgentDTO mapPartialResponse(AltamiraAgentDTO altamiraAgentDTO,String errorCode,String transId,String benefitId,String benefitValue)
	{
		Log.info("mapResponse Called errorCode:::"+errorCode);
		try{
			ResponseMapping mapping=Configuarations.millicomConfigurations.getResponsecodesMapping().get(errorCode);
			if(InternalErrorCodes.SUCCESS.equalsIgnoreCase(mapping.getMappedResponseCode())){
				altamiraAgentDTO.setValue(AgentDTOConstants.RESULT_STATUS, "Success");
				altamiraAgentDTO.setValue(AgentDTOConstants.BILLING_SYSTEM_RECHARGE_TRANS_ID, transId);
				altamiraAgentDTO.setValue(AgentDTOConstants.BENEFITID, benefitId);
				altamiraAgentDTO.setValue(AgentDTOConstants.BENEFITVALUE, benefitValue);

			}
			else
				altamiraAgentDTO.setValue(AgentDTOConstants.RESULT_STATUS, "failure");
			Log.info("mapping.getMappedResponseCode():::"+mapping.getMappedResponseCode());
			//altamiraAgentDTO.setValue(AgentDTOConstants.ERROR_NUMBER, mapping.getMappedResponseCode());
			//altamiraAgentDTO.setValue(AgentDTOConstants.ERROR_DESC, mapping.getMappedResponseDescription());
			//altamiraAgentDTO.setValue(AgentDTOConstants.ERROR_MSG, mapping.getMappedResponseDescription());
			
			altamiraAgentDTO.setValue(AgentDTOConstants.ERROR_NUMBER,errorCode );
			altamiraAgentDTO.setValue(AgentDTOConstants.ERROR_DESC, "");
			altamiraAgentDTO.setValue(AgentDTOConstants.ERROR_MSG, "");
		
			
			
			
			
			
			Log.info("Response altamiraAgentDTO::::"+altamiraAgentDTO);
		}catch(Exception e)
		{
			Log.error("Error Code "+errorCode+" Not Mapped ");
		}
		return altamiraAgentDTO;
	}
	@Override
	public AltamiraAgentDTO subscriberEnquiry(AltamiraAgentDTO altamiraAgentDTO) {
		Log.info("subscriberEnquiry Called"+altamiraAgentDTO);
		JSONObject requestJson = new JSONObject();
		RestClient client=new RestClient();
		JSONObject responseJson=null;

		try {

			String subscriberId=altamiraAgentDTO.getValue(AgentDTOConstants.SUBSCRIBER_ID);

			requestJson.put("msisdn", subscriberId);
			requestJson.put("resourceType",  PropertiesReader.getValue("resourceType"));
			Log.info("subscriberEnquiry Request::"+requestJson);
			responseJson=client.getSubscriberEnquiryResponse(requestJson);
			Log.info("subscriberEnquiry Response::"+responseJson);

			if(responseJson==null || responseJson.toString().equalsIgnoreCase("null"))
				mapResponse(altamiraAgentDTO,InternalErrorCodes.UNABLE_TO_CONNECT,null);
			else
			{
				Log.info("subscriberEnquiry Response is not NULL");
				String lifecycleStatus=null;
				if("SUCCESS".equalsIgnoreCase(responseJson.getString("status")))
				{
					try{
						JSONObject dataJson = responseJson.getJSONObject("data");
						JSONArray JsonArr=dataJson.getJSONArray("customerAccountsList");
						Log.info("customerAccountsList::::"+JsonArr);
						for (int i = 0; i < JsonArr.length(); i++)
						{
							JSONObject jsonObj = JsonArr.getJSONObject(i);

							lifecycleStatus=jsonObj.optJSONArray("agreements").getJSONObject(i).optJSONArray("agreementItems").getJSONObject(i).optJSONArray("product").getJSONObject(i).optJSONArray("realizingResources").getJSONObject(i).optString("lifecycleStatus");
						}
						Log.info("subscriberEnquiry lifecycleStatus::::"+lifecycleStatus);
					}catch(Exception ex){};
					/*mapResponse(altamiraAgentDTO,lifecycleStatus!= null && lifecycleStatus.trim().length()>0 && 
							PropertiesReader.getValue("ACT").equalsIgnoreCase(lifecycleStatus)||
							PropertiesReader.getValue("PRECHR_TIME").equalsIgnoreCase(lifecycleStatus)||
							PropertiesReader.getValue("CRT_CLER").equalsIgnoreCase(lifecycleStatus)||
							PropertiesReader.getValue("PRE_ACT_BLK").equalsIgnoreCase(lifecycleStatus)||
							PropertiesReader.getValue("PRE_ACT_UNBLK").equalsIgnoreCase(lifecycleStatus)||
							PropertiesReader.getValue("PRECHR_ZERO_BAL").equalsIgnoreCase(lifecycleStatus)
							?InternalErrorCodes.SUCCESS:InternalErrorCodes.INVALID_STATE,"");*/
					String status = "";
					if(lifecycleStatus!= null && lifecycleStatus.trim().length()>0)
					{
						String statusList = "," + PropertiesReader.getValue("LifeCycleStatus")  + ",";
						if(statusList.contains("," + lifecycleStatus + ","))
							status = InternalErrorCodes.SUCCESS;
						else
							status = InternalErrorCodes.INVALID_STATE;
					}
					mapResponse(altamiraAgentDTO , status , "");
				}else{
					mapResponse(altamiraAgentDTO,responseJson.getString("errorCode"),"");
				}
			}

		} catch (Exception e) {
			e.printStackTrace();
			mapResponse(altamiraAgentDTO,InternalErrorCodes.GENERAL_ERROR,null);
		}
		Log.info("subscriberEnquiry altamiraAgentDTO Response in Sub Enq Service::"+altamiraAgentDTO.toString());

		return altamiraAgentDTO;
	}
	public AltamiraAgentDTO dummySubscriberEnquiryResp(AltamiraAgentDTO altamiraAgentDTO) {
		Log.info("dummySubscriberEnquiryResp Called"+altamiraAgentDTO);
		AltamiraAgentDTO altamiraAgentDTOResp = new AltamiraAgentDTO();
		altamiraAgentDTOResp.setValue(AgentDTOConstants.RESULT_STATUS, "success");
		altamiraAgentDTOResp.setValue(AgentDTOConstants.BILLING_SYSTEM_RECHARGE_TRANS_ID, "123456789");
		altamiraAgentDTOResp.setValue(AgentDTOConstants.BALANCE, "100");
		return altamiraAgentDTOResp;
	}

	public AltamiraAgentDTO dummyRechargeResp(AltamiraAgentDTO altamiraAgentDTO) {
		Log.info("dummyRechargeResp Called"+altamiraAgentDTO);
		AltamiraAgentDTO altamiraAgentDTOResp = new AltamiraAgentDTO();
		altamiraAgentDTOResp.setValue(AgentDTOConstants.RESULT_STATUS, "success");
		altamiraAgentDTOResp.setValue(AgentDTOConstants.BILLING_SYSTEM_RECHARGE_TRANS_ID, "123456789");
		altamiraAgentDTOResp.setValue(AgentDTOConstants.BALANCE, "100");
		return altamiraAgentDTOResp;
	}

}
