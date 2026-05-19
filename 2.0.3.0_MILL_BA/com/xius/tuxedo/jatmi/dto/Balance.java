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
public class Balance implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public Balance() {
		super();
		// TODO Auto-generated constructor stub
	}
	private String currency;
	private String balance;
	private String units;

	/**
	 * @return Returns the balance.
	 */
	public String getBalance() {
		return balance;
	}
	/**
	 * @param balance The balance to set.
	 */
	public void setBalance(String balance) {
		this.balance = balance;
	}
	/**
	 * @return Returns the currency.
	 */
	public String getCurrency() {
		return currency;
	}
	/**
	 * @param currency The currency to set.
	 */
	public void setCurrency(String currency) {
		this.currency = currency;
	}
	
	/**
	 * @return Returns the units.
	 */
	public String getUnits() {
		return units;
	}
	/**
	 * @param units The units to set.
	 */
	public void setUnits(String units) {
		this.units = units;
	}
	public String toString()
	{
		StringBuffer strBuf = new StringBuffer(256);

		strBuf.append(" INAgent Balance Values = {");
		strBuf.append("		currency="    		   	+ currency);
		strBuf.append(",	balance="            	+ balance);
		strBuf.append(",	units="             	+ units);
		strBuf.append(" }");

		return strBuf.toString();
	}
}
