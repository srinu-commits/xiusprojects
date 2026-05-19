package com.operator.integrations.telefonica;

import javax.xml.bind.annotation.XmlElement;

public class ISORequest {
	
	private String processingCode;
	private String token;
	@XmlElement
	public String getProcessingCode() {
		return processingCode;
	}
	public void setProcessingCode(String processingCode) {
		this.processingCode = processingCode;
	}
	@XmlElement
	public String getToken() {
		return token;
	}
	public void setToken(String token) {
		this.token = token;
	}
	@Override
	public String toString() {
		return "ISORequest [processingCode=" + processingCode + ", token="
				+ token + "]";
	}
	
	

}
