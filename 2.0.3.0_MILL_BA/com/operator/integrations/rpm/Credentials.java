/**
 * Credentials.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package com.operator.integrations.rpm;

public class Credentials  implements java.io.Serializable {
    private int clientId;

    private int storeId;

    private int posId;

    private java.lang.String clerkCode;

    public Credentials() {
    }

    public Credentials(
           int clientId,
           int storeId,
           int posId,
           java.lang.String clerkCode) {
           this.clientId = clientId;
           this.storeId = storeId;
           this.posId = posId;
           this.clerkCode = clerkCode;
    }


    /**
     * Gets the clientId value for this Credentials.
     * 
     * @return clientId
     */
    public int getClientId() {
        return clientId;
    }


    /**
     * Sets the clientId value for this Credentials.
     * 
     * @param clientId
     */
    public void setClientId(int clientId) {
        this.clientId = clientId;
    }


    /**
     * Gets the storeId value for this Credentials.
     * 
     * @return storeId
     */
    public int getStoreId() {
        return storeId;
    }


    /**
     * Sets the storeId value for this Credentials.
     * 
     * @param storeId
     */
    public void setStoreId(int storeId) {
        this.storeId = storeId;
    }


    /**
     * Gets the posId value for this Credentials.
     * 
     * @return posId
     */
    public int getPosId() {
        return posId;
    }


    /**
     * Sets the posId value for this Credentials.
     * 
     * @param posId
     */
    public void setPosId(int posId) {
        this.posId = posId;
    }


    /**
     * Gets the clerkCode value for this Credentials.
     * 
     * @return clerkCode
     */
    public java.lang.String getClerkCode() {
        return clerkCode;
    }


    /**
     * Sets the clerkCode value for this Credentials.
     * 
     * @param clerkCode
     */
    public void setClerkCode(java.lang.String clerkCode) {
        this.clerkCode = clerkCode;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof Credentials)) return false;
        Credentials other = (Credentials) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            this.clientId == other.getClientId() &&
            this.storeId == other.getStoreId() &&
            this.posId == other.getPosId() &&
            ((this.clerkCode==null && other.getClerkCode()==null) || 
             (this.clerkCode!=null &&
              this.clerkCode.equals(other.getClerkCode())));
        __equalsCalc = null;
        return _equals;
    }

    private boolean __hashCodeCalc = false;
    public synchronized int hashCode() {
        if (__hashCodeCalc) {
            return 0;
        }
        __hashCodeCalc = true;
        int _hashCode = 1;
        _hashCode += getClientId();
        _hashCode += getStoreId();
        _hashCode += getPosId();
        if (getClerkCode() != null) {
            _hashCode += getClerkCode().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(Credentials.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://productsandServices.com/", "Credentials"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("clientId");
        elemField.setXmlName(new javax.xml.namespace.QName("http://productsandServices.com/", "ClientId"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("storeId");
        elemField.setXmlName(new javax.xml.namespace.QName("http://productsandServices.com/", "StoreId"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("posId");
        elemField.setXmlName(new javax.xml.namespace.QName("http://productsandServices.com/", "PosId"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("clerkCode");
        elemField.setXmlName(new javax.xml.namespace.QName("http://productsandServices.com/", "ClerkCode"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
    }

    /**
     * Return type metadata object
     */
    public static org.apache.axis.description.TypeDesc getTypeDesc() {
        return typeDesc;
    }

    /**
     * Get Custom Serializer
     */
    public static org.apache.axis.encoding.Serializer getSerializer(
           java.lang.String mechType, 
           java.lang.Class _javaType,  
           javax.xml.namespace.QName _xmlType) {
        return 
          new  org.apache.axis.encoding.ser.BeanSerializer(
            _javaType, _xmlType, typeDesc);
    }

    /**
     * Get Custom Deserializer
     */
    public static org.apache.axis.encoding.Deserializer getDeserializer(
           java.lang.String mechType, 
           java.lang.Class _javaType,  
           javax.xml.namespace.QName _xmlType) {
        return 
          new  org.apache.axis.encoding.ser.BeanDeserializer(
            _javaType, _xmlType, typeDesc);
    }

}
