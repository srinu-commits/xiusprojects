package com.operator.integrations.att;

import java.util.HashMap;
import java.util.List;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;
import com.operator.integrations.ResponseMapping;

@XmlRootElement
public class ATTConfigurations {

	private String wsdlUrl;
	private String timeOut;
	private String userKey;
	private String passWord;
	private HashMap<String,ResponseMapping>  responsecodesMapping;

	private boolean autoReversalEnable;
	private String autoReversalTimerDuration;
	private String autoReversalRetryMaxCount;
	private List<String> autoReversalRetryStopErrorCodes;
	
	@XmlElement
	public boolean isAutoReversalEnable() {
		return autoReversalEnable;
	}

	public void setAutoReversalEnable(boolean autoReversalEnable) {
		this.autoReversalEnable = autoReversalEnable;
	}
	@XmlElement
	public String getAutoReversalTimerDuration() {
		return autoReversalTimerDuration;
	}

	public void setAutoReversalTimerDuration(String autoReversalTimerDuration) {
		this.autoReversalTimerDuration = autoReversalTimerDuration;
	}
	@XmlElement
	public String getAutoReversalRetryMaxCount() {
		return autoReversalRetryMaxCount;
	}

	public void setAutoReversalRetryMaxCount(String autoReversalRetryMaxCount) {
		this.autoReversalRetryMaxCount = autoReversalRetryMaxCount;
	}
	@XmlElement
	public List<String> getAutoReversalRetryStopErrorCodes() {
		return autoReversalRetryStopErrorCodes;
	}

	public void setAutoReversalRetryStopErrorCodes(
			List<String> autoReversalRetryStopErrorCodes) {
		this.autoReversalRetryStopErrorCodes = autoReversalRetryStopErrorCodes;
	}

	@XmlElement
	public String getWsdlUrl() {
		return wsdlUrl;
	}

	public void setWsdlUrl(String wsdlUrl) {
		this.wsdlUrl = wsdlUrl;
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

	@Override
	public String toString() {
		return "ATTConfigurations [autoReversalRetryMaxCount="
				+ autoReversalRetryMaxCount
				+ ", autoReversalRetryStopErrorCodes="
				+ autoReversalRetryStopErrorCodes
				+ ", autoReversalTimerDuration=" + autoReversalTimerDuration
				+ ", autoReversalTimerEnable=" + autoReversalEnable
				+ ", passWord=" + passWord + ", responsecodesMapping="
				+ responsecodesMapping + ", timeOut=" + timeOut + ", userKey="
				+ userKey + ", wsdlUrl=" + wsdlUrl + "]";
	}

	
}
