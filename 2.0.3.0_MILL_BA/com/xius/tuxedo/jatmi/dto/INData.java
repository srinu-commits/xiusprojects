/*
 * Created on Apr 7, 2006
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
public class INData implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	// For IN Log Transactions
	private String  pmTransId;
	private String  carrierId;
	private String  connectionId;
	private String  channelType;
	private String  channelTransId;
	private String  billingSystemId;
	private String  expDays;
	private String  countryCode;
	private String	transDate;
	private String  referenceNumber;
	private String  distributorId;
		
	public INData() {

		// TODO Auto-generated constructor stub
	}

	/**
	 * @return Returns the carrierId.
	 */
	public String getCarrierId() {
		return carrierId;
	}
	/**
	 * @param carrierId The carrierId to set.
	 */
	public void setCarrierId(String carrierId) {
		this.carrierId = carrierId;
	}
	/**
	 * @return Returns the channelTransId.
	 */
	public String getChannelTransId() {
		return channelTransId;
	}
	/**
	 * @param channelTransId The channelTransId to set.
	 */
	public void setChannelTransId(String channelTransId) {
		this.channelTransId = channelTransId;
	}
	/**
	 * @return Returns the channelType.
	 */
	public String getChannelType() {
		return channelType;
	}
	/**
	 * @param channelType The channelType to set.
	 */
	public void setChannelType(String channelType) {
		this.channelType = channelType;
	}
	/**
	 * @return Returns the connectionId.
	 */
	public String getConnectionId() {
		return connectionId;
	}
	/**
	 * @param connectionId The connectionId to set.
	 */
	public void setConnectionId(String connectionId) {
		this.connectionId = connectionId;
	}
	/**
	 * @return Returns the pmTransId.
	 */
	public String getBillingSystemId() {
		return billingSystemId;
	}
	/**
	 * @param pmTransId The pmTransId to set.
	 */
	public void setBillingSystemId(String billingSystemId) {
		this.billingSystemId = billingSystemId;
	}

	/**
	 * @return Returns the pmTransId.
	 */
	public String getPmTransId() {
		return pmTransId;
	}
	/**
	 * @param pmTransId The pmTransId to set.
	 */
	public void setPmTransId(String pmTransId) {
		this.pmTransId = pmTransId;
	}

	/**
	 * @return Returns the expDays.
	 */
	public String getExpDays() {
		return expDays;
	}

	/**
	 * @param expDays The expDays to set.
	 */
	public void setExpDays(String expDays) {
		this.expDays = expDays;
	}
	
	public String getCountryCode() {
		return countryCode;
	}
	public void setCountryCode(String countryCode) {
		this.countryCode = countryCode;	
	}

	public String getDistributorId() {
		return distributorId;
	}

	public void setDistributorId(String distributorId) {
		this.distributorId = distributorId;
	}

	public String getReferenceNumber() {
		return referenceNumber;
	}

	public void setReferenceNumber(String referenceNumber) {
		this.referenceNumber = referenceNumber;
	}

	public String getTransDate() {
		return transDate;
	}

	public void setTransDate(String transDate) {
		this.transDate = transDate;
	}

	public String toString()
	{
		StringBuffer strBuf = new StringBuffer(256);

		strBuf.append(" INAgent INData Values = {");
		strBuf.append("		pmTransId="          	+ pmTransId);
		strBuf.append(",	carrierId="      	+ carrierId);
		strBuf.append(",	connectionId="   	+ connectionId);
		strBuf.append(",	channelType="    	+ channelType);
		strBuf.append("		channelTransId="    	+ channelTransId);
		strBuf.append(",	billingSystemId=" 	+ billingSystemId);
		strBuf.append(",	expDays="         	+ expDays);
		strBuf.append(",	countryCode="     	+ countryCode);
		strBuf.append("		transDate="       	+ transDate);
		strBuf.append(",	referenceNumber=" 	+ referenceNumber);
		strBuf.append("		distributorId="   	+ distributorId);
		strBuf.append(" }");

		return strBuf.toString();
	}

}
