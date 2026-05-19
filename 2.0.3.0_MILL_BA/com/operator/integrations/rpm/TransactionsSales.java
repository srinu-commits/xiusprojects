/**
 * TransactionsSales.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package com.operator.integrations.rpm;

public class TransactionsSales  implements java.io.Serializable {
    private int transactionId;

    private int clientId;

    private int posId;

    private java.util.Calendar transactionDate;

    private java.lang.String productName;

    private java.lang.String carrierName;

    private float amount;

    private float totalCharge;

    private java.lang.String authorization;

    private java.lang.String responseCode;

    private java.lang.String internalResponseMessage;

    private int POSTransactionId;

    private java.lang.String reference1;

    private java.lang.String reference2;

    private java.lang.String reference3;

    private java.lang.String storeName;

    private java.lang.String cashierFirsName;

    private java.lang.String cashierLastName;

    private float clientUtility;

    private int storeId;

    private int productCategoryId;

    public TransactionsSales() {
    }

    public TransactionsSales(
           int transactionId,
           int clientId,
           int posId,
           java.util.Calendar transactionDate,
           java.lang.String productName,
           java.lang.String carrierName,
           float amount,
           float totalCharge,
           java.lang.String authorization,
           java.lang.String responseCode,
           java.lang.String internalResponseMessage,
           int POSTransactionId,
           java.lang.String reference1,
           java.lang.String reference2,
           java.lang.String reference3,
           java.lang.String storeName,
           java.lang.String cashierFirsName,
           java.lang.String cashierLastName,
           float clientUtility,
           int storeId,
           int productCategoryId) {
           this.transactionId = transactionId;
           this.clientId = clientId;
           this.posId = posId;
           this.transactionDate = transactionDate;
           this.productName = productName;
           this.carrierName = carrierName;
           this.amount = amount;
           this.totalCharge = totalCharge;
           this.authorization = authorization;
           this.responseCode = responseCode;
           this.internalResponseMessage = internalResponseMessage;
           this.POSTransactionId = POSTransactionId;
           this.reference1 = reference1;
           this.reference2 = reference2;
           this.reference3 = reference3;
           this.storeName = storeName;
           this.cashierFirsName = cashierFirsName;
           this.cashierLastName = cashierLastName;
           this.clientUtility = clientUtility;
           this.storeId = storeId;
           this.productCategoryId = productCategoryId;
    }


    /**
     * Gets the transactionId value for this TransactionsSales.
     * 
     * @return transactionId
     */
    public int getTransactionId() {
        return transactionId;
    }


    /**
     * Sets the transactionId value for this TransactionsSales.
     * 
     * @param transactionId
     */
    public void setTransactionId(int transactionId) {
        this.transactionId = transactionId;
    }


    /**
     * Gets the clientId value for this TransactionsSales.
     * 
     * @return clientId
     */
    public int getClientId() {
        return clientId;
    }


    /**
     * Sets the clientId value for this TransactionsSales.
     * 
     * @param clientId
     */
    public void setClientId(int clientId) {
        this.clientId = clientId;
    }


    /**
     * Gets the posId value for this TransactionsSales.
     * 
     * @return posId
     */
    public int getPosId() {
        return posId;
    }


    /**
     * Sets the posId value for this TransactionsSales.
     * 
     * @param posId
     */
    public void setPosId(int posId) {
        this.posId = posId;
    }


    /**
     * Gets the transactionDate value for this TransactionsSales.
     * 
     * @return transactionDate
     */
    public java.util.Calendar getTransactionDate() {
        return transactionDate;
    }


    /**
     * Sets the transactionDate value for this TransactionsSales.
     * 
     * @param transactionDate
     */
    public void setTransactionDate(java.util.Calendar transactionDate) {
        this.transactionDate = transactionDate;
    }


    /**
     * Gets the productName value for this TransactionsSales.
     * 
     * @return productName
     */
    public java.lang.String getProductName() {
        return productName;
    }


    /**
     * Sets the productName value for this TransactionsSales.
     * 
     * @param productName
     */
    public void setProductName(java.lang.String productName) {
        this.productName = productName;
    }


    /**
     * Gets the carrierName value for this TransactionsSales.
     * 
     * @return carrierName
     */
    public java.lang.String getCarrierName() {
        return carrierName;
    }


    /**
     * Sets the carrierName value for this TransactionsSales.
     * 
     * @param carrierName
     */
    public void setCarrierName(java.lang.String carrierName) {
        this.carrierName = carrierName;
    }


    /**
     * Gets the amount value for this TransactionsSales.
     * 
     * @return amount
     */
    public float getAmount() {
        return amount;
    }


    /**
     * Sets the amount value for this TransactionsSales.
     * 
     * @param amount
     */
    public void setAmount(float amount) {
        this.amount = amount;
    }


    /**
     * Gets the totalCharge value for this TransactionsSales.
     * 
     * @return totalCharge
     */
    public float getTotalCharge() {
        return totalCharge;
    }


    /**
     * Sets the totalCharge value for this TransactionsSales.
     * 
     * @param totalCharge
     */
    public void setTotalCharge(float totalCharge) {
        this.totalCharge = totalCharge;
    }


    /**
     * Gets the authorization value for this TransactionsSales.
     * 
     * @return authorization
     */
    public java.lang.String getAuthorization() {
        return authorization;
    }


    /**
     * Sets the authorization value for this TransactionsSales.
     * 
     * @param authorization
     */
    public void setAuthorization(java.lang.String authorization) {
        this.authorization = authorization;
    }


    /**
     * Gets the responseCode value for this TransactionsSales.
     * 
     * @return responseCode
     */
    public java.lang.String getResponseCode() {
        return responseCode;
    }


    /**
     * Sets the responseCode value for this TransactionsSales.
     * 
     * @param responseCode
     */
    public void setResponseCode(java.lang.String responseCode) {
        this.responseCode = responseCode;
    }


    /**
     * Gets the internalResponseMessage value for this TransactionsSales.
     * 
     * @return internalResponseMessage
     */
    public java.lang.String getInternalResponseMessage() {
        return internalResponseMessage;
    }


    /**
     * Sets the internalResponseMessage value for this TransactionsSales.
     * 
     * @param internalResponseMessage
     */
    public void setInternalResponseMessage(java.lang.String internalResponseMessage) {
        this.internalResponseMessage = internalResponseMessage;
    }


    /**
     * Gets the POSTransactionId value for this TransactionsSales.
     * 
     * @return POSTransactionId
     */
    public int getPOSTransactionId() {
        return POSTransactionId;
    }


    /**
     * Sets the POSTransactionId value for this TransactionsSales.
     * 
     * @param POSTransactionId
     */
    public void setPOSTransactionId(int POSTransactionId) {
        this.POSTransactionId = POSTransactionId;
    }


    /**
     * Gets the reference1 value for this TransactionsSales.
     * 
     * @return reference1
     */
    public java.lang.String getReference1() {
        return reference1;
    }


    /**
     * Sets the reference1 value for this TransactionsSales.
     * 
     * @param reference1
     */
    public void setReference1(java.lang.String reference1) {
        this.reference1 = reference1;
    }


    /**
     * Gets the reference2 value for this TransactionsSales.
     * 
     * @return reference2
     */
    public java.lang.String getReference2() {
        return reference2;
    }


    /**
     * Sets the reference2 value for this TransactionsSales.
     * 
     * @param reference2
     */
    public void setReference2(java.lang.String reference2) {
        this.reference2 = reference2;
    }


    /**
     * Gets the reference3 value for this TransactionsSales.
     * 
     * @return reference3
     */
    public java.lang.String getReference3() {
        return reference3;
    }


    /**
     * Sets the reference3 value for this TransactionsSales.
     * 
     * @param reference3
     */
    public void setReference3(java.lang.String reference3) {
        this.reference3 = reference3;
    }


    /**
     * Gets the storeName value for this TransactionsSales.
     * 
     * @return storeName
     */
    public java.lang.String getStoreName() {
        return storeName;
    }


    /**
     * Sets the storeName value for this TransactionsSales.
     * 
     * @param storeName
     */
    public void setStoreName(java.lang.String storeName) {
        this.storeName = storeName;
    }


    /**
     * Gets the cashierFirsName value for this TransactionsSales.
     * 
     * @return cashierFirsName
     */
    public java.lang.String getCashierFirsName() {
        return cashierFirsName;
    }


    /**
     * Sets the cashierFirsName value for this TransactionsSales.
     * 
     * @param cashierFirsName
     */
    public void setCashierFirsName(java.lang.String cashierFirsName) {
        this.cashierFirsName = cashierFirsName;
    }


    /**
     * Gets the cashierLastName value for this TransactionsSales.
     * 
     * @return cashierLastName
     */
    public java.lang.String getCashierLastName() {
        return cashierLastName;
    }


    /**
     * Sets the cashierLastName value for this TransactionsSales.
     * 
     * @param cashierLastName
     */
    public void setCashierLastName(java.lang.String cashierLastName) {
        this.cashierLastName = cashierLastName;
    }


    /**
     * Gets the clientUtility value for this TransactionsSales.
     * 
     * @return clientUtility
     */
    public float getClientUtility() {
        return clientUtility;
    }


    /**
     * Sets the clientUtility value for this TransactionsSales.
     * 
     * @param clientUtility
     */
    public void setClientUtility(float clientUtility) {
        this.clientUtility = clientUtility;
    }


    /**
     * Gets the storeId value for this TransactionsSales.
     * 
     * @return storeId
     */
    public int getStoreId() {
        return storeId;
    }


    /**
     * Sets the storeId value for this TransactionsSales.
     * 
     * @param storeId
     */
    public void setStoreId(int storeId) {
        this.storeId = storeId;
    }


    /**
     * Gets the productCategoryId value for this TransactionsSales.
     * 
     * @return productCategoryId
     */
    public int getProductCategoryId() {
        return productCategoryId;
    }


    /**
     * Sets the productCategoryId value for this TransactionsSales.
     * 
     * @param productCategoryId
     */
    public void setProductCategoryId(int productCategoryId) {
        this.productCategoryId = productCategoryId;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof TransactionsSales)) return false;
        TransactionsSales other = (TransactionsSales) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            this.transactionId == other.getTransactionId() &&
            this.clientId == other.getClientId() &&
            this.posId == other.getPosId() &&
            ((this.transactionDate==null && other.getTransactionDate()==null) || 
             (this.transactionDate!=null &&
              this.transactionDate.equals(other.getTransactionDate()))) &&
            ((this.productName==null && other.getProductName()==null) || 
             (this.productName!=null &&
              this.productName.equals(other.getProductName()))) &&
            ((this.carrierName==null && other.getCarrierName()==null) || 
             (this.carrierName!=null &&
              this.carrierName.equals(other.getCarrierName()))) &&
            this.amount == other.getAmount() &&
            this.totalCharge == other.getTotalCharge() &&
            ((this.authorization==null && other.getAuthorization()==null) || 
             (this.authorization!=null &&
              this.authorization.equals(other.getAuthorization()))) &&
            ((this.responseCode==null && other.getResponseCode()==null) || 
             (this.responseCode!=null &&
              this.responseCode.equals(other.getResponseCode()))) &&
            ((this.internalResponseMessage==null && other.getInternalResponseMessage()==null) || 
             (this.internalResponseMessage!=null &&
              this.internalResponseMessage.equals(other.getInternalResponseMessage()))) &&
            this.POSTransactionId == other.getPOSTransactionId() &&
            ((this.reference1==null && other.getReference1()==null) || 
             (this.reference1!=null &&
              this.reference1.equals(other.getReference1()))) &&
            ((this.reference2==null && other.getReference2()==null) || 
             (this.reference2!=null &&
              this.reference2.equals(other.getReference2()))) &&
            ((this.reference3==null && other.getReference3()==null) || 
             (this.reference3!=null &&
              this.reference3.equals(other.getReference3()))) &&
            ((this.storeName==null && other.getStoreName()==null) || 
             (this.storeName!=null &&
              this.storeName.equals(other.getStoreName()))) &&
            ((this.cashierFirsName==null && other.getCashierFirsName()==null) || 
             (this.cashierFirsName!=null &&
              this.cashierFirsName.equals(other.getCashierFirsName()))) &&
            ((this.cashierLastName==null && other.getCashierLastName()==null) || 
             (this.cashierLastName!=null &&
              this.cashierLastName.equals(other.getCashierLastName()))) &&
            this.clientUtility == other.getClientUtility() &&
            this.storeId == other.getStoreId() &&
            this.productCategoryId == other.getProductCategoryId();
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
        _hashCode += getTransactionId();
        _hashCode += getClientId();
        _hashCode += getPosId();
        if (getTransactionDate() != null) {
            _hashCode += getTransactionDate().hashCode();
        }
        if (getProductName() != null) {
            _hashCode += getProductName().hashCode();
        }
        if (getCarrierName() != null) {
            _hashCode += getCarrierName().hashCode();
        }
        _hashCode += new Float(getAmount()).hashCode();
        _hashCode += new Float(getTotalCharge()).hashCode();
        if (getAuthorization() != null) {
            _hashCode += getAuthorization().hashCode();
        }
        if (getResponseCode() != null) {
            _hashCode += getResponseCode().hashCode();
        }
        if (getInternalResponseMessage() != null) {
            _hashCode += getInternalResponseMessage().hashCode();
        }
        _hashCode += getPOSTransactionId();
        if (getReference1() != null) {
            _hashCode += getReference1().hashCode();
        }
        if (getReference2() != null) {
            _hashCode += getReference2().hashCode();
        }
        if (getReference3() != null) {
            _hashCode += getReference3().hashCode();
        }
        if (getStoreName() != null) {
            _hashCode += getStoreName().hashCode();
        }
        if (getCashierFirsName() != null) {
            _hashCode += getCashierFirsName().hashCode();
        }
        if (getCashierLastName() != null) {
            _hashCode += getCashierLastName().hashCode();
        }
        _hashCode += new Float(getClientUtility()).hashCode();
        _hashCode += getStoreId();
        _hashCode += getProductCategoryId();
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(TransactionsSales.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://productsandServices.com/", "TransactionsSales"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("transactionId");
        elemField.setXmlName(new javax.xml.namespace.QName("http://productsandServices.com/", "TransactionId"));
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
        elemField.setFieldName("posId");
        elemField.setXmlName(new javax.xml.namespace.QName("http://productsandServices.com/", "PosId"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("transactionDate");
        elemField.setXmlName(new javax.xml.namespace.QName("http://productsandServices.com/", "TransactionDate"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "dateTime"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("productName");
        elemField.setXmlName(new javax.xml.namespace.QName("http://productsandServices.com/", "ProductName"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("carrierName");
        elemField.setXmlName(new javax.xml.namespace.QName("http://productsandServices.com/", "CarrierName"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("amount");
        elemField.setXmlName(new javax.xml.namespace.QName("http://productsandServices.com/", "Amount"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "float"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("totalCharge");
        elemField.setXmlName(new javax.xml.namespace.QName("http://productsandServices.com/", "TotalCharge"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "float"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("authorization");
        elemField.setXmlName(new javax.xml.namespace.QName("http://productsandServices.com/", "Authorization"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("responseCode");
        elemField.setXmlName(new javax.xml.namespace.QName("http://productsandServices.com/", "ResponseCode"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("internalResponseMessage");
        elemField.setXmlName(new javax.xml.namespace.QName("http://productsandServices.com/", "InternalResponseMessage"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("POSTransactionId");
        elemField.setXmlName(new javax.xml.namespace.QName("http://productsandServices.com/", "POSTransactionId"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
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
        elemField.setFieldName("storeName");
        elemField.setXmlName(new javax.xml.namespace.QName("http://productsandServices.com/", "StoreName"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("cashierFirsName");
        elemField.setXmlName(new javax.xml.namespace.QName("http://productsandServices.com/", "CashierFirsName"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("cashierLastName");
        elemField.setXmlName(new javax.xml.namespace.QName("http://productsandServices.com/", "CashierLastName"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("clientUtility");
        elemField.setXmlName(new javax.xml.namespace.QName("http://productsandServices.com/", "ClientUtility"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "float"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("storeId");
        elemField.setXmlName(new javax.xml.namespace.QName("http://productsandServices.com/", "StoreId"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("productCategoryId");
        elemField.setXmlName(new javax.xml.namespace.QName("http://productsandServices.com/", "ProductCategoryId"));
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
