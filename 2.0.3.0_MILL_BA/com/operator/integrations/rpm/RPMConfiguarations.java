package com.operator.integrations.rpm;

import java.util.HashMap;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;
import com.operator.integrations.ResponseMapping;

@XmlRootElement
public class RPMConfiguarations {

	private String wsdlUrl;
	private String customerIdentifier;
	private String branchIdentifier;
	private String boxIdentifier;
	private String cashierPassword;
	private String doTransactionTimeout;
	private String checkTransactionTimeout;
	private String retryCheckTransactionWiatingTime;
	private String retryCheckTransactionTimeout;
	private String validateCrendentialsTimerPeriod;
	public static boolean isAuthenticated;
	private String checkTransactionRetries;
	
	private HashMap<String,ResponseMapping>  responsecodesMapping;

	@XmlElement
	public String getWsdlUrl() {
		return wsdlUrl;
	}

	public void setWsdlUrl(String wsdlUrl) {
		this.wsdlUrl = wsdlUrl;
	}

	@XmlElement
	public String getCustomerIdentifier() {
		return customerIdentifier;
	}

	public void setCustomerIdentifier(String customerIdentifier) {
		this.customerIdentifier = customerIdentifier;
	}

	@XmlElement
	public String getBranchIdentifier() {
		return branchIdentifier;
	}

	public void setBranchIdentifier(String branchIdentifier) {
		this.branchIdentifier = branchIdentifier;
	}

	@XmlElement
	public String getBoxIdentifier() {
		return boxIdentifier;
	}

	public void setBoxIdentifier(String boxIdentifier) {
		this.boxIdentifier = boxIdentifier;
	}
	@XmlElement
	public String getCashierPassword() {
		return cashierPassword;
	}

	public void setCashierPassword(String cashierPassword) {
		this.cashierPassword = cashierPassword;
	}
	@XmlElement
	public String getDoTransactionTimeout() {
		return doTransactionTimeout;
	}

	public void setDoTransactionTimeout(String doTransactionTimeout) {
		this.doTransactionTimeout = doTransactionTimeout;
	}
	@XmlElement
	public String getCheckTransactionTimeout() {
		return checkTransactionTimeout;
	}

	public void setCheckTransactionTimeout(String checkTransactionTimeout) {
		this.checkTransactionTimeout = checkTransactionTimeout;
	}
	@XmlElement
	public String getRetryCheckTransactionWiatingTime() {
		return retryCheckTransactionWiatingTime;
	}

	public void setRetryCheckTransactionWiatingTime(
			String retryCheckTransactionWiatingTime) {
		this.retryCheckTransactionWiatingTime = retryCheckTransactionWiatingTime;
	}
	@XmlElement
	public String getRetryCheckTransactionTimeout() {
		return retryCheckTransactionTimeout;
	}

	public void setRetryCheckTransactionTimeout(String retryCheckTransactionTimeout) {
		this.retryCheckTransactionTimeout = retryCheckTransactionTimeout;
	}

	@XmlElement
	public String getValidateCrendentialsTimerPeriod() {
		return validateCrendentialsTimerPeriod;
	}

	public void setValidateCrendentialsTimerPeriod(
			String validateCrendentialsTimerPeriod) {
		this.validateCrendentialsTimerPeriod = validateCrendentialsTimerPeriod;
	}

	public HashMap<String, ResponseMapping> getResponsecodesMapping() {
		return responsecodesMapping;
	}

	public void setResponsecodesMapping(
			HashMap<String, ResponseMapping> responsecodesMapping) {
		this.responsecodesMapping = responsecodesMapping;
	}

	
	
	public String getCheckTransactionRetries() {
		return checkTransactionRetries;
	}

	public void setCheckTransactionRetries(String checkTransactionRetries) {
		this.checkTransactionRetries = checkTransactionRetries;
	}

	@Override
	public String toString() {
		return "RPMConfiguarations [boxIdentifier=" + boxIdentifier
				+ ", branchIdentifier=" + branchIdentifier
				+ ", cashierPassword=XXXXXXXX"  
				+ ", checkTransactionTimeout=" + checkTransactionTimeout
				+ ", customerIdentifier=" + customerIdentifier
				+ ", doTransactionTimeout=" + doTransactionTimeout
				+ ", retryCheckTransactionTimeout="
				+ retryCheckTransactionTimeout
				+ ", retryCheckTransactionWiatingTime="
				+ retryCheckTransactionWiatingTime 
				+ ", wsdlUrl=" + wsdlUrl
				+ ", validateCrendentialsTimerPeriod=" + validateCrendentialsTimerPeriod
				+",checkTransactionRetries="+checkTransactionRetries
				+ "]";
	}
	

	
	
}
