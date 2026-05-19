/*
 * Created on Apr 4, 2006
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
public class NewCard extends Object implements Serializable
{
		
	private static final long serialVersionUID = 1L;
		private Card newCard;
	
		public NewCard() {

			// TODO Auto-generated constructor stub
		}
		
		/**
		 * @return Returns the newCard.
		 */
		public Card getNewCard() {
			return newCard;
		}
		/**
		 * @param newCard The newCard to set.
		 */
		public void setNewCard(Card newCard) {
			this.newCard = newCard;
		}
		
		public String toString()
		{
			StringBuffer strBuf = new StringBuffer(256);

			strBuf.append(" INAgent New Card Values = {");
			strBuf.append("		newCard"             + newCard.toString());
			strBuf.append(" }");

			return strBuf.toString();
		}
}
