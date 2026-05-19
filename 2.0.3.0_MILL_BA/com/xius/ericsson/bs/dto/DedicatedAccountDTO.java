package com.xius.ericsson.bs.dto;

import java.io.Serializable;

//DedicatedAccount.java
public class DedicatedAccountDTO  implements Serializable,Cloneable {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = -2071608091500569231L;
 private int dedicatedAccountID;
 private int dedicatedAccountUnitType;
 private String dedicatedAccountValue1;
 private String expiryDate;
 private String startDate;

 public int getDedicatedAccountID() {
     return dedicatedAccountID;
 }

 public void setDedicatedAccountID(int dedicatedAccountID) {
     this.dedicatedAccountID = dedicatedAccountID;
 }

 public DedicatedAccountDTO() {
	super();
}

public DedicatedAccountDTO(int dedicatedAccountID, int dedicatedAccountUnitType, String dedicatedAccountValue1,
		String expiryDate, String startDate) {
	super();
	this.dedicatedAccountID = dedicatedAccountID;
	this.dedicatedAccountUnitType = dedicatedAccountUnitType;
	this.dedicatedAccountValue1 = dedicatedAccountValue1;
	this.expiryDate = expiryDate;
	this.startDate = startDate;
}

public int getDedicatedAccountUnitType() {
     return dedicatedAccountUnitType;
 }

 public void setDedicatedAccountUnitType(int dedicatedAccountUnitType) {
     this.dedicatedAccountUnitType = dedicatedAccountUnitType;
 }

 public String getDedicatedAccountValue1() {
     return dedicatedAccountValue1;
 }

 public void setDedicatedAccountValue1(String dedicatedAccountValue1) {
     this.dedicatedAccountValue1 = dedicatedAccountValue1;
 }

 public String getExpiryDate() {
     return expiryDate;
 }

 public void setExpiryDate(String expiryDate) {
     this.expiryDate = expiryDate;
 }

 public String getStartDate() {
     return startDate;
 }

 public void setStartDate(String startDate) {
     this.startDate = startDate;
 }

@Override
public String toString() {
	return "DedicatedAccount [dedicatedAccountID=" + dedicatedAccountID + ", dedicatedAccountUnitType="
			+ dedicatedAccountUnitType + ", dedicatedAccountValue1=" + dedicatedAccountValue1 + ", expiryDate="
			+ expiryDate + ", startDate=" + startDate + "]";
}
 
}

