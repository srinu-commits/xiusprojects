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
public class User implements Serializable  {
 
	private String interfac;
	private String language;
	private String userID;
	private String password;
	/**
	 * 
	 */
	public User() {
		interfac = "0";
		language = "english";
		// TODO Auto-generated constructor stub
	}
	
	
	/**
	 * @return Returns the interfac.
	 */
	public String getInterfac() {
		return interfac;
	}
	/**
	 * @param interfac The interfac to set.
	 */
	public void setInterfac(String interfac) {
		this.interfac = interfac;
	}
	/**
	 * @return Returns the language.
	 */
	public String getLanguage() {
		return language;
	}
	/**
	 * @param language The language to set.
	 */
	public void setLanguage(String language) {
		this.language = language;
	}
	/**
	 * @return Returns the password.
	 */
	public String getPassword() {
		return password;
	}
	/**
	 * @param password The password to set.
	 */
	public void setPassword(String password) {
		this.password = password;
	}
	/**
	 * @return Returns the userID.
	 */
	public String getUserID() {
		return userID;
	}
	/**
	 * @param userID The userID to set.
	 */
	public void setUserID(String userID) {
		this.userID = userID;
	}
}
