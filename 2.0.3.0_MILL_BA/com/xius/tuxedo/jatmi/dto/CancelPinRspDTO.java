package com.xius.tuxedo.jatmi.dto;

import java.io.Serializable;

public class CancelPinRspDTO implements Serializable {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private ResponseStatus responseStatus;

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

		strBuf.append(" INAgent CancelPin Response Values = {");
		strBuf.append("		responseStatus="       	+ responseStatus.toString());
		strBuf.append(" }");

		return strBuf.toString();
	}
}
