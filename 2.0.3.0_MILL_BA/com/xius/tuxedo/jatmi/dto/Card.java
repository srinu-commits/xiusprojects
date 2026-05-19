/*
 * Created on Apr 3, 2006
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
public class Card extends Object implements Serializable
{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private String 	faceValue;
	private String 	activationFee;
	private String 	replFee;
	private String 	globalFreeMins;
	private String 	freeMins1;
	private String 	freeMins2;
	private String 	freeMins3;
	private String 	freeMins4;
	private String 	freeMins5;
	private String 	status;
	 /**
	 * 
	 */
	public Card() {
	
		// TODO Auto-generated constructor stub
	}
	/**
	 * @return Returns the activationFee.
	 */
	public String getActivationFee() {
		return activationFee;
	}
	/**
	 * @param activationFee The activationFee to set.
	 */
	public void setActivationFee(String activationFee) {
		this.activationFee = activationFee;
	}
	/**
	 * @return Returns the faceValue.
	 */
	public String getFaceValue() {
		return faceValue;
	}
	/**
	 * @param faceValue The faceValue to set.
	 */
	public void setFaceValue(String faceValue) {
		this.faceValue = faceValue;
	}
	/**
	 * @return Returns the freeMins1.
	 */
	public String getFreeMins1() {
		return freeMins1;
	}
	/**
	 * @param freeMins1 The freeMins1 to set.
	 */
	public void setFreeMins1(String freeMins1) {
		this.freeMins1 = freeMins1;
	}
	/**
	 * @return Returns the freeMins2.
	 */
	public String getFreeMins2() {
		return freeMins2;
	}
	/**
	 * @param freeMins2 The freeMins2 to set.
	 */
	public void setFreeMins2(String freeMins2) {
		this.freeMins2 = freeMins2;
	}
	/**
	 * @return Returns the freeMins3.
	 */
	public String getFreeMins3() {
		return freeMins3;
	}
	/**
	 * @param freeMins3 The freeMins3 to set.
	 */
	public void setFreeMins3(String freeMins3) {
		this.freeMins3 = freeMins3;
	}
	/**
	 * @return Returns the freeMins4.
	 */
	public String getFreeMins4() {
		return freeMins4;
	}
	/**
	 * @param freeMins4 The freeMins4 to set.
	 */
	public void setFreeMins4(String freeMins4) {
		this.freeMins4 = freeMins4;
	}
	/**
	 * @return Returns the freeMins5.
	 */
	public String getFreeMins5() {
		return freeMins5;
	}
	/**
	 * @param freeMins5 The freeMins5 to set.
	 */
	public void setFreeMins5(String freeMins5) {
		this.freeMins5 = freeMins5;
	}
	/**
	 * @return Returns the globalFreeMins.
	 */
	public String getGlobalFreeMins() {
		return globalFreeMins;
	}
	/**
	 * @param globalFreeMins The globalFreeMins to set.
	 */
	public void setGlobalFreeMins(String globalFreeMins) {
		this.globalFreeMins = globalFreeMins;
	}
	/**
	 * @return Returns the replFee.
	 */
	public String getReplFee() {
		return replFee;
	}
	/**
	 * @param replFee The replFee to set.
	 */
	public void setReplFee(String replFee) {
		this.replFee = replFee;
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
	public String toString()
	{
		StringBuffer strBuf = new StringBuffer(256);

		strBuf.append(" INAgent Card Values = {");
		strBuf.append("		faceValue="            	+ faceValue);
		strBuf.append(",	activationFee="        	+ activationFee);
		strBuf.append(",	replFee="           	+ replFee);
		strBuf.append(",	globalFreeMins="   	+ globalFreeMins);
		strBuf.append("		freeMins1="     	+ freeMins1);
		strBuf.append(",	freeMins2="     	+ freeMins2);
		strBuf.append(",	freeMins3="     	+ freeMins3);
		strBuf.append(",	freeMins4="     	+ freeMins4);
		strBuf.append("		freeMins5="     	+ freeMins5);
		strBuf.append(",	status="        	+ status);
		strBuf.append(" }");

		return strBuf.toString();
	}
}
