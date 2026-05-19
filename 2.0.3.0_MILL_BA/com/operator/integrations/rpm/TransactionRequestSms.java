/**
 * TransactionRequestSms.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package com.operator.integrations.rpm;

public class TransactionRequestSms  implements java.io.Serializable {
    private int productId;

    private int clientId;

    private int storeId;

    private int posId;

    private java.lang.String clerkCode;

    private java.lang.String message;

    private java.lang.String[] lstPhones;

    private int posTransactionId;

    public TransactionRequestSms() {
    }

    public TransactionRequestSms(
           int productId,
           int clientId,
           int storeId,
           int posId,
           java.lang.String clerkCode,
           java.lang.String message,
           java.lang.String[] lstPhones,
           int posTransactionId) {
           this.productId = productId;
           this.clientId = clientId;
           this.storeId = storeId;
           this.posId = posId;
           this.clerkCode = clerkCode;
           this.message = message;
           this.lstPhones = lstPhones;
           this.posTransactionId = posTransactionId;
    }


    /**
     * Gets the productId value for this TransactionRequestSms.
     * 
     * @return productId
     */
    public int getProductId() {
        return productId;
    }


    /**
     * Sets the productId value for this TransactionRequestSms.
     * 
     * @param productId
     */
    public void setProductId(int productId) {
        this.productId = productId;
    }


    /**
     * Gets the clientId value for this TransactionRequestSms.
     * 
     * @return clientId
     */
    public int getClientId() {
        return clientId;
    }


    /**
     * Sets the clientId value for this TransactionRequestSms.
     * 
     * @param clientId
     */
    public void setClientId(int clientId) {
        this.clientId = clientId;
    }


    /**
     * Gets the storeId value for this TransactionRequestSms.
     * 
     * @return storeId
     */
    public int getStoreId() {
        return storeId;
    }


    /**
     * Sets the storeId value for this TransactionRequestSms.
     * 
     * @param storeId
     */
    public void setStoreId(int storeId) {
        this.storeId = storeId;
    }


    /**
     * Gets the posId value for this TransactionRequestSms.
     * 
     * @return posId
     */
    public int getPosId() {
        return posId;
    }


    /**
     * Sets the posId value for this TransactionRequestSms.
     * 
     * @param posId
     */
    public void setPosId(int posId) {
        this.posId = posId;
    }


    /**
     * Gets the clerkCode value for this TransactionRequestSms.
     * 
     * @return clerkCode
     */
    public java.lang.String getClerkCode() {
        return clerkCode;
    }


    /**
     * Sets the clerkCode value for this TransactionRequestSms.
     * 
     * @param clerkCode
     */
    public void setClerkCode(java.lang.String clerkCode) {
        this.clerkCode = clerkCode;
    }


    /**
     * Gets the message value for this TransactionRequestSms.
     * 
     * @return message
     */
    public java.lang.String getMessage() {
        return message;
    }


    /**
     * Sets the message value for this TransactionRequestSms.
     * 
     * @param message
     */
    public void setMessage(java.lang.String message) {
        this.message = message;
    }


    /**
     * Gets the lstPhones value for this TransactionRequestSms.
     * 
     * @return lstPhones
     */
    public java.lang.String[] getLstPhones() {
        return lstPhones;
    }


    /**
     * Sets the lstPhones value for this TransactionRequestSms.
     * 
     * @param lstPhones
     */
    public void setLstPhones(java.lang.String[] lstPhones) {
        this.lstPhones = lstPhones;
    }


    /**
     * Gets the posTransactionId value for this TransactionRequestSms.
     * 
     * @return posTransactionId
     */
    public int getPosTransactionId() {
        return posTransactionId;
    }


    /**
     * Sets the posTransactionId value for this TransactionRequestSms.
     * 
     * @param posTransactionId
     */
    public void setPosTransactionId(int posTransactionId) {
        this.posTransactionId = posTransactionId;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof TransactionRequestSms)) return false;
        TransactionRequestSms other = (TransactionRequestSms) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            this.productId == other.getProductId() &&
            this.clientId == other.getClientId() &&
            this.storeId == other.getStoreId() &&
            this.posId == other.getPosId() &&
            ((this.clerkCode==null && other.getClerkCode()==null) || 
             (this.clerkCode!=null &&
              this.clerkCode.equals(other.getClerkCode()))) &&
            ((this.message==null && other.getMessage()==null) || 
             (this.message!=null &&
              this.message.equals(other.getMessage()))) &&
            ((this.lstPhones==null && other.getLstPhones()==null) || 
             (this.lstPhones!=null &&
              java.util.Arrays.equals(this.lstPhones, other.getLstPhones()))) &&
            this.posTransactionId == other.getPosTransactionId();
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
        _hashCode += getProductId();
        _hashCode += getClientId();
        _hashCode += getStoreId();
        _hashCode += getPosId();
        if (getClerkCode() != null) {
            _hashCode += getClerkCode().hashCode();
        }
        if (getMessage() != null) {
            _hashCode += getMessage().hashCode();
        }
        if (getLstPhones() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getLstPhones());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getLstPhones(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        _hashCode += getPosTransactionId();
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(TransactionRequestSms.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://productsandServices.com/", "TransactionRequestSms"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("productId");
        elemField.setXmlName(new javax.xml.namespace.QName("http://productsandServices.com/", "ProductId"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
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
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("message");
        elemField.setXmlName(new javax.xml.namespace.QName("http://productsandServices.com/", "Message"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("lstPhones");
        elemField.setXmlName(new javax.xml.namespace.QName("http://productsandServices.com/", "LstPhones"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://productsandServices.com/", "string"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("posTransactionId");
        elemField.setXmlName(new javax.xml.namespace.QName("http://productsandServices.com/", "PosTransactionId"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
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
