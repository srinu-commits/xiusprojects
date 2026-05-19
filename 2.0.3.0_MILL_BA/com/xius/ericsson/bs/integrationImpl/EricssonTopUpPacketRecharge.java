package com.xius.ericsson.bs.integrationImpl;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.StringReader;
import java.net.ConnectException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.SocketTimeoutException;
import java.net.URL;
import java.nio.ByteBuffer;
import java.nio.channels.Channels;
import java.nio.channels.WritableByteChannel;
import java.nio.charset.StandardCharsets;
import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.time.ZoneOffset;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Base64;
import java.util.Date;
import java.util.Properties;
import java.util.TimeZone;

import javax.xml.parsers.ParserConfigurationException;
import javax.xml.parsers.SAXParser;

import org.apache.log4j.Logger;
import org.xml.sax.InputSource;
import org.xml.sax.SAXException;

import com.operator.integrations.InternalErrorCodes;
import com.xius.ericsson.bs.HandlerClasses.RefillHandler;
import com.xius.ericsson.bs.dto.DedicatedAccountInformationResponseDTO;
import com.xius.ericsson.bs.dto.EricssonBillingSystemDTO;
import com.xius.ericsson.bs.singletonClasses.EricssonBillingSystemConfigConstants;
import com.xius.ericsson.bs.singletonClasses.SAXParserSingleton;
import com.xius.tuxedo.jatmi.constants.AgentDTOConstants;
import com.xius.tuxedo.jatmi.dto.AltamiraAgentDTO;

public class EricssonTopUpPacketRecharge {

	private static 	Logger 	log	 = Logger.getLogger(EricssonTopUpPacketRecharge.class);
	Properties properties = new Properties();
    
	public AltamiraAgentDTO packetRechargeRequestRefil(AltamiraAgentDTO altamiraAgentDTO) {
		
		log.info("****** Starting Recharge Request Refil Method******");
		EricssonBillingSystemConfigConstants ericssonBillingSystemConfigConstants=  EricssonBillingSystemConfigConstants.getInstance();
		StringBuilder xmlBuilder = new StringBuilder();
		EricssonBillingSystemDTO ericssonBillingSystemDTO= mappingAltamiraAgentDTOtoEricssonBillingSystemDTO(altamiraAgentDTO);
		URL url;
		 HttpURLConnection connection;
		 AltamiraAgentDTO altamiraAgenResptDTO = null;
		try {
			
			String transId=altamiraAgentDTO.getValue(AgentDTOConstants.TRANSID);
			url = new URL(ericssonBillingSystemConfigConstants.getURL());
			connection = (HttpURLConnection) url.openConnection();

        // Set HTTP method to POST

        connection.setRequestMethod("POST");

        connection.setRequestProperty("Content-Type", "text/xml");

        connection.setRequestProperty("User-Agent", "Ugw Server/5.0/2.0");

        // Authorization header (Base64 encoded)

        String auth = ericssonBillingSystemConfigConstants.getAuthUserName() +":" +  ericssonBillingSystemConfigConstants.getAuthPassword();

        String encodedAuth = Base64.getEncoder().encodeToString(auth.getBytes());

        connection.setRequestProperty("Authorization", "Basic " + encodedAuth);

        // Enable input/output streams


        // Set timeout settings (optional but recommended)
        connection.setConnectTimeout(Integer.parseInt(ericssonBillingSystemConfigConstants.getBillingSystemTimeoutConfiguration())); // Configured in Properties file seconds
        connection.setReadTimeout(Integer.parseInt(ericssonBillingSystemConfigConstants.getBillingSystemTimeoutConfiguration()));    // Configured in Properties file seconds
        connection.setDoOutput(true);        // To send request body
      
        xmlBuilder.append("<?xml version=\"1.0\" encoding=\"iso-8859-1\"?>\n")
    		      .append("<methodCall>\n")
		          .append("<methodName>Refill</methodName>\n")// configurable
		          .append("<params><param><value><struct>\n")
		          .append("<member><name>originNodeType</name><value><string>"+ericssonBillingSystemConfigConstants.getOriginNodeType()+"</string></value></member>\n")// originNodeType =  EXT
		          .append("<member><name>originHostName</name><value><string>"+ericssonBillingSystemConfigConstants.getOriginHostname()+"</string></value></member>\n") // originHostName =  PAYMENTM 
		          .append("<member><name>originTransactionID</name><value><string>"+ericssonBillingSystemDTO.getOriginTransactionID()+"</string></value></member>\n") 
		          .append("<member><name>originTimeStamp</name><value><dateTime.iso8601>"+convertingIntoISODateFormat(ericssonBillingSystemDTO.getOriginTimeStamp())+"</dateTime.iso8601></value></member>\n")
		          .append("<member><name>originOperatorID</name><value><string>"+ericssonBillingSystemDTO.getOriginOperatorID()+"</string></value></member>\n") //  originOperatorID =  SCL Client Code of PM 
		          .append("<member><name>transactionType</name><value><string>"+ericssonBillingSystemConfigConstants.getTopUpTransactionType()+"</string></value></member>\n") //transactionType = TopUp / TopUpReverse 
		          .append("<member><name>externalData1</name><value><string>"+ericssonBillingSystemDTO.getExternalData1()+"</string></value></member>\n") // ED1  O999 
		          .append("<member><name>externalData2</name><value><string>"+ericssonBillingSystemDTO.getExternalData2()+"</string></value></member>\n")//ED2  O000 
			      .append("<member><name>externalData3</name><value><string>"+ericssonBillingSystemDTO.getExternalData3()+"</string></value></member>\n")//ED3  0 
			      .append("<member><name>externalData4</name><value><string>"+ericssonBillingSystemDTO.getExternalData4()+"</string></value></member>\n")//ED4  0 
			      .append("<member><name>subscriberNumber</name><value><string>"+ericssonBillingSystemDTO.getSubscriberNumber()+"</string></value></member>\n")
		          .append("<member><name>subscriberNumberNAI</name><value><int>"+ericssonBillingSystemConfigConstants.getSubscriberNumberNAI()+"</int></value></member>\n");//subscriberNumberNAI =	 2 
		       	if(ericssonBillingSystemDTO.getTransactionAmount() != null) {
		       		double transActionAmount = Double.parseDouble(ericssonBillingSystemDTO.getTransactionAmount());
					long AmountconvertingLong = (long)1;
					long   rechargeConfiguredAmount = Long.parseLong(ericssonBillingSystemConfigConstants.getRECHARGE_CONFIGURED_AMOUNT());
					AmountconvertingLong = (long)(transActionAmount * rechargeConfiguredAmount);
					log.info("****** transActionAmount while sending to Billing System For PACKET RECHARGE ******"+ transActionAmount);
					xmlBuilder.append("<member><name>transactionAmount</name><value><string>"+ AmountconvertingLong +"</string></value></member>\n");
				}
		       	xmlBuilder.append("<member><name>transactionCurrency</name><value><string>"+ericssonBillingSystemConfigConstants.getTransactionCurrency()+"</string></value></member>\n")//transactionCurrency = USD 
		          .append("<member><name>refillProfileID</name><value><string>"+ericssonBillingSystemDTO.getRefillProfileID()+"</string></value></member>\n")//refillPr fileID =  R000 
		             
		          .append("<member><name>requestRefillAccountBeforeFlag</name><value><boolean>"+ericssonBillingSystemConfigConstants.getRequestRefillAccountBeforeFlag()+"</boolean></value></member>\n")//			 requestRefillAccountBeforeFlag =  1 
		          .append("<member><name>requestRefillAccountAfterFlag</name><value><boolean>"+ericssonBillingSystemConfigConstants.getRequestRefillAccountBeforeFlag()+"</boolean></value></member>\n")//			 requestRefillAccountAfterFlag =  1 
		          .append("</struct></value></param></params>\n")
		          .append("</methodCall>");
		        log.info("TOPUP Packet Recharge Request xmlBuilder" + xmlBuilder);
		String xmlRequest = xmlBuilder.toString();
		
		altamiraAgenResptDTO=	passingXMLRequest(connection, xmlRequest,transId);
		
		}catch (ConnectException e) {
			altamiraAgenResptDTO =  new AltamiraAgentDTO();
			log.info("Exception occured Unable to connect the Billing System URL :"+e);
			altamiraAgenResptDTO.setValue(AgentDTOConstants.RESULT_STATUS, "failure");
			altamiraAgenResptDTO.setValue(AgentDTOConstants.ERROR_NUMBER,InternalErrorCodes.UNABLE_TO_CONNECT);
			altamiraAgenResptDTO.setValue(AgentDTOConstants.ERROR_DESC, InternalErrorCodes.UNABLE_TO_CONNECT_DESC);
			altamiraAgenResptDTO.setValue(AgentDTOConstants.ERROR_MSG, "");
	    } 
			catch (SocketTimeoutException e) {
				altamiraAgenResptDTO =  new AltamiraAgentDTO();
				log.info("Timeout occurred while receiving XML response:==>" +e);
				altamiraAgenResptDTO.setValue(AgentDTOConstants.RESULT_STATUS, "failure");
				altamiraAgenResptDTO.setValue(AgentDTOConstants.ERROR_NUMBER,InternalErrorCodes.CONNECTION_TIMEOUT);
				altamiraAgenResptDTO.setValue(AgentDTOConstants.ERROR_DESC, InternalErrorCodes.CONNECTION_TIMEOUT_DESC);
				altamiraAgenResptDTO.setValue(AgentDTOConstants.ERROR_MSG, "");
	        } 
			 catch (MalformedURLException e) {
				 altamiraAgenResptDTO =  new AltamiraAgentDTO();
				 log.info("Invalid URL Exception ==>" +e);
				altamiraAgentDTO.setValue(AgentDTOConstants.RESULT_STATUS, "failure");
				altamiraAgentDTO.setValue(AgentDTOConstants.ERROR_NUMBER, InternalErrorCodes.URL_EXCEPTION);// need to set Error code
				altamiraAgentDTO.setValue(AgentDTOConstants.ERROR_DESC, InternalErrorCodes.URL_EXCEPTION_DESC);
				altamiraAgentDTO.setValue(AgentDTOConstants.ERROR_MSG, "");
			 
		    }catch (IOException e) {
	    	altamiraAgenResptDTO =  new AltamiraAgentDTO();
			log.info("************** IOException ***********************" +e);
			altamiraAgenResptDTO.setValue(AgentDTOConstants.RESULT_STATUS, "failure");
			altamiraAgenResptDTO.setValue(AgentDTOConstants.ERROR_NUMBER,InternalErrorCodes.BAD_REQUEST);
			altamiraAgentDTO.setValue(AgentDTOConstants.ERROR_DESC, InternalErrorCodes.BAD_REQUEST_DESC);
			altamiraAgentDTO.setValue(AgentDTOConstants.ERROR_MSG, "");
			log.info("Timeout occurred while sending or receiving XML request:");
	        e.printStackTrace();
	    }
		
		catch (Exception e) {
	    	altamiraAgenResptDTO = new AltamiraAgentDTO();
			log.info("*** general Exception ===> " +e);
			altamiraAgenResptDTO.setValue(AgentDTOConstants.RESULT_STATUS, "failure");
			altamiraAgenResptDTO.setValue(AgentDTOConstants.ERROR_NUMBER,InternalErrorCodes.GENERAL_ERROR);
			altamiraAgenResptDTO.setValue(AgentDTOConstants.ERROR_DESC, InternalErrorCodes.GENERAL_ERROR_DESC);
			altamiraAgenResptDTO.setValue(AgentDTOConstants.ERROR_MSG, "");
			log.info("exception occurred while sending or receiving XML request:"+e);
	       e.printStackTrace();
	    }
		
			
		log.info("****** Ending packet Recharge Request Refil Method******");
		return altamiraAgenResptDTO;
		
	}
	
	
	public EricssonBillingSystemDTO mappingAltamiraAgentDTOtoEricssonBillingSystemDTO(AltamiraAgentDTO altamiraAgentDTO) {
		
		EricssonBillingSystemDTO  ericssonbillingsystemdto = new EricssonBillingSystemDTO();
		log.info("****** Processing Recharge Request Inputs from PM******");
		log.info("****** OriginTransactionID Input from PM ******" + altamiraAgentDTO.getValue(AgentDTOConstants.TRANSID));
		log.info("****** OriginOperatorID Input from PM******" + altamiraAgentDTO.getValue(AgentDTOConstants.ALTAMIRA_USER_NAME));
		log.info("****** SubscriberNumber Input from PM******" + altamiraAgentDTO.getValue(AgentDTOConstants.SUBSCRIBER_ID));
		log.info("****** TransactionAmount Input from PM******" + altamiraAgentDTO.getValue(AgentDTOConstants.PAYMENT_AMOUNT));
		log.info("****** OriginTimeStamp Input from PM******"+ altamiraAgentDTO.getValue(AgentDTOConstants.TRANSTIME) );
		log.info("****** ED1 Input from PM******"+ altamiraAgentDTO.getValue(AgentDTOConstants.ED1) );
		log.info("****** ED2 Input from PM******"+ altamiraAgentDTO.getValue(AgentDTOConstants.ED2) );
		log.info("****** ED3 Input from PM******"+ altamiraAgentDTO.getValue(AgentDTOConstants.ED3) );
		log.info("****** ED4 Input from PM******"+ altamiraAgentDTO.getValue(AgentDTOConstants.ED4) );
		log.info("****** REFIL_PROFILE_ID Input from PM******"+ altamiraAgentDTO.getValue(AgentDTOConstants.REFIL_PROFILE_ID) );
		

		ericssonbillingsystemdto.setOriginTransactionID(altamiraAgentDTO.getValue(AgentDTOConstants.TRANSID));
		ericssonbillingsystemdto.setOriginOperatorID(altamiraAgentDTO.getValue(AgentDTOConstants.ALTAMIRA_USER_NAME));// (SCL CLIENT CODE OF PM)
		ericssonbillingsystemdto.setSubscriberNumber(altamiraAgentDTO.getValue(AgentDTOConstants.SUBSCRIBER_ID));
		ericssonbillingsystemdto.setTransactionAmount(altamiraAgentDTO.getValue(AgentDTOConstants.PAYMENT_AMOUNT));
		ericssonbillingsystemdto.setOriginTimeStamp(altamiraAgentDTO.getValue(AgentDTOConstants.TRANSTIME));
		ericssonbillingsystemdto.setExternalData1(altamiraAgentDTO.getValue(AgentDTOConstants.ED1));
		ericssonbillingsystemdto.setExternalData2(altamiraAgentDTO.getValue(AgentDTOConstants.ED2));
		ericssonbillingsystemdto.setExternalData3(altamiraAgentDTO.getValue(AgentDTOConstants.ED3));
		ericssonbillingsystemdto.setExternalData4(altamiraAgentDTO.getValue(AgentDTOConstants.ED4));
		ericssonbillingsystemdto.setRefillProfileID(altamiraAgentDTO.getValue(AgentDTOConstants.REFIL_PROFILE_ID));
		
		return ericssonbillingsystemdto;
		
	}
	
	
	
private String convertingIntoISODateFormat(String value) {
		
		EricssonBillingSystemConfigConstants ericssonBillingSystemConfigConstants=  EricssonBillingSystemConfigConstants.getInstance();
		
		// Step 1: Parse the input date string
		if (value != null) {
			LocalDateTime localDateTime;
			DateTimeFormatter shortMonthFormat = DateTimeFormatter.ofPattern("MMM d, yyyy h:mm:ss a");
			DateTimeFormatter fullMonthFormat = DateTimeFormatter.ofPattern("MMMM d, yyyy h:mm:ss a");

			try {
				localDateTime = LocalDateTime.parse(value, shortMonthFormat);
			} catch (DateTimeParseException e) {
				localDateTime = LocalDateTime.parse(value, fullMonthFormat);
			}

			// Step 2: Convert to ZonedDateTime with desired offset (e.g., -05:00)
			ZoneOffset offset = ZoneOffset.of(ericssonBillingSystemConfigConstants.getTimeZone()); // or use ZoneId.of("America/New_York") for DST handling
			ZonedDateTime zonedDateTime = localDateTime.atOffset(offset).toZonedDateTime();

			DateTimeFormatter outputFormatter = DateTimeFormatter.ofPattern("yyyyMMdd'T'HH:mm:ssZ");
			String output = outputFormatter.format(zonedDateTime);
			System.out.println("Input: " + value + "  →  Final Date: " + output);
			return output;
		}
		return "";

	}

	public AltamiraAgentDTO passingXMLRequest(HttpURLConnection connection,String xmlRequest,String transId) {
		
		EricssonBillingSystemConfigConstants ericssonBillingSystemConfigConstants=  EricssonBillingSystemConfigConstants.getInstance();
		
		long  Apistarttime=System.currentTimeMillis();
		WritableByteChannel channel;
		AltamiraAgentDTO altamiraAgentDTO = new AltamiraAgentDTO();
		try {
			channel = Channels.newChannel(connection.getOutputStream());
    	ByteBuffer buffer = ByteBuffer.wrap(xmlRequest.getBytes("ISO-8859-1"));
    	channel.write(buffer);
    	channel.close();
      
    	 InputStream inputStream = connection.getInputStream();
    		  ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream() ;
    		    byte[] byt = new byte[Integer.parseInt(ericssonBillingSystemConfigConstants.getByteSize())]; // 8 KB buffer
                 int bytesRead;
    		    // Read data in large chunks
    		    while ((bytesRead = inputStream.read(byt)) != -1) {
    		        byteArrayOutputStream.write(byt, 0, bytesRead);
    		    }
    		    // Convert byte array to string
    		    String response = byteArrayOutputStream.toString(StandardCharsets.UTF_8.name());
    		    log.info("**** total time taken for billingSystem API ***** in "+(System.currentTimeMillis()-Apistarttime)+" milliSec");
    		    long  starttime=System.currentTimeMillis();
    	    	
    		    DedicatedAccountInformationResponseDTO dedicatedAccountInformationResponseDTO =     xmlToObjectConverter(response);
    		   // this condition get access when the reuqest is incorrect
    		    altamiraAgentDTO.setValue(AgentDTOConstants.TRANSID, transId);
    			    
    		    if(dedicatedAccountInformationResponseDTO.getFaultCode().length()>0 &&! dedicatedAccountInformationResponseDTO.getResponseCode().equalsIgnoreCase(AgentDTOConstants.SUCCESS)){
					log.info(" faultCode : "+dedicatedAccountInformationResponseDTO.getFaultCode());
					log.info(" faultString : "+dedicatedAccountInformationResponseDTO.getFaultString());
					altamiraAgentDTO.setValue(AgentDTOConstants.RESULT_STATUS, "failure");
					altamiraAgentDTO.setValue(AgentDTOConstants.ERROR_NUMBER, dedicatedAccountInformationResponseDTO.getFaultCode());// need to set Error code
					altamiraAgentDTO.setValue(AgentDTOConstants.ERROR_DESC, dedicatedAccountInformationResponseDTO.getFaultString());
					altamiraAgentDTO.setValue(AgentDTOConstants.ERROR_MSG, "");
			     }
    		    // this condition get access when the transcatiion is success
    		    else if(dedicatedAccountInformationResponseDTO.getResponseCode().equalsIgnoreCase(AgentDTOConstants.SUCCESS)) {
    		    altamiraAgentDTO.setDedicatedAccountDTOListValues(AgentDTOConstants.AFTER_REFIL, dedicatedAccountInformationResponseDTO.accountAfterRefill.dedicatedAccountInformation);
	 			altamiraAgentDTO.setDedicatedAccountDTOListValues(AgentDTOConstants.BEFOR_REFIL, dedicatedAccountInformationResponseDTO.accountBeforeRefill.dedicatedAccountInformation);// need to set TranId code
	 			altamiraAgentDTO.setValue(AgentDTOConstants.RESULT_STATUS, "Success");
	 			altamiraAgentDTO.setValue(AgentDTOConstants.BILLING_SYSTEM_RECHARGE_TRANS_ID, dedicatedAccountInformationResponseDTO.getOriginTransactionID());
	 			
	 			log.info(" response code" + dedicatedAccountInformationResponseDTO.getResponseCode());
	 			log.info(" bstransid" + dedicatedAccountInformationResponseDTO.getOriginTransactionID());
	    		
	 			log.info("altamiraAgentDTO.After_REFIL" + altamiraAgentDTO.getDedicatedAccountDTOListValues(AgentDTOConstants.AFTER_REFIL).toString());
	 			log.info("altamiraAgentDTO.Before_REFIL" + altamiraAgentDTO.getDedicatedAccountDTOListValues(AgentDTOConstants.BEFOR_REFIL).toString());
    		    
    		    }
    		    
    		    // this condition get access when the transcatiion is fail with response code
       		  else {
    		    	log.info("response code ********** "+dedicatedAccountInformationResponseDTO.getResponseCode());
					altamiraAgentDTO.setValue(AgentDTOConstants.RESULT_STATUS, "failure");
					altamiraAgentDTO.setValue(AgentDTOConstants.ERROR_NUMBER, dedicatedAccountInformationResponseDTO.getResponseCode());// need to set Error code
					altamiraAgentDTO.setValue(AgentDTOConstants.ERROR_DESC, "");
					altamiraAgentDTO.setValue(AgentDTOConstants.ERROR_MSG, "");    	
    		    }	  
    		    long  endtime=System.currentTimeMillis();
    		    
    		        log.info("xmlToObjectConverter total time taken "+(endtime-starttime));
		}
		catch (ConnectException e) {
			log.info("  **************Exception occured Unable to connect the Billing System URL ***********************" +e);
			altamiraAgentDTO.setValue(AgentDTOConstants.RESULT_STATUS, "failure");
			altamiraAgentDTO.setValue(AgentDTOConstants.ERROR_NUMBER,InternalErrorCodes.UNABLE_TO_CONNECT);
			altamiraAgentDTO.setValue(AgentDTOConstants.ERROR_DESC, InternalErrorCodes.UNABLE_TO_CONNECT_DESC);
			altamiraAgentDTO.setValue(AgentDTOConstants.ERROR_MSG, "");
	    } 
			
		catch (SocketTimeoutException e) {
				log.info(" Exception Timeout occurred while receiving XML response:==>" +e);
				altamiraAgentDTO.setValue(AgentDTOConstants.RESULT_STATUS, "failure");
				altamiraAgentDTO.setValue(AgentDTOConstants.ERROR_NUMBER,InternalErrorCodes.CONNECTION_TIMEOUT);
				altamiraAgentDTO.setValue(AgentDTOConstants.ERROR_DESC, InternalErrorCodes.CONNECTION_TIMEOUT_DESC);
				altamiraAgentDTO.setValue(AgentDTOConstants.ERROR_MSG, "");
	        } 
			
		catch (MalformedURLException e) {
			 log.info("Invalid URL Exception ==>" +e);
				altamiraAgentDTO.setValue(AgentDTOConstants.RESULT_STATUS, "failure");
				altamiraAgentDTO.setValue(AgentDTOConstants.ERROR_NUMBER, InternalErrorCodes.URL_EXCEPTION);// need to set Error code
				altamiraAgentDTO.setValue(AgentDTOConstants.ERROR_DESC, InternalErrorCodes.URL_EXCEPTION_DESC);
				altamiraAgentDTO.setValue(AgentDTOConstants.ERROR_MSG, "");
		 
		   }
		catch (IOException e) {
			log.info(" IOException occured ==> " +e);
			altamiraAgentDTO.setValue(AgentDTOConstants.RESULT_STATUS, "failure");
			altamiraAgentDTO.setValue(AgentDTOConstants.ERROR_NUMBER,InternalErrorCodes.BAD_REQUEST);
			altamiraAgentDTO.setValue(AgentDTOConstants.ERROR_DESC, InternalErrorCodes.BAD_REQUEST_DESC);
			altamiraAgentDTO.setValue(AgentDTOConstants.ERROR_MSG, "");
	    }
		catch (Exception e) {
	    	log.info("************** general Exception ***********************");
	    	altamiraAgentDTO.setValue(AgentDTOConstants.RESULT_STATUS, "failure");
	    	altamiraAgentDTO.setValue(AgentDTOConstants.ERROR_NUMBER,InternalErrorCodes.GENERAL_ERROR);
	    	altamiraAgentDTO.setValue(AgentDTOConstants.ERROR_DESC, InternalErrorCodes.GENERAL_ERROR_DESC);
	    	altamiraAgentDTO.setValue(AgentDTOConstants.ERROR_MSG, "");
			log.info("exception occurred while sending or receiving XML request:"+e);
	       e.printStackTrace();
	    }
	    log.info(" altamiraAgentDTO  ::: ==> " +altamiraAgentDTO.toString());
	    
		
		return 	altamiraAgentDTO;
	}
	
	
	public DedicatedAccountInformationResponseDTO xmlToObjectConverter(String response) {
		long startTime = System.currentTimeMillis();
		// Get the singleton SAXParser instance
		SAXParser parser;
		DedicatedAccountInformationResponseDTO result =null;
		try {
			parser = SAXParserSingleton.getSAXParser();
			//log.info("response" + response);
			RefillHandler handler = new RefillHandler();
			parser.parse(new InputSource(new StringReader(response)), handler);
			result = handler.getResponseDTO();
				long endTime = System.currentTimeMillis();
			log.info("Time taken FOR CONVERTING XML TO OBJECT  " + (endTime - startTime) + " ms");
		} catch (SAXException | IOException e1) {
			
			log.info("Exception occured in xmlToObjectConverter " +e1);
			e1.printStackTrace();
		}
		return result;
	}
	

}
