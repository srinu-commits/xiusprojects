package com.xius.ericsson.bs.dto;

import java.io.Serializable;

public class GeneralGetDedicatedAccountInformationDTO implements Serializable,Cloneable {
		
		/**
		 * 
		 */
		private static final long serialVersionUID = -2071608091500569231L;
	 private String dedicatedAccountActiveValue1;
	 private String dedicatedAccountID;
	 private String dedicatedAccountUnitType;
	 private String dedicatedAccountValue1;
	 private String expiryDate;
	 private String startDate;
	public String getDedicatedAccountActiveValue1() {
		return dedicatedAccountActiveValue1;
	}
	public String getDedicatedAccountID() {
		return dedicatedAccountID;
	}
	public String getDedicatedAccountUnitType() {
		return dedicatedAccountUnitType;
	}
	public String getDedicatedAccountValue1() {
		return dedicatedAccountValue1;
	}
	public String getExpiryDate() {
		return expiryDate;
	}
	public String getStartDate() {
		return startDate;
	}
	public void setDedicatedAccountActiveValue1(String dedicatedAccountActiveValue1) {
		this.dedicatedAccountActiveValue1 = dedicatedAccountActiveValue1;
	}
	public void setDedicatedAccountID(String dedicatedAccountID) {
		this.dedicatedAccountID = dedicatedAccountID;
	}
	public void setDedicatedAccountUnitType(String dedicatedAccountUnitType) {
		this.dedicatedAccountUnitType = dedicatedAccountUnitType;
	}
	public void setDedicatedAccountValue1(String dedicatedAccountValue1) {
		this.dedicatedAccountValue1 = dedicatedAccountValue1;
	}
	public void setExpiryDate(String expiryDate) {
		this.expiryDate = expiryDate;
	}
	public void setStartDate(String startDate) {
		this.startDate = startDate;
	}
	@Override
	public String toString() {
		return "GeneralGetDedicatedAccountInformationDTO [dedicatedAccountActiveValue1="
				+ dedicatedAccountActiveValue1 + ", dedicatedAccountID=" + dedicatedAccountID
				+ ", dedicatedAccountUnitType=" + dedicatedAccountUnitType + ", dedicatedAccountValue1="
				+ dedicatedAccountValue1 + ", expiryDate=" + expiryDate + ", startDate=" + startDate + "]";
	}
	public GeneralGetDedicatedAccountInformationDTO(String dedicatedAccountActiveValue1, String dedicatedAccountID,
			String dedicatedAccountUnitType, String dedicatedAccountValue1, String expiryDate, String startDate) {
		super();
		this.dedicatedAccountActiveValue1 = dedicatedAccountActiveValue1;
		this.dedicatedAccountID = dedicatedAccountID;
		this.dedicatedAccountUnitType = dedicatedAccountUnitType;
		this.dedicatedAccountValue1 = dedicatedAccountValue1;
		this.expiryDate = expiryDate;
		this.startDate = startDate;
	}
	public GeneralGetDedicatedAccountInformationDTO() {
		super();
	}
	 
	
	
	 
	


}
