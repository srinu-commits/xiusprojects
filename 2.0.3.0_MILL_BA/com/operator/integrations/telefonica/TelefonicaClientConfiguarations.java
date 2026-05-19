package com.operator.integrations.telefonica;

import java.util.HashMap;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;
import com.operator.integrations.ResponseMapping;


@XmlRootElement
public class TelefonicaClientConfiguarations {

	
	private String ipAddress;
	private String port;
	private String messageHeader;
	private String packagerPath;
	private String isoLogConfiguaration;
	private String isoLogTimerEnabled;
	private String isoLogTimerValue;
	private String isoLogFileSize;
	private String responseTimeout;
	private boolean enableLogonEcho;
	private String echoTimeInterval;
	private boolean autoReversalEnable;
	private HashMap<String,ResponseMapping>  responsecodesMapping;
	private HashMap<String,ISORequest>  transactionTypeRequestMappings;

	//constants data
	private String acquiringInstitutionId;
	private String track2data;
	private String terminalId;
	private String cardAcceptorLocationName;
	private String atmTerminalData;
	private String additionalData;
	private String cardIssuerAndAuthorizer;
	private String receivingInstitutionId;
	private String accountIdentification;
	private String packetCodeStartingPosition;
	

	@XmlElement
	public String getPacketCodeStartingPosition() {
		return packetCodeStartingPosition;
	}

	public void setPacketCodeStartingPosition(String packetCodeStartingPosition) {
		this.packetCodeStartingPosition = packetCodeStartingPosition;
	}

	@XmlElement
	public String getTerminalId() {
		return terminalId;
	}

	public void setTerminalId(String terminalId) {
		this.terminalId = terminalId;
	}
	@XmlElement
	public String getCardAcceptorLocationName() {
		return cardAcceptorLocationName;
	}

	public void setCardAcceptorLocationName(String cardAcceptorLocationName) {
		this.cardAcceptorLocationName = cardAcceptorLocationName;
	}
	@XmlElement
	public String getAtmTerminalData() {
		return atmTerminalData;
	}

	public void setAtmTerminalData(String atmTerminalData) {
		this.atmTerminalData = atmTerminalData;
	}
	@XmlElement
	public String getAdditionalData() {
		return additionalData;
	}

	public void setAdditionalData(String additionalData) {
		this.additionalData = additionalData;
	}
	@XmlElement
	public String getCardIssuerAndAuthorizer() {
		return cardIssuerAndAuthorizer;
	}

	public void setCardIssuerAndAuthorizer(String cardIssuerAndAuthorizer) {
		this.cardIssuerAndAuthorizer = cardIssuerAndAuthorizer;
	}
	@XmlElement
	public String getReceivingInstitutionId() {
		return receivingInstitutionId;
	}

	public void setReceivingInstitutionId(String receivingInstitutionId) {
		this.receivingInstitutionId = receivingInstitutionId;
	}
	@XmlElement
	public String getAccountIdentification() {
		return accountIdentification;
	}

	public void setAccountIdentification(String accountIdentification) {
		this.accountIdentification = accountIdentification;
	}
	
	@XmlElement
	public String getTrack2data() {
		return track2data;
	}

	public void setTrack2data(String track2data) {
		this.track2data = track2data;
	}
	@XmlElement
	public String getAcquiringInstitutionId() {
		return acquiringInstitutionId;
	}

	public void setAcquiringInstitutionId(String acquiringInstitutionId) {
		this.acquiringInstitutionId = acquiringInstitutionId;
	}

	@XmlElement
	public String getIpAddress() {
		return ipAddress;
	}

	public void setIpAddress(String ipAddress) {
		this.ipAddress = ipAddress;
	}

	@XmlElement
	public String getPort() {
		return port;
	}

	public void setPort(String port) {
		this.port = port;
	}
	@XmlElement
	public String getMessageHeader() {
		return messageHeader;
	}

	public void setMessageHeader(String messageHeader) {
		this.messageHeader = messageHeader;
	}
	@XmlElement
	public String getPackagerPath() {
		return packagerPath;
	}

	public void setPackagerPath(String packagerPath) {
		this.packagerPath = packagerPath;
	}
	@XmlElement
	public String getIsoLogConfiguaration() {
		return isoLogConfiguaration;
	}

	public void setIsoLogConfiguaration(String isoLogConfiguaration) {
		this.isoLogConfiguaration = isoLogConfiguaration;
	}
	@XmlElement
	public String getResponseTimeout() {
		return responseTimeout;
	}

	public void setResponseTimeout(String responseTimeout) {
		this.responseTimeout = responseTimeout;
	}
	@XmlElement
	public boolean isEnableLogonEcho() {
		return enableLogonEcho;
	}

	public void setEnableLogonEcho(boolean enableLogonEcho) {
		this.enableLogonEcho = enableLogonEcho;
	}
	@XmlElement
	public String getEchoTimeInterval() {
		return echoTimeInterval;
	}

	public void setEchoTimeInterval(String echoTimeInterval) {
		this.echoTimeInterval = echoTimeInterval;
	}
	@XmlElement
	public boolean isAutoReversalEnable() {
		return autoReversalEnable;
	}

	public void setAutoReversalEnable(boolean autoReversalEnable) {
		this.autoReversalEnable = autoReversalEnable;
	}

	public HashMap<String, ResponseMapping> getResponsecodesMapping() {
		return responsecodesMapping;
	}

	public void setResponsecodesMapping(
			HashMap<String, ResponseMapping> responsecodesMapping) {
		this.responsecodesMapping = responsecodesMapping;
	}

	public String getIsoLogTimerEnabled() {
		return isoLogTimerEnabled;
	}

	public void setIsoLogTimerEnabled(String isoLogTimerEnabled) {
		this.isoLogTimerEnabled = isoLogTimerEnabled;
	}

	public String getIsoLogTimerValue() {
		return isoLogTimerValue;
	}

	public void setIsoLogTimerValue(String isoLogTimerValue) {
		this.isoLogTimerValue = isoLogTimerValue;
	}

	public String getIsoLogFileSize() {
		return isoLogFileSize;
	}

	public void setIsoLogFileSize(String isoLogFileSize) {
		this.isoLogFileSize = isoLogFileSize;
	}
	


	public HashMap<String, ISORequest> getTransactionTypeRequestMappings() {
		return transactionTypeRequestMappings;
	}

	public void setTransactionTypeRequestMappings(
			HashMap<String, ISORequest> transactionTypeRequestMappings) {
		this.transactionTypeRequestMappings = transactionTypeRequestMappings;
	}

	@Override
	public String toString() {
		return "TelefonicaClientConfiguarations [accountIdentification="
				+ accountIdentification + ", acquiringInstitutionId="
				+ acquiringInstitutionId + ", additionalData=" + additionalData
				+ ", atmTerminalData=" + atmTerminalData
				+ ", autoReversalEnable=" + autoReversalEnable
				+ ", cardAcceptorLocationName=" + cardAcceptorLocationName
				+ ", cardIssuerAndAuthorizer=" + cardIssuerAndAuthorizer
				+ ", echoTimeInterval=" + echoTimeInterval
				+ ", enableLogonEcho=" + enableLogonEcho + ", ipAddress="
				+ ipAddress + ", isoLogConfiguaration=" + isoLogConfiguaration
				+ ", isoLogFileSize=" + isoLogFileSize
				+ ", isoLogTimerEnabled=" + isoLogTimerEnabled
				+ ", isoLogTimerValue=" + isoLogTimerValue + ", messageHeader="
				+ messageHeader + ", packagerPath=" + packagerPath + ", port="
				+ port + ", receivingInstitutionId=" + receivingInstitutionId
				+ ", responseTimeout=" + responseTimeout
				+ ", terminalId=" + terminalId 
				+ ", track2data=" + track2data
				+ ", transactionTypeProcessingCodeMappings="
				+ transactionTypeRequestMappings + "]";
	}

	

	
	
}
