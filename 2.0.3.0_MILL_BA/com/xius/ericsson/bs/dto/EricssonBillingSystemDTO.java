package com.xius.ericsson.bs.dto;

public class EricssonBillingSystemDTO {

	private String originTransactionID;
	private String subscriberNumber;
	private String originOperatorID;
	private String externalData1;
	private String externalData2;
	private String externalData3;
	private String externalData4;
	private String transactionAmount;
	private String refillProfileID;
	private String originTimeStamp;
	private GeneralGetDedicatedAccountInformationResponseDTO generalGetDedicatedAccountInformationResponseDTO;
	

	public String getOriginTransactionID() {
		return originTransactionID;
	}

	public void setOriginTransactionID(String originTransactionID) {
		this.originTransactionID = originTransactionID;
	}

	public String getSubscriberNumber() {
		return subscriberNumber;
	}

	public void setSubscriberNumber(String subscriberNumber) {
		this.subscriberNumber = subscriberNumber;
	}

	public String getOriginOperatorID() {
		return originOperatorID;
	}

	public void setOriginOperatorID(String originOperatorID) {
		this.originOperatorID = originOperatorID;
	}

	public String getExternalData1() {
		return externalData1;
	}

	public void setExternalData1(String externalData1) {
		this.externalData1 = externalData1;
	}

	public String getExternalData2() {
		return externalData2;
	}

	public void setExternalData2(String externalData2) {
		this.externalData2 = externalData2;
	}

	public String getExternalData3() {
		return externalData3;
	}

	public void setExternalData3(String externalData3) {
		this.externalData3 = externalData3;
	}

	public String getExternalData4() {
		return externalData4;
	}

	public void setExternalData4(String externalData4) {
		this.externalData4 = externalData4;
	}

	public String getTransactionAmount() {
		return transactionAmount;
	}

	public void setTransactionAmount(String transactionAmount) {
		this.transactionAmount = transactionAmount;
	}

	public String getRefillProfileID() {
		return refillProfileID;
	}

	public void setRefillProfileID(String refillProfileID) {
		this.refillProfileID = refillProfileID;
	}

	public String getOriginTimeStamp() {
		return originTimeStamp;
	}

	public void setOriginTimeStamp(String originTimeStamp) {
		this.originTimeStamp = originTimeStamp;
	}
	
	public GeneralGetDedicatedAccountInformationResponseDTO getGeneralGetDedicatedAccountInformationResponseDTO() {
		return generalGetDedicatedAccountInformationResponseDTO;
	}

	public void setGeneralGetDedicatedAccountInformationResponseDTO(
			GeneralGetDedicatedAccountInformationResponseDTO generalGetDedicatedAccountInformationResponseDTO) {
		this.generalGetDedicatedAccountInformationResponseDTO = generalGetDedicatedAccountInformationResponseDTO;
	}

	@Override
	public String toString() {
		return "EricssonBillingSystemDTO [originTransactionID=" + originTransactionID + ", subscriberNumber="
				+ subscriberNumber + ", originOperatorID=" + originOperatorID + ", externalData1=" + externalData1
				+ ", externalData2=" + externalData2 + ", externalData3=" + externalData3 + ", externalData4="
				+ externalData4 + ", transactionAmount=" + transactionAmount + ", refillProfileID=" + refillProfileID
				+ ", originTimeStamp=" + originTimeStamp + ", generalGetDedicatedAccountInformationResponseDTO="
				+ generalGetDedicatedAccountInformationResponseDTO + "]";
	}
	
	

}
