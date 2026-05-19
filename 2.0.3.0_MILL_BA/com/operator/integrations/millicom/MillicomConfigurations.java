package com.operator.integrations.millicom;

import java.util.HashMap;

import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;

import com.operator.integrations.ResponseMapping;

@XmlRootElement
public class MillicomConfigurations {

	private String timeOut;
	private String restServiceUrl;
	private String version;
	private String apiKey;
	private HashMap<String,ResponseMapping>  responsecodesMapping;
	
	@XmlElement
	public String getRestServiceUrl() {
		return restServiceUrl;
	}
	public void setRestServiceUrl(String restServiceUrl) {
		this.restServiceUrl = restServiceUrl;
	}
	
	@XmlElement
	public String getVersion() {
		return version;
	}
	public void setVersion(String version) {
		this.version = version;
	}
	@XmlElement
	public String getTimeOut() {
		return timeOut;
	}
	public void setTimeOut(String timeOut) {
		this.timeOut = timeOut;
	}
	@XmlElement
	public String getApiKey() {
		return apiKey;
	}
	public void setApiKey(String apiKey) {
		this.apiKey = apiKey;
	}
	public HashMap<String, ResponseMapping> getResponsecodesMapping() {
		return responsecodesMapping;
	}
	public void setResponsecodesMapping(
			HashMap<String, ResponseMapping> responsecodesMapping) {
		this.responsecodesMapping = responsecodesMapping;
	}
	
	@Override
	public String toString() {
		return "MillicomConfigurations [timeOut=" + timeOut
				+ ", restServiceUrl=" + restServiceUrl + ", version=" + version
				+ ", transactionTypeServiceMapping="
				+  ", responsecodesMapping="
				+ responsecodesMapping + "]";
	}
	
}