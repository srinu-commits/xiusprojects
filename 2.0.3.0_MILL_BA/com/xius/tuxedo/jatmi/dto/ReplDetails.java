/*
 * Created on Mar 6, 2006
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
public class ReplDetails implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private String type;
	private String ccAuthCode;
	private String pmtType;
	private String transTime;
	private String posLocation;
	private String taxAmount;
	private String passCode;
	private String cardID;
	private String amount;

	public ReplDetails() {
		type ="";
		ccAuthCode="";
		pmtType="";
		transTime="";
		posLocation="";
		taxAmount="";
		passCode="";
		cardID="";
		amount="";
		// TODO Auto-generated constructor stub
	}

	/**
	 * @return Returns the amount.
	 */
	public String getAmount() {
		return amount;
	}
	/**
	 * @param amount The amount to set.
	 */
	public void setAmount(String amount) {
		this.amount = amount;
	}
	/**
	 * @return Returns the cardID.
	 */
	public String getCardID() {
		return cardID;
	}
	/**
	 * @param cardID The cardID to set.
	 */
	public void setCardID(String cardID) {
		this.cardID = cardID;
	}
	/**
	 * @return Returns the ccAuthCode.
	 */
	public String getCcAuthCode() {
		return ccAuthCode;
	}
	/**
	 * @param ccAuthCode The ccAuthCode to set.
	 */
	public void setCcAuthCode(String ccAuthCode) {
		this.ccAuthCode = ccAuthCode;
	}
	/**
	 * @return Returns the passCode.
	 */
	public String getPassCode() {
		return passCode;
	}
	/**
	 * @param passCode The passCode to set.
	 */
	public void setPassCode(String passCode) {
		this.passCode = passCode;
	}
	/**
	 * @return Returns the pmtType.
	 */
	public String getPmtType() {
		return pmtType;
	}
	/**
	 * @param pmtType The pmtType to set.
	 */
	public void setPmtType(String pmtType) {
		this.pmtType = pmtType;
	}
	/**
	 * @return Returns the posLocation.
	 */
	public String getPosLocation() {
		return posLocation;
	}
	/**
	 * @param posLocation The posLocation to set.
	 */
	public void setPosLocation(String posLocation) {
		this.posLocation = posLocation;
	}
	/**
	 * @return Returns the taxAmount.
	 */
	public String getTaxAmount() {
		return taxAmount;
	}
	/**
	 * @param taxAmount The taxAmount to set.
	 */
	public void setTaxAmount(String taxAmount) {
		this.taxAmount = taxAmount;
	}
	/**
	 * @return Returns the transTime.
	 */
	public String getTransTime() {
		return transTime;
	}
	/**
	 * @param transTime The transTime to set.
	 */
	public void setTransTime(String transTime) {
		this.transTime = transTime;
	}
	/**
	 * @return Returns the type.
	 */
	public String getType() {
		return type;
	}
	/**
	 * @param type The type to set.
	 */
	public void setType(String type) {
		this.type = type;
	}
	public String toString()
	{
		StringBuffer strBuf = new StringBuffer(256);

		strBuf.append(" INAgent Replenish Details Values = {");
		strBuf.append("		type="          + type);
		strBuf.append(",	ccAuthCode=" 	+ ccAuthCode);
		strBuf.append(",	pmtType="    	+ pmtType);
		strBuf.append(",	transTime="  	+ transTime);
		strBuf.append(",	posLocation="	+ posLocation);
		strBuf.append(",	taxAmount="  	+ taxAmount);
		strBuf.append("		passCode="   	+ passCode);
		strBuf.append(",	cardID="     	+ cardID);
		strBuf.append(",	amount="     	+ amount);
		strBuf.append(" }");

		return strBuf.toString();
	}
}
