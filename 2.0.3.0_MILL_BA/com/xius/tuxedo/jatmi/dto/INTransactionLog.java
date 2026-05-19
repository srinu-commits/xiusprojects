/*
 * Created on Apr 7, 2006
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
public class INTransactionLog implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private String   inTransId;
	private String   requestMessageDate;
	private String   requestMessage;
	private String   responseMessage;
	private String   responseMessageDate;
	private String   comments;
	private String   transType;
	private String   pmTransId;
	private String   carrierId;
	private 	String  errorDescp;
	private String   channelTypeId;
	private String   channelTypeDescp;
	private String   status;
	private String   txnBeginTime;
	private String   txnEndTime;
	private String   result;
	private String   txnRoundTripTime;
	private String   channelType;
	private String   channelTransId;
	private String   billingSystemId;
	
	/**
	 * 
	 */
	public INTransactionLog() {

		// TODO Auto-generated constructor stub
	}
	
	/**
	 * @return Returns the carrierId.
	 */
	public String getCarrierId() {
		return carrierId;
	}
	/**
	 * @param carrierId The carrierId to set.
	 */
	public void setCarrierId(String carrierId) {
		this.carrierId = carrierId;
	}
	/**
	 * @return Returns the channelTransId.
	 */
	public String getChannelTransId() {
		return channelTransId;
	}
	/**
	 * @param channelTransId The channelTransId to set.
	 */
	public void setChannelTransId(String channelTransId) {
		this.channelTransId = channelTransId;
	}
	/**
	 * @return Returns the channelType.
	 */
	public String getChannelType() {
		return channelType;
	}
	/**
	 * @param channelType The channelType to set.
	 */
	public void setChannelType(String channelType) {
		this.channelType = channelType;
	}
	/**
	 * @return Returns the channelTypeDescp.
	 */
	public String getChannelTypeDescp() {
		return channelTypeDescp;
	}
	/**
	 * @param channelTypeDescp The channelTypeDescp to set.
	 */
	public void setChannelTypeDescp(String channelTypeDescp) {
		this.channelTypeDescp = channelTypeDescp;
	}
	/**
	 * @return Returns the channelTypeId.
	 */
	public String getChannelTypeId() {
		return channelTypeId;
	}
	/**
	 * @param channelTypeId The channelTypeId to set.
	 */
	public void setChannelTypeId(String channelTypeId) {
		this.channelTypeId = channelTypeId;
	}
	/**
	 * @return Returns the comments.
	 */
	public String getComments() {
		return comments;
	}
	/**
	 * @param comments The comments to set.
	 */
	public void setComments(String comments) {
		this.comments = comments;
	}
	/**
	 * @return Returns the errorDescp.
	 */
	public String getErrorDescp() {
		return errorDescp;
	}
	/**
	 * @param errorDescp The errorDescp to set.
	 */
	public void setErrorDescp(String errorDescp) {
		this.errorDescp = errorDescp;
	}
	/**
	 * @return Returns the inTransId.
	 */
	public String getInTransId() {
		return inTransId;
	}
	/**
	 * @param inTransId The inTransId to set.
	 */
	public void setInTransId(String inTransId) {
		this.inTransId = inTransId;
	}
	/**
	 * @return Returns the pmTransId.
	 */
	public String getPmTransId() {
		return pmTransId;
	}
	/**
	 * @param pmTransId The pmTransId to set.
	 */
	public void setPmTransId(String pmTransId) {
		this.pmTransId = pmTransId;
	}
	/**
	 * @return Returns the requestMessage.
	 */
	public String getRequestMessage() {
		return requestMessage;
	}
	/**
	 * @param requestMessage The requestMessage to set.
	 */
	public void setRequestMessage(String requestMessage) {
		this.requestMessage = requestMessage;
	}
	/**
	 * @return Returns the requestMessageDate.
	 */
	public String getRequestMessageDate() {
		return requestMessageDate;
	}
	/**
	 * @param requestMessageDate The requestMessageDate to set.
	 */
	public void setRequestMessageDate(String requestMessageDate) {
		this.requestMessageDate = requestMessageDate;
	}
	/**
	 * @return Returns the responseMessage.
	 */
	public String getResponseMessage() {
		return responseMessage;
	}
	/**
	 * @param responseMessage The responseMessage to set.
	 */
	public void setResponseMessage(String responseMessage) {
		this.responseMessage = responseMessage;
	}
	/**
	 * @return Returns the responseMessageDate.
	 */
	public String getResponseMessageDate() {
		return responseMessageDate;
	}
	/**
	 * @param responseMessageDate The responseMessageDate to set.
	 */
	public void setResponseMessageDate(String responseMessageDate) {
		this.responseMessageDate = responseMessageDate;
	}
	/**
	 * @return Returns the result.
	 */
	public String getResult() {
		return result;
	}
	/**
	 * @param result The result to set.
	 */
	public void setResult(String result) {
		this.result = result;
	}
	/**
	 * @return Returns the status.
	 */
	public String getStatus() {
		return status;
	}
	/**
	 * @param status The status to set.
	 */
	public void setStatus(String status) {
		this.status = status;
	}
	/**
	 * @return Returns the transType.
	 */
	public String getTransType() {
		return transType;
	}
	/**
	 * @param transType The transType to set.
	 */
	public void setTransType(String transType) {
		this.transType = transType;
	}
	/**
	 * @return Returns the txnBeginTime.
	 */
	public String getTxnBeginTime() {
		return txnBeginTime;
	}
	/**
	 * @param txnBeginTime The txnBeginTime to set.
	 */
	public void setTxnBeginTime(String txnBeginTime) {
		this.txnBeginTime = txnBeginTime;
	}
	/**
	 * @return Returns the txnEndTime.
	 */
	public String getTxnEndTime() {
		return txnEndTime;
	}
	/**
	 * @param txnEndTime The txnEndTime to set.
	 */
	public void setTxnEndTime(String txnEndTime) {
		this.txnEndTime = txnEndTime;
	}
	/**
	 * @return Returns the txnRoundTripTime.
	 */
	public String getTxnRoundTripTime() {
		return txnRoundTripTime;
	}
	/**
	 * @param txnRoundTripTime The txnRoundTripTime to set.
	 */
	public void setTxnRoundTripTime(String txnRoundTripTime) {
		this.txnRoundTripTime = txnRoundTripTime;
	}

	public String getBillingSystemId() {
		return billingSystemId;
	}

	public void setBillingSystemId(String billingSystemId) {
		this.billingSystemId = billingSystemId;
	}
	
	public String toString()
	{
		StringBuffer strBuf = new StringBuffer(256);

		strBuf.append(" INAgent Transaction Log Values = {");
		strBuf.append("		inTransId="             + inTransId);
		strBuf.append("		requestMessageDate="    + requestMessageDate);
		strBuf.append(",	requestMessage="     	+ requestMessage);
		strBuf.append(",	responseMessage="    	+ responseMessage);
		strBuf.append(",	responseMessageDate="   + responseMessageDate);
		strBuf.append(",	comments="           	+ comments);
		strBuf.append(",	transType="          	+ transType);
		strBuf.append(",	pmTransId="          	+ pmTransId);
		strBuf.append(",	carrierId="          	+ carrierId);
		strBuf.append(",	errorDescp="         	+ errorDescp);
		strBuf.append("		channelTypeId="      	+ channelTypeId);
		strBuf.append(",	channelTypeDescp="   	+ channelTypeDescp);
		strBuf.append(",	status="             	+ status);
		strBuf.append(",	txnBeginTime="       	+ txnBeginTime);
		strBuf.append("		txnEndTime="         	+ txnEndTime);
		strBuf.append(",	result="             	+ result);
		strBuf.append("		txnRoundTripTime="   	+ txnRoundTripTime);
		strBuf.append("		channelType="        	+ channelType);
		strBuf.append(",	channelTransId="     	+ channelTransId);
		strBuf.append(",	billingSystemId="    	+ billingSystemId);
		strBuf.append(" }");

		return strBuf.toString();
	}
}
