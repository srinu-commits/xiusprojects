package com.xius.ericsson.bs.HandlerClasses;

import org.xml.sax.Attributes;
import org.xml.sax.helpers.DefaultHandler;

import com.xius.ericsson.bs.dto.EricssionBillingSystemMappingDTO;

public class SubscriberInfoGeneralGetHandler extends DefaultHandler {
 //   private StringBuilder currentText = new StringBuilder();
    private EricssionBillingSystemMappingDTO methodResponse = new EricssionBillingSystemMappingDTO();
    public String currentElement = "";
    public String serviceRemovalDate = "";
    public String activationDate = "";
    public String activationStatusFlag="";// ADDED ON 18072025BY 2475
    public String temporaryBlockedFlag="";// ADDED ON 18072025BY 2475
    public String responseCode="";
    public String faultCode = "";
    public String faultString="";
    private StringBuilder currentValue = new StringBuilder();
    private boolean insideMember = false;
    private String currentKey = "";
 
    public EricssionBillingSystemMappingDTO getMethodResponse() {
        return methodResponse;
    }
 
	

    @Override
    public void startElement(String uri, String localName, String qName, Attributes attributes) {
        currentElement = qName;
        currentValue.setLength(0); // Reset
        if (qName.equals("member")) {
            insideMember = true;
        }
    }
 
    @Override
    public void characters(char[] ch, int start, int length) {
        currentValue.append(ch, start, length);
    }
 
    @Override
    public void endElement(String uri, String localName, String qName) {
        if (insideMember) {
            if (qName.equals("name")) {
                currentKey = currentValue.toString();
            } else if (qName.equals("string") || qName.equals("value")||qName.equals("i4")) {
                if ("serviceRemovalDate".equals(currentKey)) {
                	serviceRemovalDate = currentValue.toString();
                } else if ("activationDate".equals(currentKey)) {
                	activationDate = currentValue.toString();
                }
                else if ("activationStatusFlag".equals(currentKey)) {
                	activationDate = currentValue.toString();
                }
                else if ("temporaryBlockedFlag".equals(currentKey)) {
                	temporaryBlockedFlag = currentValue.toString();
                }
                else if ("responseCode".equals(currentKey)) {
                	responseCode = currentValue.toString();
                }
                else if ("faultCode".equals(currentKey)) {
                	faultCode = currentValue.toString();
                }
                else if ("faultString".equals(currentKey)) {
                	faultString = currentValue.toString();
                }  
                
            } else if (qName.equals("member")) {
                currentKey = "";
                insideMember = false;
            }
        }

}

}
