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
public class INRequestDTO implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private String version;
	private AcctInqReq actInRq;
	private ReplAcctReq replAcctReq;
	private RevReplAcctReq revReplAcctReq;
	private CardInqReq cardInqReq; 
	private CardUpdReq cardUpdReq;
	private INData inData;
	private String pingReq;
	
	public INRequestDTO() {
		version ="1.0";
	}	
	
	/**
	 * @return Returns the pingReq.
	 */
	public String getPingReq() {
		return pingReq;
	}
	/**
	 * @param pingReq The pingReq to set.
	 */
	public void setPingReq(String pingReq) {
		this.pingReq = pingReq;
	}
	/**
	 * @return Returns the cardUpdReq.
	 */
	public CardUpdReq getCardUpdReq() {
		return cardUpdReq;
	}
	/**
	 * @param cardUpdReq The cardUpdReq to set.
	 */
	public void setCardUpdReq(CardUpdReq cardUpdReq) {
		this.cardUpdReq = cardUpdReq;
	}
	/**
	 * @return Returns the replAcctReq.
	 */
	public ReplAcctReq getReplAcctReq() {
		return replAcctReq;
	}
	/**
	 * @param replAcctReq The replAcctReq to set.
	 */
	public void setReplAcctReq(ReplAcctReq replAcctReq) {
		this.replAcctReq = replAcctReq;
	}

	
	/**
	 * @return Returns the actInRq.
	 */
	public AcctInqReq getActInRq() {
		return actInRq;
	}
	/**
	 * @param actInRq The actInRq to set.
	 */
	public void setActInRq(AcctInqReq actInRq) {
		this.actInRq = actInRq;
	}
	/**
	 * @return Returns the version.
	 */
	public String getVersion() {
		return version;
	}
	/**
	 * @param version The version to set.
	 */
	public void setVersion(String version) {
		this.version = version;
	}
	/**
	 * @return Returns the cardInqReq.
	 */
	public CardInqReq getCardInqReq() {
		return cardInqReq;
	}
	/**
	 * @param cardInqReq The cardInqReq to set.
	 */
	public void setCardInqReq(CardInqReq cardInqReq) {
		this.cardInqReq = cardInqReq;
	}
	/**
	 * @return Returns the revReplAcctReq.
	 */
	public RevReplAcctReq getRevReplAcctReq() {
		return revReplAcctReq;
	}
	/**
	 * @param revReplAcctReq The revReplAcctReq to set.
	 */
	public void setRevReplAcctReq(RevReplAcctReq revReplAcctReq) {
		this.revReplAcctReq = revReplAcctReq;
	}
	/**
	 * @return Returns the inData.
	 */
	public INData getInData() {
		return inData;
	}
	/**
	 * @param inData The inData to set.
	 */
	public void setInData(INData inData) {
		this.inData = inData;
	}
	
	public String toString()
	{
		StringBuffer strBuf = new StringBuffer(256);

		strBuf.append(" INAgent Request Values = {");
		strBuf.append("		version="          	+ version);
		strBuf.append(",	actInRq="   		+ actInRq.toString());
		strBuf.append(",	replAcctReq="   	+ replAcctReq.toString());
		strBuf.append(",	revReplAcctReq="   	+ revReplAcctReq.toString());
		strBuf.append(",	cardInqReq="   		+ cardInqReq.toString());
		strBuf.append(",	cardUpdReq="   		+ cardUpdReq.toString());
		strBuf.append(",	inData="   		+ inData.toString());
		strBuf.append(",	pingReq="    		+ pingReq);
		strBuf.append(" }");

		return strBuf.toString();
	}
}
