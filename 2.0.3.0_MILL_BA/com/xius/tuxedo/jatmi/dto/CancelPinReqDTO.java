package com.xius.tuxedo.jatmi.dto;

import java.io.Serializable;

public class CancelPinReqDTO implements Serializable {
	
	private static final long serialVersionUID = 1L;
	private String prepaidSlNumber;
	private String pinNumber;
	
	
	/**
	 * @return Returns the pinNumber.
	 */
	public String getPinNumber() {
		return pinNumber;
	}
	/**
	 * @param pinNumber The pinNumber to set.
	 */
	public void setPinNumber(String pinNumber) {
		this.pinNumber = pinNumber;
	}
	/**
	 * @return Returns the prepaidSlNumber.
	 */
	public String getPrepaidSlNumber() {
		return prepaidSlNumber;
	}
	/**
	 * @param prepaidSlNumber The prepaidSlNumber to set.
	 */
	public void setPrepaidSlNumber(String prepaidSlNumber) {
		this.prepaidSlNumber = prepaidSlNumber;
	}
	
	public String toString()
	{
		StringBuffer strBuf = new StringBuffer(256);

		strBuf.append(" INAgent Cancel Pin Request Values = {");
		strBuf.append("		prepaidSlNumber="       	+ prepaidSlNumber);
		strBuf.append(",	pinNumber="            	+ pinNumber);
		strBuf.append(" }");

		return strBuf.toString();
	}
	

}
