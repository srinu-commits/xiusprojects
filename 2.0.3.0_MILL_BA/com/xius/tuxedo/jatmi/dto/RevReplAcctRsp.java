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
public class RevReplAcctRsp implements Serializable {

	private static final long serialVersionUID = 1L;
	private ResponseStatus responseStatus;
	private Acct acct;
	
	/** Added by Phani Ankani on 15th Feb 2007 for RAMP# 5136 (TF-MEXICO)
	 *  Altamira Reversal service call for MEXICO i.e, PP_GA_RCCAJERO returns transaction's authorization number 
	 *  in Altamira Response message.
	 */	
	private String BS_authorizationNumber;

	/**
	 * @return Returns the acct.
	 */
	
	public RevReplAcctRsp() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Acct getAcct() {
		return acct;
	}
	/**
	 * @param acct The acct to set.
	 */
	public void setAcct(Acct acct) {
		this.acct = acct;
	}
	/**
	 * @return Returns the responseStatus.
	 */
	public ResponseStatus getResponseStatus() {
		return responseStatus;
	}
	/**
	 * @param responseStatus The responseStatus to set.
	 */
	public void setResponseStatus(ResponseStatus responseStatus) {
		this.responseStatus = responseStatus;
	}
	
	public String getBS_authorizationNumber() {
		return BS_authorizationNumber;
	}
	public void setBS_authorizationNumber(String number) {
		BS_authorizationNumber = number;
	}
	
	public String toString()
	{
		StringBuffer strBuf = new StringBuffer(256);

		strBuf.append(" INAgent Reverse Replenish Account Response Values = {");
		strBuf.append("		responseStatus="  	+ responseStatus.toString());
		strBuf.append(",	acct="			+ acct.toString());
		strBuf.append(",	BS_authorizationNumber="	        + BS_authorizationNumber);
		strBuf.append(" }");

		return strBuf.toString();
	}
}
