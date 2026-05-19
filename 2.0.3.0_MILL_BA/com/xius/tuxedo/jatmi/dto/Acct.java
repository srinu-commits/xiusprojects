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
public class Acct implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;


	public Acct() {
		super();
		// TODO Auto-generated constructor stub
	}

	private String min;
	private String cardID;
	private String expDate;
	private String cancelDate;
	private String securityCode;
	private String roamingAllowed;
	private String internationalAllowed;
	private String homeCarrierCode;
	private String messageLevel;
	private String serviceClass;

	private String status;
	private String language;
	private String servicePlanInd;

	private Balance balance;  //this is added for balance type and amount in future "balance" will be removed
	private String voyagerAccId;

	
	/**
	 * @return Returns the bal.
	 */
	public Balance getBalance() {
		return balance;
	}
	/**
	 * @param bal The bal to set.
	 */
	public void setBalance(Balance bal) {
		this.balance = bal;
	}
	/**
	 * @return Returns the cancelDate.
	 */
	public String getCancelDate() {
		return cancelDate;
	}
	/**
	 * @param cancelDate The cancelDate to set.
	 */
	public void setCancelDate(String cancelDate) {
		this.cancelDate = cancelDate;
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
	 * @return Returns the expDate.
	 */
	public String getExpDate() {
		return expDate;
	}
	/**
	 * @param expDate The expDate to set.
	 */
	public void setExpDate(String expDate) {
		this.expDate = expDate;
	}
	/**
	 * @return Returns the homeCarrierCode.
	 */
	public String getHomeCarrierCode() {
		return homeCarrierCode;
	}
	/**
	 * @param homeCarrierCode The homeCarrierCode to set.
	 */
	public void setHomeCarrierCode(String homeCarrierCode) {
		this.homeCarrierCode = homeCarrierCode;
	}
	/**
	 * @return Returns the internationalAllowed.
	 */
	public String getInternationalAllowed() {
		return internationalAllowed;
	}
	/**
	 * @param internationalAllowed The internationalAllowed to set.
	 */
	public void setInternationalAllowed(String internationalAllowed) {
		this.internationalAllowed = internationalAllowed;
	}
	/**
	 * @return Returns the language.
	 */
	public String getLanguage() {
		return language;
	}
	/**
	 * @param language The language to set.
	 */
	public void setLanguage(String language) {
		this.language = language;
	}
	/**
	 * @return Returns the messageLevel.
	 */
	public String getMessageLevel() {
		return messageLevel;
	}
	/**
	 * @param messageLevel The messageLevel to set.
	 */
	public void setMessageLevel(String messageLevel) {
		this.messageLevel = messageLevel;
	}
	/**
	 * @return Returns the min.
	 */
	public String getMin() {
		return min;
	}
	/**
	 * @param min The min to set.
	 */
	public void setMin(String min) {
		this.min = min;
	}
	/**
	 * @return Returns the roamingAllowed.
	 */
	public String getRoamingAllowed() {
		return roamingAllowed;
	}
	/**
	 * @param roamingAllowed The roamingAllowed to set.
	 */
	public void setRoamingAllowed(String roamingAllowed) {
		this.roamingAllowed = roamingAllowed;
	}
	/**
	 * @return Returns the securityCode.
	 */
	public String getSecurityCode() {
		return securityCode;
	}
	/**
	 * @param securityCode The securityCode to set.
	 */
	public void setSecurityCode(String securityCode) {
		this.securityCode = securityCode;
	}
	/**
	 * @return Returns the serviceClass.
	 */
	public String getServiceClass() {
		return serviceClass;
	}
	/**
	 * @param serviceClass The serviceClass to set.
	 */
	public void setServiceClass(String serviceClass) {
		this.serviceClass = serviceClass;
	}
	/**
	 * @return Returns the servicePlanInd.
	 */
	public String getServicePlanInd() {
		return servicePlanInd;
	}
	/**
	 * @param servicePlanInd The servicePlanInd to set.
	 */
	public void setServicePlanInd(String servicePlanInd) {
		this.servicePlanInd = servicePlanInd;
	}
	/**
	 * @return Returns the status.
	 */
	public String getStatus() {
		return status;
	}
	/**
	 * @param status The status to set.
	 */
	public void setStatus(String status) {
		this.status = status;
	}
	
	/**
	 * @return Returns the voyagerAccId.
	 */
	public String getVoyagerAccId() {
		return voyagerAccId;
	}
	/**
	 * @param voyagerAccId The voyagerAccId to set.
	 */
	public void setVoyagerAccId(String voyagerAccId) {
		this.voyagerAccId = voyagerAccId;
	}
	public String toString()
	{
		StringBuffer strBuf = new StringBuffer(256);

		strBuf.append(" INAgent Account Values = {");
		strBuf.append("		min="                        	+ min);
		strBuf.append(",	cardID="                    	+ cardID);
		strBuf.append(",	expDate="                   	+ expDate);
		strBuf.append(",	cancelDate="                	+ cancelDate);
		strBuf.append(",	securityCode="              	+ securityCode);
		strBuf.append(",	roamingAllowed="       		+ roamingAllowed);
		strBuf.append(",	internationalAllowed=" 		+ internationalAllowed);
		strBuf.append(",	homeCarrierCode="      		+ homeCarrierCode);
		strBuf.append(",	messageLevel="        		+ messageLevel);
		strBuf.append(",	serviceClass="        		+ serviceClass);
		strBuf.append(",	status="              		+ status);
		strBuf.append(",	language"			+ language);
		strBuf.append(",	servicePlanInd"  		+ servicePlanInd);
		strBuf.append(",	voyagerAccId"			+ voyagerAccId);
		strBuf.append(",	balance"			+ balance.toString());
		strBuf.append(" }");

		return strBuf.toString();
	}
}
