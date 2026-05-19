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
public class INResponseDTO implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private String version;
	private String transID;
	private	AcctInqRsp  acctInqRsp;  
	private ReplAcctRsp replAcctRsp;
	private RevReplAcctRsp revReplAcctRsp;
	private CardInqRsp cardInqRsp; 
	private CardUpdRsp cardUpdRsp;
	private Balance balEnquire;
	private INTransactionLog inTransLogs;
	private PingRsp pingRsp;
	
	public INResponseDTO() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	/**
	 * @return Returns the pingRsp.
	 */
	public PingRsp getPingRsp() {
		return pingRsp;
	}
	/**
	 * @param pingRsp The pingRsp to set.
	 */
	public void setPingRsp(PingRsp pingRsp) {
		this.pingRsp = pingRsp;
	}
	/**
	 * @return Returns the inTransLogs.
	 */
	public INTransactionLog getInTransLogs() {
		return inTransLogs;
	}
	/**
	 * @param inTransLogs The inTransLogs to set.
	 */
	public void setInTransLogs(INTransactionLog inTransLogs) {
		this.inTransLogs = inTransLogs;
	}
	/**
	 * @return Returns the balEnquire.
	 */
	public Balance getBalEnquire() {
		return balEnquire;
	}
	/**
	 * @param balEnquire The balEnquire to set.
	 */
	public void setBalEnquire(Balance balEnquire) {
		this.balEnquire = balEnquire;
	}
	/**
	 * @return Returns the cardUpdRsp.
	 */
	public CardUpdRsp getCardUpdRsp() {
		return cardUpdRsp;
	}
	/**
	 * @param cardUpdRsp The cardUpdRsp to set.
	 */
	public void setCardUpdRsp(CardUpdRsp cardUpdRsp) {
		this.cardUpdRsp = cardUpdRsp;
	}

	/**
	 * @return Returns the cardInqRsp.
	 */
	public CardInqRsp getCardInqRsp() {
		return cardInqRsp;
	}
	/**
	 * @param cardInqRsp The cardInqRsp to set.
	 */
	public void setCardInqRsp(CardInqRsp cardInqRsp) {
		this.cardInqRsp = cardInqRsp;
	}
	/**
	 * @return Returns the transID.
	 */
	public String getTransID() {
		return transID;
	}
	/**
	 * @param transID The transID to set.
	 */
	public void setTransID(String transID) {
		this.transID = transID;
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
	 * @return Returns the acctInqRsp.
	 */
	public AcctInqRsp getAcctInqRsp() {
		return acctInqRsp;
	}
	/**
	 * @param acctInqRsp The acctInqRsp to set.
	 */
	public void setAcctInqRsp(AcctInqRsp acctInqRsp) {
		this.acctInqRsp = acctInqRsp;
	}
	/**
	 * @return Returns the replAcctRsp.
	 */
	public ReplAcctRsp getReplAcctRsp() {
		return replAcctRsp;
	}
	/**
	 * @param replAcctRsp The replAcctRsp to set.
	 */
	public void setReplAcctRsp(ReplAcctRsp replAcctRsp) {
		this.replAcctRsp = replAcctRsp;
	}
	/**
	 * @return Returns the revReplAcctRsp.
	 */
	public RevReplAcctRsp getRevReplAcctRsp() {
		return revReplAcctRsp;
	}
	/**
	 * @param revReplAcctRsp The revReplAcctRsp to set.
	 */
	public void setRevReplAcctRsp(RevReplAcctRsp revReplAcctRsp) {
		this.revReplAcctRsp = revReplAcctRsp;
	}
	
	public String toString()
	{
		StringBuffer strBuf = new StringBuffer(256);

		strBuf.append(" INAgent Response Values = {");
		strBuf.append("		version="          	+ version);
		strBuf.append("		transID="          	+ transID);
		strBuf.append(",	acctInqRsp="   		+ acctInqRsp.toString());
		strBuf.append(",	replAcctRsp="   	+ replAcctRsp.toString());
		strBuf.append(",	revReplAcctRsp="   	+ revReplAcctRsp.toString());
		strBuf.append(",	cardInqRsp="   		+ cardInqRsp.toString());
		strBuf.append(",	cardUpdRsp="   		+ cardUpdRsp.toString());
		strBuf.append(",	balEnquire="   		+ balEnquire.toString());
		strBuf.append(",	inTransLogs="   	+ inTransLogs.toString());
		strBuf.append(",	pingRsp="    		+ pingRsp);
		strBuf.append(" }");

		return strBuf.toString();
	}
}
