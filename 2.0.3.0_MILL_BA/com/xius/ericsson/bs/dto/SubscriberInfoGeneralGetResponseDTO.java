package com.xius.ericsson.bs.dto;

public class SubscriberInfoGeneralGetResponseDTO {

	public String serviceRemovalDate;
	public String activationDate;
	public String activationStatusFlag;// ADDED ON 18072025BY 2475
	public String temporaryBlockedFlag;// ADDED ON 18072025BY 2475
	public String responseCode;
	public String faultCode = "";
	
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


	public String faultString="";
	 
	public String getResponseCode() {
		return responseCode;
	}

	public void setResponseCode(String responseCode) {
		this.responseCode = responseCode;
	}

	public String getServiceRemovalDate() {
		return serviceRemovalDate;
	}

	public void setServiceRemovalDate(String serviceRemovalDate) {
		this.serviceRemovalDate = serviceRemovalDate;
	}

	public String getActivationDate() {
		return activationDate;
	}

	public void setActivationDate(String activationDate) {
		this.activationDate = activationDate;
	}
	public String getActivationStatusFlag() {
		return activationStatusFlag;
	}

	public void setActivationStatusFlag(String activationStatusFlag) {
		this.activationStatusFlag = activationStatusFlag;
	}

	public String getTemporaryBlockedFlag() {
		return temporaryBlockedFlag;
	}

	public void setTemporaryBlockedFlag(String temporaryBlockedFlag) {
		this.temporaryBlockedFlag = temporaryBlockedFlag;
	}

	@Override
	public String toString() {
		return "SubscriberInfoGeneralGetResponseDTO [serviceRemovalDate=" + serviceRemovalDate + ", activationDate="
				+ activationDate + ", activationStatusFlag=" + activationStatusFlag + ", temporaryBlockedFlag="
				+ temporaryBlockedFlag + ", responseCode=" + responseCode + ", faultCode=" + faultCode
				+ ", faultString=" + faultString + "]";
	}

	

}
