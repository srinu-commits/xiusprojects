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
public class OrigCard extends Object implements Serializable
{

		private static final long serialVersionUID = 1L;
		private Card origCard;
		/**
		 * 
		 */
		public OrigCard() {

			// TODO Auto-generated constructor stub
		}
		/**
		 * @return Returns the origCard.
		 */
		public Card getOrigCard() {
			return origCard;
		}
		/**
		 * @param origCard The origCard to set.
		 */
		public void setOrigCard(Card origCard) {
			this.origCard = origCard;
		}
		public String toString()
		{
			StringBuffer strBuf = new StringBuffer(256);

			strBuf.append(" INAgent Original Card Values = {");
			strBuf.append("		newCard"             + origCard.toString());
			strBuf.append(" }");

			return strBuf.toString();
		}
}
