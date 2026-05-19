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
public class CardInqRsp extends Object implements Serializable
{
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private Card card;
	private String cardID;
	private ResponseStatus responseStatus;
	/**
	 * 
	 */
	public CardInqRsp() {

		// TODO Auto-generated constructor stub
	}
	/**
	 * @return Returns the card.
	 */
	public Card getCard() {
		return card;
	}
	/**
	 * @param card The card to set.
	 */
	public void setCard(Card card) {
		this.card = card;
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
	public String toString()
	{
		StringBuffer strBuf = new StringBuffer(256);

		strBuf.append(" INAgent Card Inquiry Response Values = {");
		strBuf.append("		cardID="            	+ cardID);
		strBuf.append(",	card="        		+ card.toString());
		strBuf.append(",	responseStatus="        + responseStatus.toString());
		strBuf.append(" }");

		return strBuf.toString();
	}
}
