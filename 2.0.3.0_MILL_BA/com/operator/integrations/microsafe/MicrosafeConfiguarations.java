package com.operator.integrations.microsafe;

import java.util.HashMap;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;
import com.operator.integrations.ResponseMapping;

@XmlRootElement
public class MicrosafeConfiguarations {

	private String timeOut;
	private String restServiceUrl;
	private String idTerminalId;
	private String host;
	private String version;
	private HashMap<String, ServiceData> transactionTypeServiceMapping;
	private HashMap<String,ResponseMapping>  responsecodesMapping;
	
	@XmlElement
	public String getRestServiceUrl() {
		return restServiceUrl;
	}
	public void setRestServiceUrl(String restServiceUrl) {
		this.restServiceUrl = restServiceUrl;
	}
	@XmlElement
	public String getIdTerminalId() {
		return idTerminalId;
	}
	public void setIdTerminalId(String idTerminalId) {
		this.idTerminalId = idTerminalId;
	}
	@XmlElement
	public String getHost() {
		return host;
	}
	public void setHost(String host) {
		this.host = host;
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
	
	public HashMap<String, ResponseMapping> getResponsecodesMapping() {
		return responsecodesMapping;
	}
	public void setResponsecodesMapping(
			HashMap<String, ResponseMapping> responsecodesMapping) {
		this.responsecodesMapping = responsecodesMapping;
	}
	public HashMap<String, ServiceData> getTransactionTypeServiceMapping() {
		return transactionTypeServiceMapping;
	}
	public void setTransactionTypeServiceMapping(
			HashMap<String, ServiceData> transactionTypeServiceMapping) {
		this.transactionTypeServiceMapping = transactionTypeServiceMapping;
	}
	@Override
	public String toString() {
		return "MicrosafeConfiguarations [host=" + host + ", idTerminalId="
				+ idTerminalId  + ", restServiceUrl=" + restServiceUrl
				+ ", timeOut=" + timeOut + ", transactionTypeServiceMapping="
				+ transactionTypeServiceMapping + ", version=" + version + "]";
	}
	
	
	
}
