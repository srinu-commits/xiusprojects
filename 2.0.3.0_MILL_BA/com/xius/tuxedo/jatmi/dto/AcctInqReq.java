/*
 * Created on Mar 3, 2006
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
public class AcctInqReq implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private String securityCode;
	private User user;
	private AcctID acctId;
	private int test;

	public AcctInqReq() {
		// TODO Auto-generated constructor stub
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
	 * @return Returns the test.
	 */
	public int getTest() {
		return test;
	}
	/**
	 * @param test The test to set.
	 */
	public void setTest(int test) {
		this.test = test;
	}
	/**
	 * @return Returns the acctId.
	 */
	public AcctID getAcctId() {
		return acctId;
	}
	/**
	 * @param acctId The acctId to set.
	 */
	public void setAcctId(AcctID acctId) {
		this.acctId = acctId;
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

		strBuf.append(" INAgent Account Enquiry Request Values = {");
		strBuf.append("		securityCode="       	+ securityCode);
		strBuf.append(",	test="            	+ test);
		strBuf.append(",	user="             	+ user.toString());
		strBuf.append(",	acctId="           	+ acctId.toString());
		strBuf.append(" }");

		return strBuf.toString();
	}
}
