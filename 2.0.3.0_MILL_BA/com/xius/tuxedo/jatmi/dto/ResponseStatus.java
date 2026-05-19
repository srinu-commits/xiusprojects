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
public class ResponseStatus  implements Serializable {


	private static final long serialVersionUID = 1L;


	public ResponseStatus() {

		// TODO Auto-generated constructor stub
	}
	private String errorDescription;
	private String errorNumber;
	private String status;
	private String errorMessage;  //Variable used for xmlEvent Schema only

	
	/**
	 * @return Returns the errorDescription.
	 */
	public String getErrorDescription() {
		return errorDescription;
	}
	/**
	 * @param errorDescription The errorDescription to set.
	 */
	public void setErrorDescription(String errorDescription) {
		this.errorDescription = errorDescription;
	}
	/**
	 * @return Returns the errorMessage.
	 */
	public String getErrorMessage() {
		return errorMessage;
	}
	/**
	 * @param errorMessage The errorMessage to set.
	 */
	public void setErrorMessage(String errorMessage) {
		this.errorMessage = errorMessage;
	}
	/**
	 * @return Returns the errorNumber.
	 */
	public String getErrorNumber() {
		return errorNumber;
	}
	/**
	 * @param errorNumber The errorNumber to set.
	 */
	public void setErrorNumber(String errorNumber) {
		this.errorNumber = errorNumber;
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
	public String toString()
	{
		StringBuffer strBuf = new StringBuffer(256);

		strBuf.append(" INAgent Response Status Values = {");
		strBuf.append("		errorDescription="      + errorDescription);
		strBuf.append(",	errorNumber=" 		+ errorNumber);
		strBuf.append(",	status="    		+ status);
		strBuf.append(",	errorMessage="  	+ errorMessage);
		strBuf.append(" }");

		return strBuf.toString();
	}
}
