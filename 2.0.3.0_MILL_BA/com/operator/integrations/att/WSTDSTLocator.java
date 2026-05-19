/**
 * WSTDSTLocator.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package com.operator.integrations.att;

public class WSTDSTLocator extends org.apache.axis.client.Service implements com.operator.integrations.att.WSTDST {

    public WSTDSTLocator() {
    }


    public WSTDSTLocator(org.apache.axis.EngineConfiguration config) {
        super(config);
    }

    public WSTDSTLocator(java.lang.String wsdlLoc, javax.xml.namespace.QName sName) throws javax.xml.rpc.ServiceException {
        super(wsdlLoc, sName);
    }

    // Use to get a proxy class for WSTDSTSoap12
    private java.lang.String WSTDSTSoap12_address = "https://emtolvtas/wstdst/wstdst.asmx";

    public java.lang.String getWSTDSTSoap12Address() {
        return WSTDSTSoap12_address;
    }

    // The WSDD service name defaults to the port name.
    private java.lang.String WSTDSTSoap12WSDDServiceName = "WSTDSTSoap12";

    public java.lang.String getWSTDSTSoap12WSDDServiceName() {
        return WSTDSTSoap12WSDDServiceName;
    }

    public void setWSTDSTSoap12WSDDServiceName(java.lang.String name) {
        WSTDSTSoap12WSDDServiceName = name;
    }

    public com.operator.integrations.att.WSTDSTSoap getWSTDSTSoap12() throws javax.xml.rpc.ServiceException {
       java.net.URL endpoint;
        try {
            endpoint = new java.net.URL(WSTDSTSoap12_address);
        }
        catch (java.net.MalformedURLException e) {
            throw new javax.xml.rpc.ServiceException(e);
        }
        return getWSTDSTSoap12(endpoint);
    }

    public com.operator.integrations.att.WSTDSTSoap getWSTDSTSoap12(java.net.URL portAddress) throws javax.xml.rpc.ServiceException {
        try {
            com.operator.integrations.att.WSTDSTSoap12Stub _stub = new com.operator.integrations.att.WSTDSTSoap12Stub(portAddress, this);
            _stub.setPortName(getWSTDSTSoap12WSDDServiceName());
            return _stub;
        }
        catch (org.apache.axis.AxisFault e) {
            return null;
        }
    }

    public void setWSTDSTSoap12EndpointAddress(java.lang.String address) {
        WSTDSTSoap12_address = address;
    }


    // Use to get a proxy class for WSTDSTSoap
    private java.lang.String WSTDSTSoap_address = "https://emtolvtas/wstdst/wstdst.asmx";

    public java.lang.String getWSTDSTSoapAddress() {
        return WSTDSTSoap_address;
    }

    // The WSDD service name defaults to the port name.
    private java.lang.String WSTDSTSoapWSDDServiceName = "WSTDSTSoap";

    public java.lang.String getWSTDSTSoapWSDDServiceName() {
        return WSTDSTSoapWSDDServiceName;
    }

    public void setWSTDSTSoapWSDDServiceName(java.lang.String name) {
        WSTDSTSoapWSDDServiceName = name;
    }

    public com.operator.integrations.att.WSTDSTSoap getWSTDSTSoap() throws javax.xml.rpc.ServiceException {
       java.net.URL endpoint;
        try {
            endpoint = new java.net.URL(WSTDSTSoap_address);
        }
        catch (java.net.MalformedURLException e) {
            throw new javax.xml.rpc.ServiceException(e);
        }
        return getWSTDSTSoap(endpoint);
    }

    public com.operator.integrations.att.WSTDSTSoap getWSTDSTSoap(java.net.URL portAddress) throws javax.xml.rpc.ServiceException {
        try {
            com.operator.integrations.att.WSTDSTSoapStub _stub = new com.operator.integrations.att.WSTDSTSoapStub(portAddress, this);
            _stub.setPortName(getWSTDSTSoapWSDDServiceName());
            return _stub;
        }
        catch (org.apache.axis.AxisFault e) {
            return null;
        }
    }

    public void setWSTDSTSoapEndpointAddress(java.lang.String address) {
        WSTDSTSoap_address = address;
    }

    /**
     * For the given interface, get the stub implementation.
     * If this service has no port for the given interface,
     * then ServiceException is thrown.
     * This service has multiple ports for a given interface;
     * the proxy implementation returned may be indeterminate.
     */
    public java.rmi.Remote getPort(Class serviceEndpointInterface) throws javax.xml.rpc.ServiceException {
        try {
            if (com.operator.integrations.att.WSTDSTSoap.class.isAssignableFrom(serviceEndpointInterface)) {
                com.operator.integrations.att.WSTDSTSoap12Stub _stub = new com.operator.integrations.att.WSTDSTSoap12Stub(new java.net.URL(WSTDSTSoap12_address), this);
                _stub.setPortName(getWSTDSTSoap12WSDDServiceName());
                return _stub;
            }
            if (com.operator.integrations.att.WSTDSTSoap.class.isAssignableFrom(serviceEndpointInterface)) {
                com.operator.integrations.att.WSTDSTSoapStub _stub = new com.operator.integrations.att.WSTDSTSoapStub(new java.net.URL(WSTDSTSoap_address), this);
                _stub.setPortName(getWSTDSTSoapWSDDServiceName());
                return _stub;
            }
        }
        catch (java.lang.Throwable t) {
            throw new javax.xml.rpc.ServiceException(t);
        }
        throw new javax.xml.rpc.ServiceException("There is no stub implementation for the interface:  " + (serviceEndpointInterface == null ? "null" : serviceEndpointInterface.getName()));
    }

    /**
     * For the given interface, get the stub implementation.
     * If this service has no port for the given interface,
     * then ServiceException is thrown.
     */
    public java.rmi.Remote getPort(javax.xml.namespace.QName portName, Class serviceEndpointInterface) throws javax.xml.rpc.ServiceException {
        if (portName == null) {
            return getPort(serviceEndpointInterface);
        }
        java.lang.String inputPortName = portName.getLocalPart();
        if ("WSTDSTSoap12".equals(inputPortName)) {
            return getWSTDSTSoap12();
        }
        else if ("WSTDSTSoap".equals(inputPortName)) {
            return getWSTDSTSoap();
        }
        else  {
            java.rmi.Remote _stub = getPort(serviceEndpointInterface);
            ((org.apache.axis.client.Stub) _stub).setPortName(portName);
            return _stub;
        }
    }

    public javax.xml.namespace.QName getServiceName() {
        return new javax.xml.namespace.QName("http://tempuri.org/", "WSTDST");
    }

    private java.util.HashSet ports = null;

    public java.util.Iterator getPorts() {
        if (ports == null) {
            ports = new java.util.HashSet();
            ports.add(new javax.xml.namespace.QName("http://tempuri.org/", "WSTDSTSoap12"));
            ports.add(new javax.xml.namespace.QName("http://tempuri.org/", "WSTDSTSoap"));
        }
        return ports.iterator();
    }

    /**
    * Set the endpoint address for the specified port name.
    */
    public void setEndpointAddress(java.lang.String portName, java.lang.String address) throws javax.xml.rpc.ServiceException {
        
if ("WSTDSTSoap12".equals(portName)) {
            setWSTDSTSoap12EndpointAddress(address);
        }
        else 
if ("WSTDSTSoap".equals(portName)) {
            setWSTDSTSoapEndpointAddress(address);
        }
        else 
{ // Unknown Port Name
            throw new javax.xml.rpc.ServiceException(" Cannot set Endpoint Address for Unknown Port" + portName);
        }
    }

    /**
    * Set the endpoint address for the specified port name.
    */
    public void setEndpointAddress(javax.xml.namespace.QName portName, java.lang.String address) throws javax.xml.rpc.ServiceException {
        setEndpointAddress(portName.getLocalPart(), address);
    }

}
