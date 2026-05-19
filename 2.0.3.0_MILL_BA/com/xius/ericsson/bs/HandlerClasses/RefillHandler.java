package com.xius.ericsson.bs.HandlerClasses;

import java.util.Stack;

import org.xml.sax.Attributes;
import org.xml.sax.SAXException;
import org.xml.sax.helpers.DefaultHandler;

import com.xius.ericsson.bs.dto.AccountDTO;
import com.xius.ericsson.bs.dto.DedicatedAccountDTO;
import com.xius.ericsson.bs.dto.DedicatedAccountInformationResponseDTO;

public class RefillHandler extends DefaultHandler {

    private DedicatedAccountInformationResponseDTO dedicatedAccountInformationResponseDTO = new DedicatedAccountInformationResponseDTO();
    private DedicatedAccountDTO currentDA;
    private StringBuilder valueBuilder = new StringBuilder();
    private String currentMemberName = "";
    public String responseCode="";
    public String faultCode="";
    public String faultString="";

    private Stack<String> contextStack = new Stack<>();

    public DedicatedAccountInformationResponseDTO getResponseDTO() {
        return dedicatedAccountInformationResponseDTO;
    }
    

    @Override
    public void startElement(String uri, String localName, String qName, Attributes attributes) throws SAXException {
        valueBuilder.setLength(0);

        if (qName.equals("member")) {
            currentMemberName = "";
        }

        if (qName.equals("struct")) {
            if (!contextStack.isEmpty() && contextStack.peek().equals("dedicatedAccountInformation")) {
                currentDA = new DedicatedAccountDTO();
            }
        }
    }

    @Override
    public void characters(char[] ch, int start, int length) throws SAXException {
        valueBuilder.append(ch, start, length);
    }

    @Override
    public void endElement(String uri, String localName, String qName) throws SAXException {
        String val = valueBuilder.toString().trim();
        
        
       
       
        if (qName.equals("name")) {
            currentMemberName = val;
            contextStack.push(currentMemberName);

            // Initialize accounts only when first encountered
            if ("accountBeforeRefill".equals(currentMemberName) && dedicatedAccountInformationResponseDTO.accountBeforeRefill == null) {
            	dedicatedAccountInformationResponseDTO.accountBeforeRefill = new AccountDTO();
            } else if ("accountAfterRefill".equals(currentMemberName) && dedicatedAccountInformationResponseDTO.accountAfterRefill == null) {
            	dedicatedAccountInformationResponseDTO.accountAfterRefill = new AccountDTO();
            }
           
        }

        if (qName.equals("i4") || qName.equals("string") || qName.equals("dateTime.iso8601")) {
            if (currentDA != null && currentMemberName != null) {
                switch (currentMemberName) {
                    case "dedicatedAccountID":
                        currentDA.setDedicatedAccountID(parseIntSafe(val));
                        break;
                    case "dedicatedAccountUnitType":
                        currentDA.setDedicatedAccountUnitType(parseIntSafe(val));
                        break;
                    case "dedicatedAccountValue1":
                        currentDA.setDedicatedAccountValue1(val);
                        break;
                    case "expiryDate":
                        currentDA.setExpiryDate(val);
                        break;
                    case "startDate":
                        currentDA.setStartDate(val);
                        break;
                       }
            }
            else if ("responseCode".equalsIgnoreCase(currentMemberName)) {
      		  dedicatedAccountInformationResponseDTO.setResponseCode(val);
          	
      	  
      	  }
            else if ("originTransactionID".equalsIgnoreCase(currentMemberName)) {
        		  dedicatedAccountInformationResponseDTO.setResponseCode(val);
            	
        	  
        	  }
            
            
            
            else if ("faultCode".equalsIgnoreCase(currentMemberName)) {
        		  dedicatedAccountInformationResponseDTO.setFaultCode(val);
            	
        		  
        	  }
            else if ("faultString".equalsIgnoreCase(currentMemberName)) {
        		  dedicatedAccountInformationResponseDTO.setFaultString(val);
            	
        	    	  
        	  }
        }
       
		
        if (qName.equals("struct")) {
            if (currentDA != null && !contextStack.isEmpty() && contextStack.contains("dedicatedAccountInformation")) {
                if (contextStack.contains("accountBeforeRefill")) {
                	dedicatedAccountInformationResponseDTO.accountBeforeRefill.dedicatedAccountInformation.add(currentDA);
                } else if (contextStack.contains("accountAfterRefill")) {
                	dedicatedAccountInformationResponseDTO.accountAfterRefill.dedicatedAccountInformation.add(currentDA);
                }
                currentDA = null;
            }
        }
        
       
        
   
        if (qName.equals("member") && !contextStack.isEmpty()) {
            contextStack.pop(); // Pop the context as you exit the member
        }

        valueBuilder.setLength(0);
    }

    private Integer parseIntSafe(String s) {
        try {
            return Integer.parseInt(s);
        } catch (Exception e) {
            return null;
        }
    }
}

