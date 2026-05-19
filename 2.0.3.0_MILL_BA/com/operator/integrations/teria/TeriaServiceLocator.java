/**
 * TeriaServiceLocator.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package com.operator.integrations.teria;

public class TeriaServiceLocator extends org.apache.axis.client.Service implements com.operator.integrations.teria.TeriaService {

    public TeriaServiceLocator() {
    }


    public TeriaServiceLocator(org.apache.axis.EngineConfiguration config) {
        super(config);
    }

    public TeriaServiceLocator(java.lang.String wsdlLoc, javax.xml.namespace.QName sName) throws javax.xml.rpc.ServiceException {
        super(wsdlLoc, sName);
    }

    // Use to get a proxy class for teriaPort
    private java.lang.String teriaPort_address = "http://wsdev.teria.mx:8080/WSTERIA/teria";

    public java.lang.String getteriaPortAddress() {
        return teriaPort_address;
    }

    // The WSDD service name defaults to the port name.
    private java.lang.String teriaPortWSDDServiceName = "teriaPort";

    public java.lang.String getteriaPortWSDDServiceName() {
        return teriaPortWSDDServiceName;
    }

    public void setteriaPortWSDDServiceName(java.lang.String name) {
        teriaPortWSDDServiceName = name;
    }

    public com.operator.integrations.teria.Teria getteriaPort() throws javax.xml.rpc.ServiceException {
       java.net.URL endpoint;
        try {
            endpoint = new java.net.URL(teriaPort_address);
        }
        catch (java.net.MalformedURLException e) {
            throw new javax.xml.rpc.ServiceException(e);
        }
        return getteriaPort(endpoint);
    }

    public com.operator.integrations.teria.Teria getteriaPort(java.net.URL portAddress) throws javax.xml.rpc.ServiceException {
        try {
            com.operator.integrations.teria.TeriaPortBindingStub _stub = new com.operator.integrations.teria.TeriaPortBindingStub(portAddress, this);
            _stub.setPortName(getteriaPortWSDDServiceName());
            return _stub;
        }
        catch (org.apache.axis.AxisFault e) {
            return null;
        }
    }

    public void setteriaPortEndpointAddress(java.lang.String address) {
        teriaPort_address = address;
    }

    /**
     * For the given interface, get the stub implementation.
     * If this service has no port for the given interface,
     * then ServiceException is thrown.
     */
    public java.rmi.Remote getPort(Class serviceEndpointInterface) throws javax.xml.rpc.ServiceException {
        try {
            if (com.operator.integrations.teria.Teria.class.isAssignableFrom(serviceEndpointInterface)) {
                com.operator.integrations.teria.TeriaPortBindingStub _stub = new com.operator.integrations.teria.TeriaPortBindingStub(new java.net.URL(teriaPort_address), this);
                _stub.setPortName(getteriaPortWSDDServiceName());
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
        if ("teriaPort".equals(inputPortName)) {
            return getteriaPort();
        }
        else  {
            java.rmi.Remote _stub = getPort(serviceEndpointInterface);
            ((org.apache.axis.client.Stub) _stub).setPortName(portName);
            return _stub;
        }
    }

    public javax.xml.namespace.QName getServiceName() {
        return new javax.xml.namespace.QName("http://webservices/", "teriaService");
    }

    private java.util.HashSet ports = null;

    public java.util.Iterator getPorts() {
        if (ports == null) {
            ports = new java.util.HashSet();
            ports.add(new javax.xml.namespace.QName("http://webservices/", "teriaPort"));
        }
        return ports.iterator();
    }

    /**
    * Set the endpoint address for the specified port name.
    */
    public void setEndpointAddress(java.lang.String portName, java.lang.String address) throws javax.xml.rpc.ServiceException {
        
if ("teriaPort".equals(portName)) {
            setteriaPortEndpointAddress(address);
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
