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
public class ReplAcctReq implements Serializable {

	private static final long serialVersionUID = 1L;
	private String comment;
	private User user;
	private AcctID acctID;
	private ReplDetails replDetails;

	
	public ReplAcctReq() {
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
	 * @return Returns the replDetails.
	 */
	public ReplDetails getReplDetails() {
		return replDetails;
	}
	/**
	 * @param replDetails The replDetails to set.
	 */
	public void setReplDetails(ReplDetails replDetails) {
		this.replDetails = replDetails;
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
	
	public String toString()
	{
		StringBuffer strBuf = new StringBuffer(256);

		strBuf.append(" INAgent Replenish Account Request Values = {");
		strBuf.append("		comment="	        + comment);
		strBuf.append("		user="			+ user.toString());
		strBuf.append(",	acctID="     		+ acctID.toString());
		strBuf.append(",	replDetails="    	+ replDetails.toString());
		strBuf.append(" }");

		return strBuf.toString();
	}
}
