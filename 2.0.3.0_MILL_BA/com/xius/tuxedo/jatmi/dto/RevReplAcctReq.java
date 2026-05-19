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
public class RevReplAcctReq extends Object implements Serializable
{

	private static final long serialVersionUID = 1L;
	private String comment;
	private String origTransID;
	private String amount;
	private User user;
	private AcctID acctID;

	/** Added by Phani Ankani on 15th Feb 2007 for RAMP# 5136 (TF-MEXICO)
	 *  Altamira Reversal service call for MEXICO i.e, PP_GA_RCCAJERO needs original recharge transaction's authorization number
	 *  in  Altamria Reversal Request message.
	 */
	private String BS_authorizationNumber;

	public RevReplAcctReq() {

		// TODO Auto-generated constructor stub
	}
	/**
	 * @return Returns the acctID.
	 */
	public AcctID getAcctID() {
		return acctID;
	}
	/**
	 * @param acctID The acctID to set.
	 */
	public void setAcctID(AcctID acctID) {
		this.acctID = acctID;
	}
	/**
	 * @return Returns the comment.
	 */
	public String getComment() {
		return comment;
	}
	/**
	 * @param comment The comment to set.
	 */
	public void setComment(String comment) {
		this.comment = comment;
	}
	/**
	 * @return Returns the origTransID.
	 */
	public String getOrigTransID() {
		return origTransID;
	}
	/**
	 * @param origTransID The origTransID to set.
	 */
	public void setOrigTransID(String origTransID) {
		this.origTransID = origTransID;
	}
	/**
	 * @return Returns the user.
	 */
	public User getUser() {
		return user;
	}
	/**
	 * @param user The user to set.
	 */
	public void setUser(User user) {
		this.user = user;
	}
	public void setAmount(String amount){
		this.amount = amount;
	}
	public String getAmount(){
		return amount;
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

		strBuf.append(" INAgent Reverse Replenish Account Request Values = {");
		strBuf.append("		comment="		+ comment);
		strBuf.append(",	origTransID=" 		+ origTransID);
		strBuf.append(",	amount="    		+ amount);
		strBuf.append(",	user="  		+ user.toString());
		strBuf.append(",	acctID="	+ acctID.toString());
		strBuf.append(" }");

		return strBuf.toString();
	}
	
}
