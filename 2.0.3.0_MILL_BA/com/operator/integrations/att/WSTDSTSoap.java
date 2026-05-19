/**
 * WSTDSTSoap.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package com.operator.integrations.att;

public interface WSTDSTSoap extends java.rmi.Remote {
    public com.operator.integrations.att.LGNResponseLGNResult LGN(java.lang.String lpar1, java.lang.String lpar2, java.lang.String lreqid) throws java.rmi.RemoteException;
    public com.operator.integrations.att.BQResponseBQResult BQ(java.lang.String lacount, java.lang.String sessionID) throws java.rmi.RemoteException;
    public com.operator.integrations.att.TRQResponseTRQResult TRQ(java.lang.String laccount, java.lang.String lmin, java.lang.String lcarrier, java.lang.String lammount, java.lang.String sessionID) throws java.rmi.RemoteException;
    public java.lang.String LGF(java.lang.String sessionID) throws java.rmi.RemoteException;
    public com.operator.integrations.att.TRRResponseTRRResult TRR(java.lang.String laccount, java.lang.String lmin, java.lang.String lcarrier, java.lang.String lammount, java.lang.String responseTran, java.lang.String responseCause, java.lang.String sessionID) throws java.rmi.RemoteException;
    public com.operator.integrations.att.TRSResponseTRSResult TRS(java.lang.String laccount, java.lang.String lmin, java.lang.String lcarrier, java.lang.String lammount, java.lang.String sessionIdTran, java.lang.String responseCause, java.lang.String sessionID) throws java.rmi.RemoteException;
    public com.operator.integrations.att.TRCResponseTRCResult TRC(java.lang.String laccount, java.lang.String sessionIdTran, java.lang.String sessionID) throws java.rmi.RemoteException;
}
