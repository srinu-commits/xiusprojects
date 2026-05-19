package com.xius.ericsson.bs.integrationImpl;

import java.io.ByteArrayInputStream;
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
import com.xius.ericsson.bs.HandlerClasses.SubscriberGeneralGetDedicatedInfoHandler;
import com.xius.ericsson.bs.HandlerClasses.SubscriberInfoGeneralGetHandler;
import com.xius.ericsson.bs.dto.EricssonBillingSystemDTO;
import com.xius.ericsson.bs.dto.GeneralGetDedicatedAccountInformationResponseDTO;
import com.xius.ericsson.bs.dto.SubscriberInfoGeneralGetResponseDTO;
import com.xius.ericsson.bs.singletonClasses.EricssonBillingSystemConfigConstants;
import com.xius.ericsson.bs.singletonClasses.SAXParserSingleton;
import com.xius.tuxedo.jatmi.constants.AgentDTOConstants;
import com.xius.tuxedo.jatmi.dto.AltamiraAgentDTO;

public class SubscriberInfoGeneralGet {
	private static 	Logger 	log	 = Logger.getLogger(SubscriberInfoGeneralGet.class);
	
	
	 Properties properties = new Properties();

   
	public AltamiraAgentDTO subscriberGeneralGet(AltamiraAgentDTO altamiraAgentDTO) {
		
		log.info("****** Starting subscriber Info General Get Method******");
		EricssonBillingSystemConfigConstants ericssonBillingSystemConfigConstants=  EricssonBillingSystemConfigConstants.getInstance();
		StringBuilder xmlBuilder = new StringBuilder();
		EricssonBillingSystemDTO ericssonBillingSystemDTO= mappingAltamiraAgentDTOtoEricssonBillingSystemDTO(altamiraAgentDTO);
		AltamiraAgentDTO altamiraAgenResptDTO= null;
		URL url;
		 HttpURLConnection connection;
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

        xmlBuilder.append("<?xml version=\"1.0\" encoding=\"iso-8859-1\"?>\n")
		          .append("<methodCall>\n")
		          .append("<methodName>GeneralGet</methodName>\n")
		          .append("<params><param><value><struct>\n")
		          .append("<member><name>originNodeType</name><value><string>"+ericssonBillingSystemConfigConstants.getOriginNodeType()+"</string></value></member>\n")// originNodeType =  EXT
		          .append("<member><name>originHostName</name><value><string>"+ericssonBillingSystemConfigConstants.getOriginHostname()+"</string></value></member>\n") // originHostName =  PAYMENTM 
		          .append("<member><name>originTransactionID</name><value><string>"+ericssonBillingSystemDTO.getOriginTransactionID()+"</string></value></member>\n") 
		          .append("<member><name>originTimeStamp</name><value><dateTime.iso8601>"+convertingIntoISODateFormat(ericssonBillingSystemDTO.getOriginTimeStamp())+"</dateTime.iso8601></value></member>\n")
		          .append("<member><name>originOperatorID</name><value><string>"+ericssonBillingSystemDTO.getOriginOperatorID()+"</string></value></member>\n")
		          .append("<member><name>subscriberNumberNAI</name><value><int>"+ericssonBillingSystemConfigConstants.getSubscriberNumberNAI()+"</int></value></member>\n")//subscriberNumberNAI =	 2 
		          .append("<member><name>subscriberNumber</name><value><string>"+ericssonBillingSystemDTO.getSubscriberNumber()+"</string></value></member>\n")
		          .append("<member><name>negotiatedCapabilities</name>") // Configurable
		          .append("<value><array><data>")
		          .append("<value><int>"+ericssonBillingSystemConfigConstants.getNegotiatedcapabilities_one()+"</int></value>")
		          .append("<value><int>"+ericssonBillingSystemConfigConstants.getNegotiatedcapabilities_two()+"</int></value>")
		          .append("</data></array></value></member>\n")
		          .append("<member><name>requestSubscriberInformationFlag</name><value><boolean>"+ericssonBillingSystemConfigConstants.getRequestSubscriberInformationFlag()+"</boolean></value></member>\n") // Configurable
		          .append("<member><name>requestOfferInformationFlag</name><value><boolean>"+ericssonBillingSystemConfigConstants.getRequestOfferInformationFlag()+"</boolean></value></member>\n")  // Configurable
		          .append("<member><name>requestActiveOffersFlag</name><value><boolean>"+ericssonBillingSystemConfigConstants.getRequestActiveOffersFlag()+"</boolean></value></member>\n") // Configurable
		          .append("<member><name>getUsageThresholdsAndCountersFlag</name><value><boolean>"+ericssonBillingSystemConfigConstants.getUsageThresholdsAndCountersFlag()+"</boolean></value></member>\n")  // Configurable
		          .append("<member><name>requestDedicatedAccountInformationFlag</name><value><boolean>"+ericssonBillingSystemConfigConstants.getRequestDedicatedAccountInformationFlag()+"</boolean></value></member>\n")  // Configurable
		          .append("<member><name>requestAccumulatorsFlag</name><value><boolean>"+ericssonBillingSystemConfigConstants.getRequestAccumulatorsFlag()+"</boolean></value></member>\n")  // Configurable
		          .append("<member><name>requestPamInformationFlag</name><value><boolean>"+ericssonBillingSystemConfigConstants.getRequestPamInformationFlag()+"</boolean></value></member>\n")  // Configurable
		          .append("<member><name>messageCapabilityFlag</name><value><struct>")
		          .append("<member><name>requestAttributesFlag</name><value><boolean>"+ericssonBillingSystemConfigConstants.getRequestAttributesFlag()+"</boolean></value></member>\n")  // Configurable
		          .append("</struct></value></param></params>\n")
		          .append("</methodCall>");
       
       log.info("generalGet Request xmlBuilder" + xmlBuilder);
		String xmlRequest = xmlBuilder.toString();
		 altamiraAgenResptDTO= 	passingXMLRequest(connection, xmlRequest, altamiraAgentDTO);
		}catch (ConnectException e) {
			altamiraAgenResptDTO = new AltamiraAgentDTO();
			log.info("***Exception occured Unable to connect the Billing System URL :  ==>"+e);
			altamiraAgenResptDTO.setValue(AgentDTOConstants.RESULT_STATUS, "failure");
			altamiraAgenResptDTO.setValue(AgentDTOConstants.ERROR_NUMBER,InternalErrorCodes.UNABLE_TO_CONNECT);
			altamiraAgenResptDTO.setValue(AgentDTOConstants.ERROR_DESC, InternalErrorCodes.UNABLE_TO_CONNECT_DESC);
			altamiraAgenResptDTO.setValue(AgentDTOConstants.ERROR_MSG, "");
	    } 
			catch (SocketTimeoutException e) {
				altamiraAgenResptDTO = new AltamiraAgentDTO();
				log.info("Timeout occurred while receiving XML response: ==>"+e);
				altamiraAgenResptDTO.setValue(AgentDTOConstants.RESULT_STATUS, "failure");
				altamiraAgenResptDTO.setValue(AgentDTOConstants.ERROR_NUMBER,InternalErrorCodes.CONNECTION_TIMEOUT);
				altamiraAgenResptDTO.setValue(AgentDTOConstants.ERROR_DESC, InternalErrorCodes.CONNECTION_TIMEOUT_DESC);
				altamiraAgenResptDTO.setValue(AgentDTOConstants.ERROR_MSG, "");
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
			e.printStackTrace();
			e.getStackTrace();
	    	log.info(" general Exception==> "+e);
	    	altamiraAgentDTO.setValue(AgentDTOConstants.RESULT_STATUS, "failure");
	    	altamiraAgentDTO.setValue(AgentDTOConstants.ERROR_NUMBER,InternalErrorCodes.GENERAL_ERROR);
	    	altamiraAgentDTO.setValue(AgentDTOConstants.ERROR_DESC, InternalErrorCodes.GENERAL_ERROR_DESC);
	    	altamiraAgentDTO.setValue(AgentDTOConstants.ERROR_MSG, "");
			log.info("exception occurred while sending or receiving XML request:"+"");
			e.printStackTrace();
	    }
		
		log.info("****** Ending Enquiry Request Refil Method******");
		return altamiraAgenResptDTO;
		
	}
	
	
	public EricssonBillingSystemDTO mappingAltamiraAgentDTOtoEricssonBillingSystemDTO(AltamiraAgentDTO altamiraAgentDTO) {
		
		EricssonBillingSystemDTO  ericssonbillingsystemdto = new EricssonBillingSystemDTO();
		log.info("****** Processing General Get Request Inputs from PM******");
		log.info("****** OriginTransactionID Input from PM ******" + altamiraAgentDTO.getValue(AgentDTOConstants.TRANSID));
		log.info("****** OriginOperatorID Input from PM******" + altamiraAgentDTO.getValue(AgentDTOConstants.ALTAMIRA_USER_NAME));
		log.info("****** SubscriberNumber Input from PM******" + altamiraAgentDTO.getValue(AgentDTOConstants.SUBSCRIBER_ID));
		log.info("****** OriginTimeStamp Input from PM******"+ altamiraAgentDTO.getValue(AgentDTOConstants.TRANSTIME) );

		ericssonbillingsystemdto.setOriginOperatorID(altamiraAgentDTO.getValue(AgentDTOConstants.ALTAMIRA_USER_NAME));// (SCL CLIENT CODE OF PM)
		ericssonbillingsystemdto.setSubscriberNumber(altamiraAgentDTO.getValue(AgentDTOConstants.SUBSCRIBER_ID));
		ericssonbillingsystemdto.setOriginTransactionID(altamiraAgentDTO.getValue(AgentDTOConstants.TRANSID));
		ericssonbillingsystemdto.setOriginTimeStamp(altamiraAgentDTO.getValue(AgentDTOConstants.TRANSTIME));
		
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

	public AltamiraAgentDTO passingXMLRequest(HttpURLConnection connection, String xmlRequest,AltamiraAgentDTO altamiraAgentdto ) {
		EricssonBillingSystemConfigConstants ericssonBillingSystemConfigConstants=  EricssonBillingSystemConfigConstants.getInstance();
			
		WritableByteChannel channel;
		AltamiraAgentDTO altamiraAgentDTO = new AltamiraAgentDTO();
		try {
			long  Apistarttime=System.currentTimeMillis();
			String flagEnable=altamiraAgentdto.getValue(AgentDTOConstants.REVERSAL_ENQUIRY_FLAG);
			String transId=altamiraAgentdto.getValue(AgentDTOConstants.TRANSID);
		
			channel = Channels.newChannel(connection.getOutputStream());
			ByteBuffer buffer = ByteBuffer.wrap(xmlRequest.getBytes("ISO-8859-1"));
			channel.write(buffer);
			channel.close();
			long starttime = System.currentTimeMillis();
			InputStream inputStream = connection.getInputStream();
			ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
			byte[] byt = new byte[Integer.parseInt(ericssonBillingSystemConfigConstants.getByteSize())]; // 8 KB buffer
	    	int bytesRead;
			// Read data in large chunks
			while ((bytesRead = inputStream.read(byt)) != -1) {
				byteArrayOutputStream.write(byt, 0, bytesRead);
			}
			// Convert byte array to string
			String response = byteArrayOutputStream.toString(StandardCharsets.UTF_8.name());
		    log.info("**** total time taken for billingSystem API ***** in "+(System.currentTimeMillis()-Apistarttime)+" milliSec");
	    		
			// based on REVERSAL_ENQUIRY_FLAG Value will execute the this two blocks of codes 
			// 
			log.info("REVERSAL_ENQUIRY_FLAG========> " + flagEnable);
		
			
			if (flagEnable.equalsIgnoreCase("N")) {
				try {
					SubscriberInfoGeneralGetResponseDTO subscriberInfoGeneralGetResponseDTO = xmlToObjectConverter(response);
					
					altamiraAgentDTO.setValue(AgentDTOConstants.TRANSID, transId);
					
					// XMLHttpClient.documentbuild(response);
					if(subscriberInfoGeneralGetResponseDTO.getFaultCode().length()>0 &&! subscriberInfoGeneralGetResponseDTO.getResponseCode().equalsIgnoreCase(AgentDTOConstants.SUCCESS)){
						log.info(" faultCode : "+subscriberInfoGeneralGetResponseDTO.getFaultCode());
						log.info(" faultString : "+subscriberInfoGeneralGetResponseDTO.getFaultString());
						altamiraAgentDTO.setValue(AgentDTOConstants.RESULT_STATUS, "failure");
						altamiraAgentDTO.setValue(AgentDTOConstants.ERROR_NUMBER, subscriberInfoGeneralGetResponseDTO.getFaultCode());// need to set Error code
						altamiraAgentDTO.setValue(AgentDTOConstants.ERROR_DESC, subscriberInfoGeneralGetResponseDTO.getFaultString());
						altamiraAgentDTO.setValue(AgentDTOConstants.ERROR_MSG, "");
							
					}
					// success response is 0
					else if(subscriberInfoGeneralGetResponseDTO.getResponseCode().equalsIgnoreCase(AgentDTOConstants.SUCCESS)){
							subscriberStatusValidation(subscriberInfoGeneralGetResponseDTO, ericssonBillingSystemConfigConstants, altamiraAgentDTO);
						
					} 
					// error mapping from billing agent to pm object
					else {
						log.info("response Code ********** "+subscriberInfoGeneralGetResponseDTO.getResponseCode());
						altamiraAgentDTO.setValue(AgentDTOConstants.RESULT_STATUS, "failure");
						altamiraAgentDTO.setValue(AgentDTOConstants.ERROR_NUMBER, subscriberInfoGeneralGetResponseDTO.getResponseCode());// need to set Error code
						altamiraAgentDTO.setValue(AgentDTOConstants.ERROR_DESC, "");
						altamiraAgentDTO.setValue(AgentDTOConstants.ERROR_MSG, "");
					}
					
					
				    
	    		 
					}
				catch (Exception e) {
					log.info("Exception occura while passingXMLRequest Normal Subscriber Enquiry Value ===>"
							+ altamiraAgentDTO.getValue(AgentDTOConstants.REVERSAL_ENQUIRY_FLAG), e);
					altamiraAgentDTO.setValue(AgentDTOConstants.RESULT_STATUS, "failure");
					altamiraAgentDTO.setValue(AgentDTOConstants.ERROR_NUMBER, InternalErrorCodes.GENERAL_ERROR);// need to set Error code
					altamiraAgentDTO.setValue(AgentDTOConstants.ERROR_DESC, InternalErrorCodes.GENERAL_ERROR_DESC);
					altamiraAgentDTO.setValue(AgentDTOConstants.ERROR_MSG, "");
				}
				
		
				
				
			}
			
			// this logic excecuted during reversal enquiry
			else if (flagEnable.equalsIgnoreCase("Y")){
				// GeneralGet Enquiry Respsonse for REVERSAL
				try {
					GeneralGetDedicatedAccountInformationResponseDTO generalGetDedicatedAccountInformationResponseDTO = xmlToObjectConverterForDedicateAccountOInformation(response);
					// Invalid data reuest then this code executes
					if(generalGetDedicatedAccountInformationResponseDTO.getFaultCode().length()>0 &&! generalGetDedicatedAccountInformationResponseDTO.getResponseCode().equalsIgnoreCase(AgentDTOConstants.SUCCESS))
					{
						log.info(" faultCode : "+generalGetDedicatedAccountInformationResponseDTO.getFaultCode());
						log.info(" faultString : "+generalGetDedicatedAccountInformationResponseDTO.getFaultString());
						altamiraAgentDTO.setValue(AgentDTOConstants.RESULT_STATUS, "failure");
						altamiraAgentDTO.setValue(AgentDTOConstants.ERROR_NUMBER, generalGetDedicatedAccountInformationResponseDTO.getFaultCode());// need to set Error code
						altamiraAgentDTO.setValue(AgentDTOConstants.ERROR_DESC, generalGetDedicatedAccountInformationResponseDTO.getFaultString());
						altamiraAgentDTO.setValue(AgentDTOConstants.ERROR_MSG, "");
					}
					
					//after successful enquiry this code executes
					else if(generalGetDedicatedAccountInformationResponseDTO.getResponseCode().equalsIgnoreCase(AgentDTOConstants.SUCCESS))
					{
						
					altamiraAgentDTO.setValue(AgentDTOConstants.RESULT_STATUS, "Success");
					altamiraAgentDTO.setGeneralGetDedicatedAccountInformationResponseDTO(AgentDTOConstants.GENERAL_GET_DEDICATED_ACCOUNT_LIST, generalGetDedicatedAccountInformationResponseDTO);
					
					log.info("altamiraAgentDTO.GENERAL_GET_DEDICATED_ACCOUNT_LIST" + altamiraAgentDTO.getGeneralGetDedicatedAccountInformationResponseDTO(AgentDTOConstants.GENERAL_GET_DEDICATED_ACCOUNT_LIST).toString());
					}
					else
					{
						altamiraAgentDTO.setValue(AgentDTOConstants.RESULT_STATUS, "failure");
						altamiraAgentDTO.setValue(AgentDTOConstants.ERROR_NUMBER, generalGetDedicatedAccountInformationResponseDTO.getResponseCode());// need to set Error code
					}
					
				} catch (Exception e) {
					log.info("passingXMLRequest REVERSAL_ENQUIRY_FLAG Value ===>"
							+ altamiraAgentDTO.getValue(AgentDTOConstants.REVERSAL_ENQUIRY_FLAG), e);
					altamiraAgentDTO.setValue(AgentDTOConstants.RESULT_STATUS, "failure");
					altamiraAgentDTO.setValue(AgentDTOConstants.ERROR_NUMBER, InternalErrorCodes.GENERAL_ERROR);// need to set Error code
					altamiraAgentDTO.setValue(AgentDTOConstants.ERROR_DESC, InternalErrorCodes.GENERAL_ERROR_DESC);
					altamiraAgentDTO.setValue(AgentDTOConstants.ERROR_MSG, "");
				}
				  	

				
				
			}
			
		} catch (ConnectException e) {
			log.info("  Exception occured Unable to connect the Billing System URL ===> " +e);
			altamiraAgentDTO.setValue(AgentDTOConstants.RESULT_STATUS, "failure");
			altamiraAgentDTO.setValue(AgentDTOConstants.ERROR_NUMBER,InternalErrorCodes.UNABLE_TO_CONNECT);
			altamiraAgentDTO.setValue(AgentDTOConstants.ERROR_DESC, InternalErrorCodes.UNABLE_TO_CONNECT_DESC);
			altamiraAgentDTO.setValue(AgentDTOConstants.ERROR_MSG, "");
	    } 
			
		catch (SocketTimeoutException e) {
				log.info(" Exception Timeout occurred while receiving XML response:==> " +e);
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
	    	log.info(" general Exception==> "+e);
	    	altamiraAgentDTO.setValue(AgentDTOConstants.RESULT_STATUS, "failure");
	    	altamiraAgentDTO.setValue(AgentDTOConstants.ERROR_NUMBER,InternalErrorCodes.GENERAL_ERROR);
	    	altamiraAgentDTO.setValue(AgentDTOConstants.ERROR_DESC, InternalErrorCodes.GENERAL_ERROR_DESC);
	    	altamiraAgentDTO.setValue(AgentDTOConstants.ERROR_MSG, "");
			log.info("exception occurred while sending or receiving XML request:"+e);
	    }
		
		log.info(" altamiraAgentDTO Response =============== ::"+altamiraAgentDTO.toString());
	
		return altamiraAgentDTO;
	}
	
	
	public SubscriberInfoGeneralGetResponseDTO xmlToObjectConverter(String response) {
		long startTime = System.currentTimeMillis();
		// Get the singleton SAXParser instance
		SubscriberInfoGeneralGetResponseDTO subscriberInfoGeneralGetResponseDTO = new  SubscriberInfoGeneralGetResponseDTO();
		SAXParser parser;
		try {
			parser = SAXParserSingleton.getSAXParser();
			//log.info("parserinstance taken: " + (System.currentTimeMillis() - startTime) + " ms");
			SubscriberInfoGeneralGetHandler handler = new SubscriberInfoGeneralGetHandler();
			InputStream is = new ByteArrayInputStream(response.getBytes());
			parser.parse(is, handler);
			log.info("responseCode " +handler.responseCode);
			log.info("activationDate " + handler.activationDate);
			log.info("serviceRemovalDate " + handler.serviceRemovalDate);
			log.info("temporarlyblockedflag"+handler.temporaryBlockedFlag);
			log.info("activationStatusflag"+handler.activationStatusFlag);
			subscriberInfoGeneralGetResponseDTO.setFaultCode(handler.faultCode);
			subscriberInfoGeneralGetResponseDTO.setFaultString(handler.faultString);
			subscriberInfoGeneralGetResponseDTO.setResponseCode(handler.responseCode);		
			subscriberInfoGeneralGetResponseDTO.setActivationDate(handler.activationDate);
			subscriberInfoGeneralGetResponseDTO.setServiceRemovalDate(handler.serviceRemovalDate);
			subscriberInfoGeneralGetResponseDTO.setActivationStatusFlag(handler.activationStatusFlag);
			subscriberInfoGeneralGetResponseDTO.setTemporaryBlockedFlag(handler.temporaryBlockedFlag);
			log.info("Activation Date form Billing System =============> " + subscriberInfoGeneralGetResponseDTO.getActivationDate());
			log.info("Service Removal Date form Billing System =============> " + subscriberInfoGeneralGetResponseDTO.getServiceRemovalDate());
			//log.info("parsing conversion taken: " + (System.currentTimeMillis() - startTime) + " ms");
			long endTime = System.currentTimeMillis();
			// Measure time taken for parsing
			log.info("Time taken: " + (endTime - startTime) + " ms");
		} catch (SAXException | IOException e1) {
			log.info("exception occured in xmlToObjectConverter " +e1);
			
			//e1.printStackTrace();
		}
		return subscriberInfoGeneralGetResponseDTO;
	}
	
	public GeneralGetDedicatedAccountInformationResponseDTO xmlToObjectConverterForDedicateAccountOInformation(String response) {
		long startTime = System.currentTimeMillis();
		// Get the singleton SAXParser instance
		SAXParser parser;
		GeneralGetDedicatedAccountInformationResponseDTO result =null;
		try {
			parser = SAXParserSingleton.getSAXParser();
		//	log.info("response" + response);
			SubscriberGeneralGetDedicatedInfoHandler handler = new SubscriberGeneralGetDedicatedInfoHandler();
			parser.parse(new InputSource(new StringReader(response)), handler);
			result = handler.getResponseDTO();
			long endTime = System.currentTimeMillis();
			// Measure time taken for parsing
			log.info("Time taken: " + (endTime - startTime) + " ms");
		} catch (SAXException  | IOException e1) {
			// TODO Auto-generated catch block
			log.info("exception occured in xmlToObjectConverter " +e1);
			//e1.printStackTrace();
		}
		return result;

	}
	
	
    public static AltamiraAgentDTO subscriberStatusValidation(SubscriberInfoGeneralGetResponseDTO subscriberInfoGeneralGetResponseDTO,EricssonBillingSystemConfigConstants ericssonBillingSystemConfigConstants,AltamiraAgentDTO altamiraAgentDTO) {
    	
    	boolean serviceDateGreaterComparewithCurrentDate=false;
    	boolean serviceDateLesserComparewithCurrentDate=false;
    	
    	if(!subscriberInfoGeneralGetResponseDTO.getServiceRemovalDate().trim().isEmpty()) {
    		
    	LocalDateTime currentDate = LocalDateTime.now();
		String input = subscriberInfoGeneralGetResponseDTO.getServiceRemovalDate().trim();
		String trimmed = input.substring(0, input.length() - 5); // remove '+0000'

		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyyMMdd'T'HH:mm:ss");
		LocalDateTime serviceRemovalDate = LocalDateTime.parse(trimmed, formatter);
		String currentDateString = currentDate.format(DateTimeFormatter.ISO_DATE_TIME);
		String serviceRemovalString = serviceRemovalDate.format(DateTimeFormatter.ISO_DATE_TIME);
		log.info("ISO 8601 currentDate Format: " + currentDateString);
		log.info("ISO 8601 ServiceRemovalDate Format:  " + serviceRemovalDate);
    	
		
		if(serviceRemovalString.compareTo(currentDateString)>=0) {
			
		serviceDateGreaterComparewithCurrentDate=true;
		}
		else {
			
		serviceDateLesserComparewithCurrentDate=true;	
		}
    	
    	}
		
		String ActivationDate= subscriberInfoGeneralGetResponseDTO.getActivationDate().isEmpty()?null:subscriberInfoGeneralGetResponseDTO.getActivationDate();
		String temporaryBlockedFlag=subscriberInfoGeneralGetResponseDTO.getTemporaryBlockedFlag().isEmpty()?"0":subscriberInfoGeneralGetResponseDTO.getTemporaryBlockedFlag();
		String activationStatusFlag=subscriberInfoGeneralGetResponseDTO.getActivationStatusFlag().isEmpty()?"0":subscriberInfoGeneralGetResponseDTO.getActivationStatusFlag();
		
		log.info("ISO 8601 ActivationDate Format:  "+ subscriberInfoGeneralGetResponseDTO.getActivationDate());
		log.info("  activationStatusFlag : "+activationStatusFlag);
		log.info("  temporaryBlockedFlag : "+temporaryBlockedFlag);
    	
    	
    	
    	//	Note: for success scenario 01
		//	activationDate is not null 
		//	activationStatusFlag   = 1
		//	serviceRemovalDate 	>=	current date 
		//	temporaryBlockedFlag ==>  the parameter does not exist in the response OR is 0
			
		if (ActivationDate != null&& (subscriberInfoGeneralGetResponseDTO.getActivationStatusFlag().equalsIgnoreCase("1"))&&(subscriberInfoGeneralGetResponseDTO.getTemporaryBlockedFlag().equalsIgnoreCase("0"))&&serviceDateGreaterComparewithCurrentDate)
		{
				
				altamiraAgentDTO.setValue(AgentDTOConstants.RESULT_STATUS, "Success");


		 } 
		  // Note :for success scenario 02
	      // activationDate ==>  the parameter does not exist in the response.
		  // activationStatusFlag   = 0
		  // serviceRemovalDate  ==> the parameter does not exist in the response.
	     //	 temporaryBlockedFlag ==>  the parameter does not exist in the response

		else if(ActivationDate == null&& (subscriberInfoGeneralGetResponseDTO.getActivationStatusFlag().equalsIgnoreCase("0"))&&subscriberInfoGeneralGetResponseDTO.getServiceRemovalDate().isEmpty()&&(subscriberInfoGeneralGetResponseDTO.getTemporaryBlockedFlag().equalsIgnoreCase("0")))
		{
		
			altamiraAgentDTO.setValue(AgentDTOConstants.RESULT_STATUS, "failure");
			altamiraAgentDTO.setValue(AgentDTOConstants.ERROR_NUMBER, ericssonBillingSystemConfigConstants.getInActiveLineErrNo());// need to set Error code
			altamiraAgentDTO.setValue(AgentDTOConstants.ERROR_DESC, ericssonBillingSystemConfigConstants.getInActiveLineErrDesc());
			
		}
		
		// Note :scenario 03
		//activationDate is not null 
		//activationStatusFlag   = 1
		//serviceRemovalDate 	>=	current date 
		//temporaryBlockedFlag  = 1
		
		  else if(ActivationDate!=null &&(subscriberInfoGeneralGetResponseDTO.getActivationStatusFlag().equalsIgnoreCase("1"))&&(subscriberInfoGeneralGetResponseDTO.getTemporaryBlockedFlag().equalsIgnoreCase("1"))&& serviceDateGreaterComparewithCurrentDate){
				
	    altamiraAgentDTO.setValue(AgentDTOConstants.RESULT_STATUS, "failure");
		altamiraAgentDTO.setValue(AgentDTOConstants.ERROR_NUMBER, ericssonBillingSystemConfigConstants.getRefillNotAllowedErrNo());// need to set Error code
		altamiraAgentDTO.setValue(AgentDTOConstants.ERROR_DESC, ericssonBillingSystemConfigConstants.getRefillNotAllowedErrDesc());
		
    		
		}
		 // Note :scenario 04
		//activationDate is not null 
		//activationStatusFlag   = 1
		//serviceRemovalDate 	<	current date 
		//temporaryBlockedFlag  = 1

      else if(ActivationDate!=null &&subscriberInfoGeneralGetResponseDTO.getActivationStatusFlag().equalsIgnoreCase("1")&&(subscriberInfoGeneralGetResponseDTO.getTemporaryBlockedFlag().equalsIgnoreCase("1"))&&serviceDateLesserComparewithCurrentDate){
			
    		altamiraAgentDTO.setValue(AgentDTOConstants.RESULT_STATUS, "failure");
			altamiraAgentDTO.setValue(AgentDTOConstants.ERROR_NUMBER, ericssonBillingSystemConfigConstants.getRefillNotAllowedErrNo());// need to set Error code
			altamiraAgentDTO.setValue(AgentDTOConstants.ERROR_DESC, ericssonBillingSystemConfigConstants.getRefillNotAllowedErrDesc());
			
		}
		
      else {
    	altamiraAgentDTO.setValue(AgentDTOConstants.RESULT_STATUS, "failure");
    	altamiraAgentDTO.setValue(AgentDTOConstants.ERROR_NUMBER, ericssonBillingSystemConfigConstants.getSubEnqGeneralError());// need to set Error code
		altamiraAgentDTO.setValue(AgentDTOConstants.ERROR_DESC, ericssonBillingSystemConfigConstants.getSubEnqGeneralErrorDesc());
 
      }
		
    	return altamiraAgentDTO;
    	
     } 	
	
	
}
