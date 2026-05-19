package com.operator.integrations;

import javax.xml.bind.annotation.XmlElement;

public class ResponseMapping {
	
	private String  mappedResponseCode;
	private String  mappedResponseDescription;
	
	@XmlElement
	public String getMappedResponseCode() {
		return mappedResponseCode;
	}
	public void setMappedResponseCode(String mappedResponseCode) {
		this.mappedResponseCode = mappedResponseCode;
	}
	@XmlElement
	public String getMappedResponseDescription() {
		return mappedResponseDescription;
	}
	public void setMappedResponseDescription(String mappedResponseDescription) {
		this.mappedResponseDescription = mappedResponseDescription;
	}
	
	

}
