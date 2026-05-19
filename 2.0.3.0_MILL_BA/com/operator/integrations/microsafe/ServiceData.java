package com.operator.integrations.microsafe;

import javax.xml.bind.annotation.XmlElement;



public class ServiceData {

	private String serviceId;
	private String format;
	private String serviceName;
	
	@XmlElement
	public String getServiceId() {
		return serviceId;
	}
	public void setServiceId(String serviceId) {
		this.serviceId = serviceId;
	}
	@XmlElement
	public String getFormat() {
		return format;
	}
	public void setFormat(String format) {
		this.format = format;
	}
	@XmlElement
	public String getServiceName() {
		return serviceName;
	}
	public void setServiceName(String serviceName) {
		this.serviceName = serviceName;
	}
	
	
	
}
