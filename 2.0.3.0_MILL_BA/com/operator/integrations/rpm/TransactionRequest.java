/**
 * TransactionRequest.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package com.operator.integrations.rpm;

public class TransactionRequest  implements java.io.Serializable {
    private int productId;

    private int clientId;

    private int storeId;

    private int posId;

    private java.lang.String clerkCode;

    private double amount;

    private java.lang.String reference1;

    private java.lang.String reference2;

    private java.lang.String reference3;

    private int posTransactionId;

    public TransactionRequest() {
    }

    public TransactionRequest(
           int productId,
           int clientId,
           int storeId,
           int posId,
           java.lang.String clerkCode,
           double amount,
           java.lang.String reference1,
           java.lang.String reference2,
           java.lang.String reference3,
           int posTransactionId) {
           this.productId = productId;
           this.clientId = clientId;
           this.storeId = storeId;
           this.posId = posId;
           this.clerkCode = clerkCode;
           this.amount = amount;
           this.reference1 = reference1;
           this.reference2 = reference2;
           this.reference3 = reference3;
           this.posTransactionId = posTransactionId;
    }


    /**
     * Gets the productId value for this TransactionRequest.
     * 
     * @return productId
     */
    public int getProductId() {
        return productId;
    }


    /**
     * Sets the productId value for this TransactionRequest.
     * 
     * @param productId
     */
    public void setProductId(int productId) {
        this.productId = productId;
    }


    /**
     * Gets the clientId value for this TransactionRequest.
     * 
     * @return clientId
     */
    public int getClientId() {
        return clientId;
    }


    /**
     * Sets the clientId value for this TransactionRequest.
     * 
     * @param clientId
     */
    public void setClientId(int clientId) {
        this.clientId = clientId;
    }


    /**
     * Gets the storeId value for this TransactionRequest.
     * 
     * @return storeId
     */
    public int getStoreId() {
        return storeId;
    }


    /**
     * Sets the storeId value for this TransactionRequest.
     * 
     * @param storeId
     */
    public void setStoreId(int storeId) {
        this.storeId = storeId;
    }


    /**
     * Gets the posId value for this TransactionRequest.
     * 
     * @return posId
     */
    public int getPosId() {
        return posId;
    }


    /**
     * Sets the posId value for this TransactionRequest.
     * 
     * @param posId
     */
    public void setPosId(int posId) {
        this.posId = posId;
    }


    /**
     * Gets the clerkCode value for this TransactionRequest.
     * 
     * @return clerkCode
     */
    public java.lang.String getClerkCode() {
        return clerkCode;
    }


    /**
     * Sets the clerkCode value for this TransactionRequest.
     * 
     * @param clerkCode
     */
    public void setClerkCode(java.lang.String clerkCode) {
        this.clerkCode = clerkCode;
    }


    /**
     * Gets the amount value for this TransactionRequest.
     * 
     * @return amount
     */
    public double getAmount() {
        return amount;
    }


    /**
     * Sets the amount value for this TransactionRequest.
     * 
     * @param amount
     */
    public void setAmount(double amount) {
        this.amount = amount;
    }


    /**
     * Gets the reference1 value for this TransactionRequest.
     * 
     * @return reference1
     */
    public java.lang.String getReference1() {
        return reference1;
    }


    /**
     * Sets the reference1 value for this TransactionRequest.
     * 
     * @param reference1
     */
    public void setReference1(java.lang.String reference1) {
        this.reference1 = reference1;
    }


    /**
     * Gets the reference2 value for this TransactionRequest.
     * 
     * @return reference2
     */
    public java.lang.String getReference2() {
        return reference2;
    }


    /**
     * Sets the reference2 value for this TransactionRequest.
     * 
     * @param reference2
     */
    public void setReference2(java.lang.String reference2) {
        this.reference2 = reference2;
    }


    /**
     * Gets the reference3 value for this TransactionRequest.
     * 
     * @return reference3
     */
    public java.lang.String getReference3() {
        return reference3;
    }


    /**
     * Sets the reference3 value for this TransactionRequest.
     * 
     * @param reference3
     */
    public void setReference3(java.lang.String reference3) {
        this.reference3 = reference3;
    }


    /**
     * Gets the posTransactionId value for this TransactionRequest.
     * 
     * @return posTransactionId
     */
    public int getPosTransactionId() {
        return posTransactionId;
    }


    /**
     * Sets the posTransactionId value for this TransactionRequest.
     * 
     * @param posTransactionId
     */
    public void setPosTransactionId(int posTransactionId) {
        this.posTransactionId = posTransactionId;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof TransactionRequest)) return false;
        TransactionRequest other = (TransactionRequest) obj;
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
            this.amount == other.getAmount() &&
            ((this.reference1==null && other.getReference1()==null) || 
             (this.reference1!=null &&
              this.reference1.equals(other.getReference1()))) &&
            ((this.reference2==null && other.getReference2()==null) || 
             (this.reference2!=null &&
              this.reference2.equals(other.getReference2()))) &&
            ((this.reference3==null && other.getReference3()==null) || 
             (this.reference3!=null &&
              this.reference3.equals(other.getReference3()))) &&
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
        _hashCode += new Double(getAmount()).hashCode();
        if (getReference1() != null) {
            _hashCode += getReference1().hashCode();
        }
        if (getReference2() != null) {
            _hashCode += getReference2().hashCode();
        }
        if (getReference3() != null) {
            _hashCode += getReference3().hashCode();
        }
        _hashCode += getPosTransactionId();
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(TransactionRequest.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://productsandServices.com/", "TransactionRequest"));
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
        elemField.setFieldName("amount");
        elemField.setXmlName(new javax.xml.namespace.QName("http://productsandServices.com/", "Amount"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "double"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("reference1");
        elemField.setXmlName(new javax.xml.namespace.QName("http://productsandServices.com/", "Reference1"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("reference2");
        elemField.setXmlName(new javax.xml.namespace.QName("http://productsandServices.com/", "Reference2"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("reference3");
        elemField.setXmlName(new javax.xml.namespace.QName("http://productsandServices.com/", "Reference3"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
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
