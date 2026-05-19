package com.xius.ericsson.bs.dto;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class GeneralGetDedicatedAccountInformationResponseDTO implements Serializable,Cloneable{
	
	/**
	 * 
	 */
	private static final long serialVersionUID = -2071608091500569231L;
	
    private List<GeneralGetDedicatedAccountInformationDTO> dedicatedAccountInformation = new ArrayList<>();
    private String responseCode="";
    private String faultCode = "";
    private String faultString="";
	
    public String getResponseCode() {
		return responseCode;
	}

	public void setResponseCode(String responseCode) {
		this.responseCode = responseCode;
	}

	public String getFaultCode() {
		return faultCode;
	}

	public void setFaultCode(String faultCode) {
		this.faultCode = faultCode;
	}

	public String getFaultString() {
		return faultString;
	}

	public void setFaultString(String faultString) {
		this.faultString = faultString;
	}

	public List<GeneralGetDedicatedAccountInformationDTO> getDedicatedAccountInformation() {
        return dedicatedAccountInformation;
    }

    public void setDedicatedAccountInformation(List<GeneralGetDedicatedAccountInformationDTO> dedicatedAccountInformation) {
        this.dedicatedAccountInformation = dedicatedAccountInformation;
    }

	@Override
	public String toString() {
		return "GeneralGetDedicatedAccountInformationResponseDTO [dedicatedAccountInformation="
				+ dedicatedAccountInformation + ", responseCode=" + responseCode + ", faultCode=" + faultCode
				+ ", faultString=" + faultString + "]";
	}
    
    
}

