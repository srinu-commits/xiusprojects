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
public class AcctID  implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private String type;
	private String actId;
	/**
	 * 
	 */
	public AcctID() {
		type = "phone";
	}
	
	/**
	 * @return Returns the actId.
	 */
	public String getActId() {
		return actId;
	}
	/**
	 * @param actId The actId to set.
	 */
	public void setActId(String actId) {
		this.actId = actId;
	}
	/**
	 * @return Returns the type.
	 */
	public String getType() {
		return type;
	}
	/**
	 * @param type The type to set.
	 */
	public void setType(String type) {
		this.type = type;
	}
	public String toString()
	{
		StringBuffer strBuf = new StringBuffer(256);

		strBuf.append(" INAgent Account ID Values = {");
		strBuf.append("		type="                        	+ type);
		strBuf.append(",	actId="                    	+ actId);
		strBuf.append(" }");

		return strBuf.toString();
	}
}
