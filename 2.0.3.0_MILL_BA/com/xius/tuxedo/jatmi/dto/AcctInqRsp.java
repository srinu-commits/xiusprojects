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
public class AcctInqRsp implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public AcctInqRsp() {
		super();
		// TODO Auto-generated constructor stub
	}
	private ResponseStatus responseStatus;
	private Acct acct;

	private String  sSecActuacion;
	private String  sfecRecarga;
	private String  dimp_recarga;
	private String  dval_impuesto;
	private String  scod_usuario;
	private String  scod_admin;
	private String  scod_origreca;
	private String  scod_estarec;
	
	
	/**
	 * @return the scod_origreca
	 */
	public String getScod_origreca() {
		return scod_origreca;
	}
	/**
	 * @param scodOrigreca the scod_origreca to set
	 */
	public void setScod_origreca(String scodOrigreca) {
		scod_origreca = scodOrigreca;
	}
	/**
	 * @return the scod_estarec
	 */
	public String getScod_estarec() {
		return scod_estarec;
	}
	/**
	 * @param scodEstarec the scod_estarec to set
	 */
	public void setScod_estarec(String scodEstarec) {
		scod_estarec = scodEstarec;
	}
	/**
	 * @return the sSecActuacion
	 */
	public String getsSecActuacion() {
		return sSecActuacion;
	}
	/**
	 * @param sSecActuacion the sSecActuacion to set
	 */
	public void setsSecActuacion(String sSecActuacion) {
		this.sSecActuacion = sSecActuacion;
	}
	/**
	 * @return the sfecRecarga
	 */
	public String getSfecRecarga() {
		return sfecRecarga;
	}
	/**
	 * @param sfecRecarga the sfecRecarga to set
	 */
	public void setSfecRecarga(String sfecRecarga) {
		this.sfecRecarga = sfecRecarga;
	}
	/**
	 * @return the dimp_recarga
	 */
	public String getDimp_recarga() {
		return dimp_recarga;
	}
	/**
	 * @param dimpRecarga the dimp_recarga to set
	 */
	public void setDimp_recarga(String dimpRecarga) {
		dimp_recarga = dimpRecarga;
	}
	/**
	 * @return the dval_impuesto
	 */
	public String getDval_impuesto() {
		return dval_impuesto;
	}
	/**
	 * @param dvalImpuesto the dval_impuesto to set
	 */
	public void setDval_impuesto(String dvalImpuesto) {
		dval_impuesto = dvalImpuesto;
	}
	/**
	 * @return the scod_usuario
	 */
	public String getScod_usuario() {
		return scod_usuario;
	}
	/**
	 * @param scodUsuario the scod_usuario to set
	 */
	public void setScod_usuario(String scodUsuario) {
		scod_usuario = scodUsuario;
	}
	/**
	 * @return the scod_admin
	 */
	public String getScod_admin() {
		return scod_admin;
	}
	/**
	 * @param scodAdmin the scod_admin to set
	 */
	public void setScod_admin(String scodAdmin) {
		scod_admin = scodAdmin;
	}
	/**
	 * @return Returns the acct.
	 */
	public Acct getAcct() {
		return acct;
	}
	/**
	 * @param acct The acct to set.
	 */
	public void setAcct(Acct acct) {
		this.acct = acct;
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

		strBuf.append(" INAgent Account Inquiry Response Values = {");
		strBuf.append("		responseStatuse="       	+ responseStatus.toString());
		strBuf.append(",	acct="            			+ acct.toString());
		strBuf.append(" }");

		return strBuf.toString();
	}
}
