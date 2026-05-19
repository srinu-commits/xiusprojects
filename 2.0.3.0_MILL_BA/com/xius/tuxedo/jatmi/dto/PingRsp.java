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
public class PingRsp implements Serializable {

	private static final long serialVersionUID = 1L;
	private ResponseStatus responseStatus; 
	/**
	 * 
	 */
	public PingRsp() {
		super();
		// TODO Auto-generated constructor stub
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

		strBuf.append(" INAgent Ping Resposnse Values = {");
		strBuf.append("		newCard"             + responseStatus.toString());
		strBuf.append(" }");

		return strBuf.toString();
	}
}
