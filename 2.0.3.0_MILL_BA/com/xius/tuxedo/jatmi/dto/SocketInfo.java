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
public class SocketInfo implements Serializable{


	private static final long serialVersionUID = 1L;
	String TransId;
	// Main Server Details
	String servIPAddress;
	int servPort;
	String servStatus;
	// Simulator Server Details
	String simlIPAddress;
	int simlPort;
	String simlStatus;	
	
	public SocketInfo() {
		super();
		servPort = -1;
		simlPort = -1;
	}

	/**
	 * @return Returns the servIPAddress.
	 */
	public String getServIPAddress() {
		return servIPAddress;
	}
	/**
	 * @param servIPAddress The servIPAddress to set.
	 */
	public void setServIPAddress(String servIPAddress) {
		this.servIPAddress = servIPAddress;
	}
	/**
	 * @return Returns the servPort.
	 */
	public int getServPort() {
		return servPort;
	}
	/**
	 * @param servPort The servPort to set.
	 */
	public void setServPort(int servPort) {
		this.servPort = servPort;
	}
	/**
	 * @return Returns the servStatus.
	 */
	public String getServStatus() {
		return servStatus;
	}
	/**
	 * @param servStatus The servStatus to set.
	 */
	public void setServStatus(String servStatus) {
		this.servStatus = servStatus;
	}
	/**
	 * @return Returns the simlIPAddress.
	 */
	public String getSimlIPAddress() {
		return simlIPAddress;
	}
	/**
	 * @param simlIPAddress The simlIPAddress to set.
	 */
	public void setSimlIPAddress(String simlIPAddress) {
		this.simlIPAddress = simlIPAddress;
	}
	/**
	 * @return Returns the simlPort.
	 */
	public int getSimlPort() {
		return simlPort;
	}
	/**
	 * @param simlPort The simlPort to set.
	 */
	public void setSimlPort(int simlPort) {
		this.simlPort = simlPort;
	}
	/**
	 * @return Returns the simlStatus.
	 */
	public String getSimlStatus() {
		return simlStatus;
	}
	/**
	 * @param simlStatus The simlStatus to set.
	 */
	public void setSimlStatus(String simlStatus) {
		this.simlStatus = simlStatus;
	}
	/**
	 * @return Returns the transId.
	 */
	public String getTransId() {
		return TransId;
	}
	/**
	 * @param transId The transId to set.
	 */
	public void setTransId(String transId) {
		TransId = transId;
	}
	
	public String toString()
	{
		StringBuffer strBuf = new StringBuffer(256);

		strBuf.append(" Socket Values = {");
		strBuf.append("		TransId="		+ TransId);
		strBuf.append(",	servIPAddress=" 	+ servIPAddress);
		strBuf.append(",	servPort="    		+ servPort);
		strBuf.append("		servStatus="  		+ servStatus);
		strBuf.append(",	simlIPAddress="		+ simlIPAddress);
		strBuf.append(",	simlPort="  		+ simlPort);
		strBuf.append(",	simlStatus="   		+ simlStatus);
		strBuf.append(" }");

		return strBuf.toString();
	}
}
