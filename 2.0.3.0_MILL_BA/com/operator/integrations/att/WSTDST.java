/**
 * WSTDST.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package com.operator.integrations.att;

public interface WSTDST extends javax.xml.rpc.Service {
    public java.lang.String getWSTDSTSoap12Address();

    public com.operator.integrations.att.WSTDSTSoap getWSTDSTSoap12() throws javax.xml.rpc.ServiceException;

    public com.operator.integrations.att.WSTDSTSoap getWSTDSTSoap12(java.net.URL portAddress) throws javax.xml.rpc.ServiceException;
    public java.lang.String getWSTDSTSoapAddress();

    public com.operator.integrations.att.WSTDSTSoap getWSTDSTSoap() throws javax.xml.rpc.ServiceException;

    public com.operator.integrations.att.WSTDSTSoap getWSTDSTSoap(java.net.URL portAddress) throws javax.xml.rpc.ServiceException;
}
