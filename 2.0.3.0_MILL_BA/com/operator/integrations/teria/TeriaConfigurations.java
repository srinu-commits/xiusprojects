package com.operator.integrations.teria;

import java.util.HashMap;

import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;

import com.operator.integrations.ResponseMapping;

@XmlRootElement
public class TeriaConfigurations {

	private String wsdlUrl;
	private String company;
	private String timeOut;
	private String userKey;
	private String passWord;
	public static String sessionId;
	private String validateTicketTimerPeriod;
	public static String storeId;
	public static String accountNo;
	private String externalPrefix;
	private String currencyId;
	private String saleCheckTimeout;
	
	@XmlElement
	public String getSaleCheckTimeout() {
		return saleCheckTimeout;
	}

	public void setSaleCheckTimeout(String saleCheckTimeout) {
		this.saleCheckTimeout = saleCheckTimeout;
	}
	
	@XmlElement
	public String getCurrencyId() {
		return currencyId;
	}

	public void setCurrencyId(String currencyId) {
		this.currencyId = currencyId;
	}

	@XmlElement
	public String getExternalPrefix() {
		return externalPrefix;
	}

	public void setExternalPrefix(String externalPrefix) {
		this.externalPrefix = externalPrefix;
	}

	private HashMap<String,ResponseMapping>  responsecodesMapping;

	@XmlElement
	public String getWsdlUrl() {
		return wsdlUrl;
	}

	public void setWsdlUrl(String wsdlUrl) {
		this.wsdlUrl = wsdlUrl;
	}	
	@XmlElement
	public String getCompany() {
		return company;
	}

	public void setCompany(String company) {
		this.company = company;
	}

	@XmlElement
	public String getTimeOut() {
		return timeOut;
	}

	public void setTimeOut(String timeOut) {
		this.timeOut = timeOut;
	}
	@XmlElement
	public String getUserKey() {
		return userKey;
	}

	public void setUserKey(String userKey) {
		this.userKey = userKey;
	}
	@XmlElement
	public String getPassWord() {
		return passWord;
	}

	public void setPassWord(String passWord) {
		this.passWord = passWord;
	}
	public HashMap<String, ResponseMapping> getResponsecodesMapping() {
		return responsecodesMapping;
	}

	public void setResponsecodesMapping(
			HashMap<String, ResponseMapping> responsecodesMapping) {
		this.responsecodesMapping = responsecodesMapping;
	}

	@XmlElement
	public String getValidateTicketTimerPeriod() {
		return validateTicketTimerPeriod;
	}

	public void setValidateTicketTimerPeriod(String validateTicketTimerPeriod) {
		this.validateTicketTimerPeriod = validateTicketTimerPeriod;
	}

	@Override
	public String toString() {
		return "TeriaConfigurations [company=" + company + ", externalPrefix="
				+ externalPrefix + ", passWord=" + passWord
				+ ", timeOut=" + timeOut + ", userKey=" + userKey
				+ ", validateTicketTimerPeriod=" + validateTicketTimerPeriod
				+ ", wsdlUrl=" + wsdlUrl
				+ ",saleCheckTimeout"+saleCheckTimeout+"]";
	}

	

	
	
	
}
