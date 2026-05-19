/**
 * Teria.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package com.operator.integrations.teria;

public interface Teria extends java.rmi.Remote {
    public java.lang.String saleRequest(java.lang.String ticket, int storeId, java.lang.String accountNo, java.lang.String externalId, java.lang.String productId, java.lang.String phone, java.lang.String amount) throws java.rmi.RemoteException;
    public java.lang.String saleCheck(java.lang.String ticket, java.lang.String externalId) throws java.rmi.RemoteException;
    public java.lang.String responseTelcel(java.lang.String ticket) throws java.rmi.RemoteException;
    public java.lang.String getProducts(java.lang.String ticket) throws java.rmi.RemoteException;
    public java.lang.String balanceRequest(java.lang.String ticket, int companyId, int storeId) throws java.rmi.RemoteException;
    public java.lang.String alive(java.lang.String ticket) throws java.rmi.RemoteException;
    public java.lang.String changePassword(java.lang.String ticket, java.lang.String company, java.lang.String user, java.lang.String password, java.lang.String password2) throws java.rmi.RemoteException;
    public java.lang.String status(java.lang.String ticket) throws java.rmi.RemoteException;
    public java.lang.String login(java.lang.String company, java.lang.String userId, java.lang.String password) throws java.rmi.RemoteException;
    public void logout(java.lang.String ticket) throws java.rmi.RemoteException;
}
