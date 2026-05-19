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
import java.time.LocalDateTime;
import java.time.ZoneOffset;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Base64;
import java.util.Properties;

import javax.xml.parsers.ParserConfigurationException;
import javax.xml.parsers.SAXParser;

import org.apache.log4j.Logger;
import org.xml.sax.InputSource;
import org.xml.sax.SAXException;

import com.operator.integrations.InternalErrorCodes;
import com.xius.ericsson.bs.HandlerClasses.ReversalHandler;
import com.xius.ericsson.bs.dto.EricssonBillingSystemDTO;
import com.xius.ericsson.bs.dto.GeneralGetDedicatedAccountInformationDTO;
import com.xius.ericsson.bs.dto.GeneralGetDedicatedAccountInformationResponseDTO;
import com.xius.ericsson.bs.singletonClasses.EricssonBillingSystemConfigConstants;
import com.xius.ericsson.bs.singletonClasses.SAXParserSingleton;
import com.xius.tuxedo.jatmi.constants.AgentDTOConstants;
import com.xius.tuxedo.jatmi.dto.AltamiraAgentDTO;

//New Interfaces for Implementation of REQ-2247 by EMPID-2481
public class EricssonReversal {

	private static 	Logger 	log	 = Logger.getLogger(EricssonReversal.class);
	Properties properties = new Properties();
    
	public AltamiraAgentDTO reversalRequestGeneralUpdate(AltamiraAgentDTO altamiraAgentDTO) {
		
		log.info("****** Starting Reversal Request GeneralUpdate Method******");
		EricssonBillingSystemConfigConstants ericssonBillingSystemConfigConstants=  EricssonBillingSystemConfigConstants.getInstance();
		StringBuilder xmlBuilder = new StringBuilder();
		StringBuilder arrayxmlBuilder = new StringBuilder();
		EricssonBillingSystemDTO ericssonBillingSystemDTO= mappingAltamiraAgentDTOtoEricssonBillingSystemDTO(altamiraAgentDTO);
		URL url;
		 HttpURLConnection connection;
		 AltamiraAgentDTO altamiraAgentRespDTO = null;
		
		 try {
			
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

     // for Testing Purpose setting operatorId Manually
       ericssonBillingSystemDTO.setOriginOperatorID("33444343");
        ericssonBillingSystemDTO.setOriginTimeStamp("May 23, 2025 1:14:52 PM");

		xmlBuilder.append("<?xml version=\"1.0\" encoding=\"iso-8859-1\"?>\n")
		          .append("<methodCall>\n")
		          .append("<methodName>GeneralUpdate</methodName>\n")
		          .append("<params><param><value><struct>\n")
		          .append("<member><name>originNodeType</name><value><string>"+ericssonBillingSystemConfigConstants.getOriginNodeType()+"</string></value></member>\n")// originNodeType =  EXT// configurable
		          .append("<member><name>transactionType</name><value><string>"+ericssonBillingSystemConfigConstants.getTOP_RECHARGE_TRANSACTIONTYPE()+"</string></value></member>\n")// configurable
		          .append("<member><name>originHostName</name><value><string>"+ericssonBillingSystemConfigConstants.getOriginHostname()+"</string></value></member>\n")  // originHostName =  PAYMENTM // configurable
		          .append("<member><name>originTransactionID</name><value><string>"+ericssonBillingSystemDTO.getOriginTransactionID()+"</string></value></member>\n") 
			      .append("<member><name>originTimeStamp</name><value><dateTime.iso8601>"+convertingIntoISODateFormat(ericssonBillingSystemDTO.getOriginTimeStamp())+"</dateTime.iso8601></value></member>\n")
		          .append("<member><name>originOperatorID</name><value><string>"+ericssonBillingSystemDTO.getOriginOperatorID()+"</string></value></member>\n") //  originOperatorID =  SCL Client Code of PM 
		          .append("<member><name>subscriberNumberNAI</name><value><int>"+ericssonBillingSystemConfigConstants.getSubscriberNumberNAI()+"</int></value></member>\n") // SubscriberNumberNAI=2 configurable
		          .append("<member><name>subscriberNumber</name><value><string>"+ericssonBillingSystemDTO.getSubscriberNumber()+"</string></value></member>\n")
		          .append("<member><name>transactionCurrency</name><value><string>"+ericssonBillingSystemConfigConstants.getTransactionCurrency()+"</string></value></member>\n");// configurable
					arrayxmlBuilder.append("<member><name>dedicatedAccountUpdateInformation</name><value>\n");
					arrayxmlBuilder.append("<array><data>\n");
					if(ericssonBillingSystemDTO.getGeneralGetDedicatedAccountInformationResponseDTO() != null) {
		          for(GeneralGetDedicatedAccountInformationDTO generalGetDedicatedAccountInformationDTO : ericssonBillingSystemDTO.getGeneralGetDedicatedAccountInformationResponseDTO().getDedicatedAccountInformation()) {
		        	  arrayxmlBuilder.append("<value><struct><member><name>dedicatedAccountID</name><value>\n");
		        	  arrayxmlBuilder.append("<i4>"+ generalGetDedicatedAccountInformationDTO.getDedicatedAccountID() +"</i4></value></member>\n");
		        	  arrayxmlBuilder.append("<member><name>adjustmentAmountRelative</name><value>\n"); // Pending 
		        	  arrayxmlBuilder.append("<string>"+generalGetDedicatedAccountInformationDTO.getDedicatedAccountActiveValue1()+"</string></value></member>\n");
		        	  arrayxmlBuilder.append("<member><name>dedicatedAccountUnitType</name><value>\n");
		        	  arrayxmlBuilder.append("<i4>"+generalGetDedicatedAccountInformationDTO.getDedicatedAccountUnitType()+"</i4></value></member>\n");
		        	  arrayxmlBuilder.append("</struct></value>\n");
		          }
					}
					 
				  arrayxmlBuilder.append("</data></array></value></member>\n");
		          arrayxmlBuilder.append("</struct></value></param></params>\n");
		          arrayxmlBuilder.append("</methodCall>");
		          
		          xmlBuilder = xmlBuilder.append(arrayxmlBuilder);
		          log.info("*** reversalRequestGeneralUpdate Request=====>"+xmlBuilder);
		String xmlRequest = xmlBuilder.toString();
		String transId =altamiraAgentDTO.getValue(AgentDTOConstants.TRANSID);
		altamiraAgentRespDTO = passingXMLRequest(connection, xmlRequest,transId);
		} catch (ConnectException e) {
			altamiraAgentRespDTO = new AltamiraAgentDTO();
			log.info("*** Unable to connect the Billing System URL =====>"+e);
			altamiraAgentRespDTO.setValue(AgentDTOConstants.RESULT_STATUS, "failure");
			altamiraAgentRespDTO.setValue(AgentDTOConstants.ERROR_NUMBER,InternalErrorCodes.UNABLE_TO_CONNECT);
			altamiraAgentRespDTO.setValue(AgentDTOConstants.ERROR_DESC, InternalErrorCodes.UNABLE_TO_CONNECT_DESC);
			altamiraAgentRespDTO.setValue(AgentDTOConstants.ERROR_MSG, "");
	    } 
			catch (SocketTimeoutException e) {
				altamiraAgentRespDTO = new AltamiraAgentDTO();
				log.info("Timeout occurred while receiving XML response:====>" +e);
				altamiraAgentRespDTO.setValue(AgentDTOConstants.RESULT_STATUS, "failure");
				altamiraAgentRespDTO.setValue(AgentDTOConstants.ERROR_NUMBER,InternalErrorCodes.CONNECTION_TIMEOUT);
				altamiraAgentRespDTO.setValue(AgentDTOConstants.ERROR_DESC, InternalErrorCodes.CONNECTION_TIMEOUT_DESC);
				altamiraAgentRespDTO.setValue(AgentDTOConstants.ERROR_MSG, "");
	        } 
		catch (MalformedURLException e) {
			    altamiraAgentRespDTO = new AltamiraAgentDTO();
			    log.info("Invalid URL Exception ==>" +e);
			    altamiraAgentRespDTO.setValue(AgentDTOConstants.RESULT_STATUS, "failure");
			    altamiraAgentRespDTO.setValue(AgentDTOConstants.ERROR_NUMBER, InternalErrorCodes.URL_EXCEPTION);// need to set Error code
			    altamiraAgentRespDTO.setValue(AgentDTOConstants.ERROR_DESC, InternalErrorCodes.URL_EXCEPTION_DESC);
			    altamiraAgentRespDTO.setValue(AgentDTOConstants.ERROR_MSG, "");
		 
            }
		catch (IOException e) {
			altamiraAgentRespDTO = new AltamiraAgentDTO();
			log.info(" IOException occured ==> " +e);
			altamiraAgentRespDTO.setValue(AgentDTOConstants.RESULT_STATUS, "failure");
			altamiraAgentRespDTO.setValue(AgentDTOConstants.ERROR_NUMBER,InternalErrorCodes.BAD_REQUEST);
			altamiraAgentRespDTO.setValue(AgentDTOConstants.ERROR_DESC, InternalErrorCodes.BAD_REQUEST_DESC);
			altamiraAgentRespDTO.setValue(AgentDTOConstants.ERROR_MSG, "");
	       }
		catch (Exception e) {
	    	log.info(" general Exception ======>"+e);
	    	altamiraAgentRespDTO.setValue(AgentDTOConstants.RESULT_STATUS, "failure");
	    	altamiraAgentRespDTO.setValue(AgentDTOConstants.ERROR_NUMBER,InternalErrorCodes.GENERAL_ERROR);
	    	altamiraAgentRespDTO.setValue(AgentDTOConstants.ERROR_DESC, InternalErrorCodes.GENERAL_ERROR_DESC);
	    	altamiraAgentRespDTO.setValue(AgentDTOConstants.ERROR_MSG, "");
			log.info("exception occurred while sending or receiving XML request:"+e);
	       e.printStackTrace();
	      }
		
		log.info("****** reversal Request General Update Method******");
		return altamiraAgentRespDTO;
		
	}
	
	
	public EricssonBillingSystemDTO mappingAltamiraAgentDTOtoEricssonBillingSystemDTO(AltamiraAgentDTO altamiraAgentDTO) {
		
		EricssonBillingSystemDTO  ericssonbillingsystemdto = new EricssonBillingSystemDTO();
		log.info("****** Processing Recharge Request Inputs from PM******");
		log.info("****** OriginTransactionID Input from PM ******" + altamiraAgentDTO.getValue(AgentDTOConstants.TRANSID));
		log.info("****** OriginOperatorID Input from PM******" + altamiraAgentDTO.getValue(AgentDTOConstants.ALTAMIRA_USER_NAME));
		log.info("****** SubscriberNumber Input from PM******" + altamiraAgentDTO.getValue(AgentDTOConstants.SUBSCRIBER_ID));
		log.info("****** TransactionAmount Input from PM******" + altamiraAgentDTO.getValue(AgentDTOConstants.PAYMENT_AMOUNT));
		log.info("****** OriginTimeStamp Input from PM******"+ altamiraAgentDTO.getValue(AgentDTOConstants.TRANSTIME) );

		ericssonbillingsystemdto.setOriginTransactionID(altamiraAgentDTO.getValue(AgentDTOConstants.TRANSID));
		ericssonbillingsystemdto.setOriginOperatorID(altamiraAgentDTO.getValue(AgentDTOConstants.ALTAMIRA_USER_NAME));// (SCL CLIENT CODE OF PM)
		ericssonbillingsystemdto.setSubscriberNumber(altamiraAgentDTO.getValue(AgentDTOConstants.SUBSCRIBER_ID));
		ericssonbillingsystemdto.setTransactionAmount(altamiraAgentDTO.getValue(AgentDTOConstants.PAYMENT_AMOUNT));
		ericssonbillingsystemdto.setOriginTimeStamp(altamiraAgentDTO.getValue(AgentDTOConstants.TRANSTIME));
		ericssonbillingsystemdto.setGeneralGetDedicatedAccountInformationResponseDTO(altamiraAgentDTO.getGeneralGetDedicatedAccountInformationResponseDTO(AgentDTOConstants.GENERAL_GET_DEDICATED_ACCOUNT_LIST));
		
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
		   long  starttime=System.currentTimeMillis();
		    
		WritableByteChannel channel;
		AltamiraAgentDTO altamiraAgentDTO = new AltamiraAgentDTO();
		try {
			
		EricssonBillingSystemConfigConstants ericssonBillingSystemConfigConstants=  EricssonBillingSystemConfigConstants.getInstance();	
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
    		    long  endtime=System.currentTimeMillis();
     		     log.info("Total time taken for reversalApi billingSystem "+(endtime-starttime));
 		
    		    
    		    log.info("Reversal response ============>" + response);
    			GeneralGetDedicatedAccountInformationResponseDTO generalGetDedicatedAccountInformationResponseDTO = xmlToObjectConverterForDedicateAccountOInformation(response);
    			
    			// this condition get access when the reuqest is incorrect
     		    
    			 if(generalGetDedicatedAccountInformationResponseDTO.getFaultCode().length()>0 &&! generalGetDedicatedAccountInformationResponseDTO.getResponseCode().equalsIgnoreCase(AgentDTOConstants.SUCCESS)){
 					log.info(" faultCode : "+generalGetDedicatedAccountInformationResponseDTO.getFaultCode());
 					log.info(" faultString : "+generalGetDedicatedAccountInformationResponseDTO.getFaultString());
 					altamiraAgentDTO.setValue(AgentDTOConstants.RESULT_STATUS, "failure");
 					altamiraAgentDTO.setValue(AgentDTOConstants.ERROR_NUMBER, generalGetDedicatedAccountInformationResponseDTO.getFaultCode());// need to set Error code
 					altamiraAgentDTO.setValue(AgentDTOConstants.ERROR_DESC, generalGetDedicatedAccountInformationResponseDTO.getFaultString());
 					altamiraAgentDTO.setValue(AgentDTOConstants.ERROR_MSG, "");
 			     }
    			 // this condition get access when the transcatiion is success
    			 else if(generalGetDedicatedAccountInformationResponseDTO.getResponseCode().equalsIgnoreCase(AgentDTOConstants.SUCCESS)){
					altamiraAgentDTO.setValue(AgentDTOConstants.RESULT_STATUS, "Success");
				    altamiraAgentDTO.setGeneralGetDedicatedAccountInformationResponseDTO(AgentDTOConstants.GENERAL_GET_DEDICATED_ACCOUNT_LIST, generalGetDedicatedAccountInformationResponseDTO);
				    log.info("altamiraAgentDTO.GENERAL_GET_DEDICATED_ACCOUNT_LIST" + altamiraAgentDTO.getGeneralGetDedicatedAccountInformationResponseDTO(AgentDTOConstants.GENERAL_GET_DEDICATED_ACCOUNT_LIST).toString());
    			 }
    			 // this condition get access when the transcatiion is fail with response code
    		       	
    			 else {
    				 
    					log.info("response code ********** "+generalGetDedicatedAccountInformationResponseDTO.getResponseCode());
    					altamiraAgentDTO.setValue(AgentDTOConstants.RESULT_STATUS, "failure");
    					altamiraAgentDTO.setValue(AgentDTOConstants.ERROR_NUMBER, generalGetDedicatedAccountInformationResponseDTO.getResponseCode());// need to set Error code
    					altamiraAgentDTO.setValue(AgentDTOConstants.ERROR_DESC, "");
    					altamiraAgentDTO.setValue(AgentDTOConstants.ERROR_MSG, "");    	
        		 }
			
    			    
     		
    		   // XMLHttpClient.documentbuild(response);
    		}
		
		catch (ConnectException e) {
			log.info("************** Unable to connect the Billing System URL ***********************");
			altamiraAgentDTO.setValue(AgentDTOConstants.RESULT_STATUS, "failure");
			altamiraAgentDTO.setValue(AgentDTOConstants.ERROR_NUMBER,InternalErrorCodes.UNABLE_TO_CONNECT);
			altamiraAgentDTO.setValue(AgentDTOConstants.ERROR_DESC, InternalErrorCodes.UNABLE_TO_CONNECT_DESC);
			altamiraAgentDTO.setValue(AgentDTOConstants.ERROR_MSG, "");
	        } 
			
		catch (SocketTimeoutException e) {
				log.info("Timeout occurred while receiving XML response:");
				altamiraAgentDTO.setValue(AgentDTOConstants.RESULT_STATUS, "failure");
				altamiraAgentDTO.setValue(AgentDTOConstants.ERROR_NUMBER,InternalErrorCodes.CONNECTION_TIMEOUT);
				altamiraAgentDTO.setValue(AgentDTOConstants.ERROR_DESC, InternalErrorCodes.CONNECTION_TIMEOUT_DESC);
				altamiraAgentDTO.setValue(AgentDTOConstants.ERROR_MSG, "");
	        } 
			
		catch (MalformedURLException e) {
				   
				altamiraAgentDTO.setValue(AgentDTOConstants.RESULT_STATUS, "failure");
				altamiraAgentDTO.setValue(AgentDTOConstants.ERROR_NUMBER,InternalErrorCodes.URL_EXCEPTION);
				altamiraAgentDTO.setValue(AgentDTOConstants.ERROR_DESC, InternalErrorCodes.URL_EXCEPTION_DESC);
				altamiraAgentDTO.setValue(AgentDTOConstants.ERROR_MSG, "");
			    }
		
		catch (IOException e) {
			log.info("************** IOException ***********************");
			altamiraAgentDTO.setValue(AgentDTOConstants.RESULT_STATUS, "failure");
			altamiraAgentDTO.setValue(AgentDTOConstants.ERROR_NUMBER,InternalErrorCodes.BAD_REQUEST);
			altamiraAgentDTO.setValue(AgentDTOConstants.ERROR_DESC, InternalErrorCodes.BAD_REQUEST_DESC);
			altamiraAgentDTO.setValue(AgentDTOConstants.ERROR_MSG, "");
			log.info("Timeout occurred while sending or receiving XML request:");
	        e.printStackTrace();
	        }
		catch (Exception e) {
	    	log.info(" general Exception ======>"+e);
	    	altamiraAgentDTO.setValue(AgentDTOConstants.RESULT_STATUS, "failure");
	    	altamiraAgentDTO.setValue(AgentDTOConstants.ERROR_NUMBER,InternalErrorCodes.GENERAL_ERROR);
	    	altamiraAgentDTO.setValue(AgentDTOConstants.ERROR_DESC, InternalErrorCodes.GENERAL_ERROR_DESC);
	    	altamiraAgentDTO.setValue(AgentDTOConstants.ERROR_MSG, "");
	       e.printStackTrace();
	      }
	    log.info(" altamiraAgentDTO Response  ::: ==> " +altamiraAgentDTO.toString());
	     
		return altamiraAgentDTO;
	}
	
	
	public GeneralGetDedicatedAccountInformationResponseDTO xmlToObjectConverterForDedicateAccountOInformation(String response) {
		long startTime = System.currentTimeMillis();
		// Get the singleton SAXParser instance
		SAXParser parser;
		GeneralGetDedicatedAccountInformationResponseDTO result =null;
		try {
			parser = SAXParserSingleton.getSAXParser();
			ReversalHandler handler = new ReversalHandler();
			parser.parse(new InputSource(new StringReader(response)), handler);
			result = handler.getResponseDTO();
			log.info("result Final =============>" + result);
			long endTime = System.currentTimeMillis();
			// Measure time taken for parsing
			//log.info("Time taken: " + (endTime - startTime) + " ms");
		} 
		catch (SAXException | IOException e1) {
			log.info("Exception occured in xmlToObjectConverterForDedicateAccountOInformation " +e1);
			e1.printStackTrace();
		}
		return result;

	}
	}
	


