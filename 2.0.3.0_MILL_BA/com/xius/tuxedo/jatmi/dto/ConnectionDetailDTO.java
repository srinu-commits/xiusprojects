/*
 * Created on Apr 10, 2006
 *
 * TODO To change the template for this generated file go to
 * Window - Preferences - Java - Code Style - Code Templates
 */
package com.xius.tuxedo.jatmi.dto;

import java.io.Serializable;

/**
 * @author phanianumolu
 *
 * TODO To change the template for this generated type comment go to
 * Window - Preferences - Java - Code Style - Code Templates
 */
public class ConnectionDetailDTO implements Serializable{


	 /**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	 private int connectionID;
	 private String companyDesc;
	 private int protocolID;
	 private String ipAddress;
	 private String userName;
	 private String passwd;
	 private String connectionAddress;
	 private String misc;
	 private int interfaceTypeID;
	 private String applicationType;
	 private int fileFormatID;
	 private int carrierID;
	 private int portNbr;
	 private String  distributorID;
	 private String encFlag;
	 private String encType;
	 private String encFormat;
	 private String encKey;
	 private String connectionType;
	 private int messageFormatID;
	 private String responseFormat;
	 private String level;
	 private String fileFormatDesc;
	 private String billingSystemId;
	 private String currencyPrecision;
	 

	 public ConnectionDetailDTO() {
		super();
		// TODO Auto-generated constructor stub
	}

	/**
	 * @return Returns the applicationType.
	 */
	public String getApplicationType() {
		return applicationType;
	}
	/**
	 * @param applicationType The applicationType to set.
	 */
	public void setApplicationType(String applicationType) {
		this.applicationType = applicationType;
	}
	/**
	 * @return Returns the carrierID.
	 */
	public int getCarrierID() {
		return carrierID;
	}
	/**
	 * @return Returns the fileFormatDesc.
	 */
	public String getFileFormatDesc() {
		return fileFormatDesc;
	}
	/**
	 * @param fileFormatDesc The fileFormatDesc to set.
	 */
	public void setFileFormatDesc(String fileFormatDesc) {
		this.fileFormatDesc = fileFormatDesc;
	}
	/**
	 * @param carrierID The carrierID to set.
	 */
	public void setCarrierID(int carrierID) {
		this.carrierID = carrierID;
	}
	/**
	 * @return Returns the companyDesc.
	 */
	public String getCompanyDesc() {
		return companyDesc;
	}
	/**
	 * @param companyDesc The companyDesc to set.
	 */
	public void setCompanyDesc(String companyDesc) {
		this.companyDesc = companyDesc;
	}
	/**
	 * @return Returns the connectionAddress.
	 */
	public String getConnectionAddress() {
		return connectionAddress;
	}
	/**
	 * @param connectionAddress The connectionAddress to set.
	 */
	public void setConnectionAddress(String connectionAddress) {
		this.connectionAddress = connectionAddress;
	}
	/**
	 * @return Returns the connectionID.
	 */
	public int getConnectionID() {
		return connectionID;
	}
	/**
	 * @param connectionID The connectionID to set.
	 */
	public void setConnectionID(int connectionID) {
		this.connectionID = connectionID;
	}
	/**
	 * @return Returns the connectionType.
	 */
	public String getConnectionType() {
		return connectionType;
	}
	/**
	 * @param connectionType The connectionType to set.
	 */
	public void setConnectionType(String connectionType) {
		this.connectionType = connectionType;
	}
	/**
	 * @return Returns the distributorID.
	 */
	public String getDistributorID() {
		return distributorID;
	}
	/**
	 * @param distributorID The distributorID to set.
	 */
	public void setDistributorID(String distributorID) {
		this.distributorID = distributorID;
	}
	/**
	 * @return Returns the encFlag.
	 */
	public String getEncFlag() {
		return encFlag;
	}
	/**
	 * @param encFlag The encFlag to set.
	 */
	public void setEncFlag(String encFlag) {
		this.encFlag = encFlag;
	}
	/**
	 * @return Returns the encFormat.
	 */
	public String getEncFormat() {
		return encFormat;
	}
	/**
	 * @param encFormat The encFormat to set.
	 */
	public void setEncFormat(String encFormat) {
		this.encFormat = encFormat;
	}
	/**
	 * @return Returns the encKey.
	 */
	public String getEncKey() {
		return encKey;
	}
	/**
	 * @param encKey The encKey to set.
	 */
	public void setEncKey(String encKey) {
		this.encKey = encKey;
	}
	/**
	 * @return Returns the encType.
	 */
	public String getEncType() {
		return encType;
	}
	/**
	 * @param encType The encType to set.
	 */
	public void setEncType(String encType) {
		this.encType = encType;
	}
	/**
	 * @return Returns the fileFormatID.
	 */
	public int getFileFormatID() {
		return fileFormatID;
	}
	/**
	 * @param fileFormatID The fileFormatID to set.
	 */
	public void setFileFormatID(int fileFormatID) {
		this.fileFormatID = fileFormatID;
	}
	/**
	 * @return Returns the interfaceTypeID.
	 */
	public int getInterfaceTypeID() {
		return interfaceTypeID;
	}
	/**
	 * @param interfaceTypeID The interfaceTypeID to set.
	 */
	public void setInterfaceTypeID(int interfaceTypeID) {
		this.interfaceTypeID = interfaceTypeID;
	}
	/**
	 * @return Returns the ipAddress.
	 */
	public String getIpAddress() {
		return ipAddress;
	}
	/**
	 * @param ipAddress The ipAddress to set.
	 */
	public void setIpAddress(String ipAddress) {
		this.ipAddress = ipAddress;
	}
	/**
	 * @return Returns the level.
	 */
	public String getLevel() {
		return level;
	}
	/**
	 * @param level The level to set.
	 */
	public void setLevel(String level) {
		this.level = level;
	}
	/**
	 * @return Returns the messageFormatID.
	 */
	public int getMessageFormatID() {
		return messageFormatID;
	}
	/**
	 * @param messageFormatID The messageFormatID to set.
	 */
	public void setMessageFormatID(int messageFormatID) {
		this.messageFormatID = messageFormatID;
	}
	/**
	 * @return Returns the misc.
	 */
	public String getMisc() {
		return misc;
	}
	/**
	 * @param misc The misc to set.
	 */
	public void setMisc(String misc) {
		this.misc = misc;
	}
	/**
	 * @return Returns the passwd.
	 */
	public String getPasswd() {
		return passwd;
	}
	/**
	 * @param passwd The passwd to set.
	 */
	public void setPasswd(String passwd) {
		this.passwd = passwd;
	}
	/**
	 * @return Returns the portNbr.
	 */
	public int getPortNbr() {
		return portNbr;
	}
	/**
	 * @param portNbr The portNbr to set.
	 */
	public void setPortNbr(int portNbr) {
		this.portNbr = portNbr;
	}
	/**
	 * @return Returns the protocolID.
	 */
	public int getProtocolID() {
		return protocolID;
	}
	/**
	 * @param protocolID The protocolID to set.
	 */
	public void setProtocolID(int protocolID) {
		this.protocolID = protocolID;
	}
	/**
	 * @return Returns the responseFormat.
	 */
	public String getResponseFormat() {
		return responseFormat;
	}
	/**
	 * @param responseFormat The responseFormat to set.
	 */
	public void setResponseFormat(String responseFormat) {
		this.responseFormat = responseFormat;
	}
	/**
	 * @return Returns the userName.
	 */
	public String getUserName() {
		return userName;
	}
	/**
	 * @param userName The userName to set.
	 */
	public void setUserName(String userName) {
		this.userName = userName;
	}

	/**
	 * @return Returns the billingSystemId.
	 */
	public String getBillingSystemId() {
		return billingSystemId;
	}
	/**
	 * @param billingSystemId The billingSystemId to set.
	 */
	public void setBillingSystemId(String billingSystemId) {
		this.billingSystemId = billingSystemId;
	}
	public String getCurrencyPrecision() {
		return currencyPrecision;
	}
	/**
	 * @param billingSystemId The billingSystemId to set.
	 */
	public void setCurrencyPrecision(String currencyPrecision) {
		this.currencyPrecision = currencyPrecision;
	}

	public String toString()
	{
		StringBuffer strBuf = new StringBuffer(256);

		strBuf.append(" INAgent Connection Details Values = {");
		strBuf.append("		connectionID="		    	+ connectionID);
		strBuf.append(",	companyDesc="			+ companyDesc);
		strBuf.append(",	protocolID="			+ protocolID);
		strBuf.append(",	ipAddress="			+ ipAddress);
		strBuf.append("		userName="		   	+ userName);
		strBuf.append(",	passwd="            		+ passwd);
		strBuf.append(",	connectionAddress=" 		+ connectionAddress);
		strBuf.append(",	misc="              		+ misc);
		strBuf.append("		interfaceTypeID="   		+ interfaceTypeID);
		strBuf.append(",	applicationType="   		+ applicationType);
		strBuf.append("		fileFormatID="      		+ fileFormatID);
		strBuf.append(",	carrierID="         		+ carrierID);
		strBuf.append(",	portNbr="           		+ portNbr);
		strBuf.append(",	 distributorID="    		+ distributorID);
		strBuf.append("		encFlag="           		+ encFlag);
		strBuf.append(",	encType="           		+ encType);
		strBuf.append(",	encFormat="         		+ encFormat);
		strBuf.append(",	encKey="            		+ encKey);
		strBuf.append("		connectionType="    		+ connectionType);
		strBuf.append(",	messageFormatID="   		+ messageFormatID);
		strBuf.append("		responseFormat="    		+ responseFormat);
		strBuf.append(",	level="             		+ level);
		strBuf.append(",	fileFormatDesc="    		+ fileFormatDesc);
		strBuf.append(",	billingSystemId="   		+ billingSystemId);
		strBuf.append("		currencyPrecision=" 		+ currencyPrecision);
		strBuf.append(" }");

		return strBuf.toString();
	}

}
