/**
 * SMS_Suscriber.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package com.operator.integrations.rpm;

public class SMS_Suscriber  implements java.io.Serializable {
    private long suscriberId;

    private java.lang.String susciberPhone;

    private int messageStatus;

    private java.lang.String responseCode;

    private java.lang.String responseMessage;

    public SMS_Suscriber() {
    }

    public SMS_Suscriber(
           long suscriberId,
           java.lang.String susciberPhone,
           int messageStatus,
           java.lang.String responseCode,
           java.lang.String responseMessage) {
           this.suscriberId = suscriberId;
           this.susciberPhone = susciberPhone;
           this.messageStatus = messageStatus;
           this.responseCode = responseCode;
           this.responseMessage = responseMessage;
    }


    /**
     * Gets the suscriberId value for this SMS_Suscriber.
     * 
     * @return suscriberId
     */
    public long getSuscriberId() {
        return suscriberId;
    }


    /**
     * Sets the suscriberId value for this SMS_Suscriber.
     * 
     * @param suscriberId
     */
    public void setSuscriberId(long suscriberId) {
        this.suscriberId = suscriberId;
    }


    /**
     * Gets the susciberPhone value for this SMS_Suscriber.
     * 
     * @return susciberPhone
     */
    public java.lang.String getSusciberPhone() {
        return susciberPhone;
    }


    /**
     * Sets the susciberPhone value for this SMS_Suscriber.
     * 
     * @param susciberPhone
     */
    public void setSusciberPhone(java.lang.String susciberPhone) {
        this.susciberPhone = susciberPhone;
    }


    /**
     * Gets the messageStatus value for this SMS_Suscriber.
     * 
     * @return messageStatus
     */
    public int getMessageStatus() {
        return messageStatus;
    }


    /**
     * Sets the messageStatus value for this SMS_Suscriber.
     * 
     * @param messageStatus
     */
    public void setMessageStatus(int messageStatus) {
        this.messageStatus = messageStatus;
    }


    /**
     * Gets the responseCode value for this SMS_Suscriber.
     * 
     * @return responseCode
     */
    public java.lang.String getResponseCode() {
        return responseCode;
    }


    /**
     * Sets the responseCode value for this SMS_Suscriber.
     * 
     * @param responseCode
     */
    public void setResponseCode(java.lang.String responseCode) {
        this.responseCode = responseCode;
    }


    /**
     * Gets the responseMessage value for this SMS_Suscriber.
     * 
     * @return responseMessage
     */
    public java.lang.String getResponseMessage() {
        return responseMessage;
    }


    /**
     * Sets the responseMessage value for this SMS_Suscriber.
     * 
     * @param responseMessage
     */
    public void setResponseMessage(java.lang.String responseMessage) {
        this.responseMessage = responseMessage;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof SMS_Suscriber)) return false;
        SMS_Suscriber other = (SMS_Suscriber) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            this.suscriberId == other.getSuscriberId() &&
            ((this.susciberPhone==null && other.getSusciberPhone()==null) || 
             (this.susciberPhone!=null &&
              this.susciberPhone.equals(other.getSusciberPhone()))) &&
            this.messageStatus == other.getMessageStatus() &&
            ((this.responseCode==null && other.getResponseCode()==null) || 
             (this.responseCode!=null &&
              this.responseCode.equals(other.getResponseCode()))) &&
            ((this.responseMessage==null && other.getResponseMessage()==null) || 
             (this.responseMessage!=null &&
              this.responseMessage.equals(other.getResponseMessage())));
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
        _hashCode += new Long(getSuscriberId()).hashCode();
        if (getSusciberPhone() != null) {
            _hashCode += getSusciberPhone().hashCode();
        }
        _hashCode += getMessageStatus();
        if (getResponseCode() != null) {
            _hashCode += getResponseCode().hashCode();
        }
        if (getResponseMessage() != null) {
            _hashCode += getResponseMessage().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(SMS_Suscriber.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://productsandServices.com/", "SMS_Suscriber"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("suscriberId");
        elemField.setXmlName(new javax.xml.namespace.QName("http://productsandServices.com/", "SuscriberId"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "long"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("susciberPhone");
        elemField.setXmlName(new javax.xml.namespace.QName("http://productsandServices.com/", "SusciberPhone"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("messageStatus");
        elemField.setXmlName(new javax.xml.namespace.QName("http://productsandServices.com/", "MessageStatus"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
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
        elemField.setFieldName("responseMessage");
        elemField.setXmlName(new javax.xml.namespace.QName("http://productsandServices.com/", "ResponseMessage"));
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
