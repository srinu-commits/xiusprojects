package com.xius.ericsson.bs.HandlerClasses;

import java.util.ArrayList;
import java.util.List;

import org.xml.sax.Attributes;
import org.xml.sax.helpers.DefaultHandler;

import com.xius.ericsson.bs.dto.GeneralGetDedicatedAccountInformationDTO;
import com.xius.ericsson.bs.dto.GeneralGetDedicatedAccountInformationResponseDTO;

public class SubscriberGeneralGetDedicatedInfoHandler extends DefaultHandler {
	
private GeneralGetDedicatedAccountInformationResponseDTO dedicatedAccountInformationResponseDTO = new GeneralGetDedicatedAccountInformationResponseDTO();
private GeneralGetDedicatedAccountInformationDTO currentDedicatedAccount;
private List<GeneralGetDedicatedAccountInformationDTO> dedicatedAccounts = new ArrayList<>();

private StringBuilder currentText = new StringBuilder();
private String currentFieldName = "";
private boolean inDedicatedAccountInfo = false;

public GeneralGetDedicatedAccountInformationResponseDTO getResponseDTO() {
    return dedicatedAccountInformationResponseDTO;
}

@Override
public void startElement(String uri, String localName, String qName, Attributes attributes) {
    if ("name".equals(qName) || "string".equals(qName) || "i4".equals(qName) || "dateTime.iso8601".equals(qName)) {
        currentText.setLength(0);  // Clear text buffer for new element
    }

    if ("struct".equals(qName) && inDedicatedAccountInfo) {
        currentDedicatedAccount = new GeneralGetDedicatedAccountInformationDTO();
    }
}

@Override
public void endElement(String uri, String localName, String qName) {
    String value = currentText.toString().trim();

    if ("name".equals(qName)) {
        currentFieldName = value;

        if ("dedicatedAccountInformation".equals(currentFieldName)) {
            inDedicatedAccountInfo = true;
        }

    } else if ("string".equals(qName) || "i4".equals(qName) || "dateTime.iso8601".equals(qName)) {
        if (inDedicatedAccountInfo && currentDedicatedAccount != null) {
            switch (currentFieldName) {
                case "dedicatedAccountActiveValue1":
                    currentDedicatedAccount.setDedicatedAccountActiveValue1(value);
                    break;
                case "dedicatedAccountID":
                    currentDedicatedAccount.setDedicatedAccountID(value);
                    break;
                case "dedicatedAccountUnitType":
                    currentDedicatedAccount.setDedicatedAccountUnitType(value);
                    break;
                case "dedicatedAccountValue1":
                    currentDedicatedAccount.setDedicatedAccountValue1(value);
                    break;
                case "expiryDate":
                    currentDedicatedAccount.setExpiryDate(value);
                    break;
                case "startDate":
                    currentDedicatedAccount.setStartDate(value);
                    break;
            }
            
            
                  
        }
        else if ("responseCode".equalsIgnoreCase(currentFieldName)) {
        	dedicatedAccountInformationResponseDTO.setResponseCode(value);
        	
    	  
    	  }
          else if ("faultCode".equalsIgnoreCase(currentFieldName)) {
        	  dedicatedAccountInformationResponseDTO.setFaultCode(value);
          	
      		  
      	  }
          else if ("faultString".equalsIgnoreCase(currentFieldName)) {
        	  dedicatedAccountInformationResponseDTO.setFaultString(value);
          	
      	    	  
      	  }

    } else if ("struct".equals(qName) && inDedicatedAccountInfo && currentDedicatedAccount != null) {
        dedicatedAccounts.add(currentDedicatedAccount);
        currentDedicatedAccount = null;

    } else if ("array".equals(qName) && inDedicatedAccountInfo) {
        inDedicatedAccountInfo = false;
        dedicatedAccountInformationResponseDTO.setDedicatedAccountInformation(dedicatedAccounts);
    }
}

@Override
public void characters(char[] ch, int start, int length) {
    currentText.append(ch, start, length);
}
}


