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
public class CardInqReq extends Object implements Serializable
{
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private User user;
	private String cardID;
	/**
	 * 
	 */
	public CardInqReq() {
	
		// TODO Auto-generated constructor stub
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

		strBuf.append(" INAgent Card Inquiry Request Values = {");
		strBuf.append("		cardID="            	+ cardID);
		strBuf.append(",	user="        		+ user.toString());
		strBuf.append(" }");

		return strBuf.toString();
	}
}
