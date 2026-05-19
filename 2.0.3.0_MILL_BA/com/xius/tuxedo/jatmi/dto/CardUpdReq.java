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
public class CardUpdReq extends Object implements Serializable
{
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private User user;
	private String cardID;
	private String comment;

	private NewCard newCard;
	private OrigCard origCard;
	/**
	 * 
	 */
	public CardUpdReq() {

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
	 * @return Returns the newCard.
	 */
	public NewCard getNewCard() {
		return newCard;
	}
	/**
	 * @param newCard The newCard to set.
	 */
	public void setNewCard(NewCard newCard) {
		this.newCard = newCard;
	}
	/**
	 * @return Returns the origCard.
	 */
	public OrigCard getOrigCard() {
		return origCard;
	}
	/**
	 * @param origCard The origCard to set.
	 */
	public void setOrigCard(OrigCard origCard) {
		this.origCard = origCard;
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

		strBuf.append(" INAgent Card Update Values = {");
		strBuf.append("		cardID="            	+ cardID);
		strBuf.append(",	newCard="        	+ newCard.toString());
		strBuf.append(",	origCard="		+ origCard.toString());
		strBuf.append(",	user="   		+ user.toString());
		strBuf.append("		comment="     		+ comment);
		strBuf.append(" }");

		return strBuf.toString();
	}
}
