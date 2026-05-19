/**
 * SMS_SendResponse.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package com.operator.integrations.rpm;

public class SMS_SendResponse  implements java.io.Serializable {
    private java.lang.String responseCode;

    private java.lang.String responseMessage;

    private com.operator.integrations.rpm.Suscriberinfo[] smsSuscribers;

    public SMS_SendResponse() {
    }

    public SMS_SendResponse(
           java.lang.String responseCode,
           java.lang.String responseMessage,
           com.operator.integrations.rpm.Suscriberinfo[] smsSuscribers) {
           this.responseCode = responseCode;
           this.responseMessage = responseMessage;
           this.smsSuscribers = smsSuscribers;
    }


    /**
     * Gets the responseCode value for this SMS_SendResponse.
     * 
     * @return responseCode
     */
    public java.lang.String getResponseCode() {
        return responseCode;
    }


    /**
     * Sets the responseCode value for this SMS_SendResponse.
     * 
     * @param responseCode
     */
    public void setResponseCode(java.lang.String responseCode) {
        this.responseCode = responseCode;
    }


    /**
     * Gets the responseMessage value for this SMS_SendResponse.
     * 
     * @return responseMessage
     */
    public java.lang.String getResponseMessage() {
        return responseMessage;
    }


    /**
     * Sets the responseMessage value for this SMS_SendResponse.
     * 
     * @param responseMessage
     */
    public void setResponseMessage(java.lang.String responseMessage) {
        this.responseMessage = responseMessage;
    }


    /**
     * Gets the smsSuscribers value for this SMS_SendResponse.
     * 
     * @return smsSuscribers
     */
    public com.operator.integrations.rpm.Suscriberinfo[] getSmsSuscribers() {
        return smsSuscribers;
    }


    /**
     * Sets the smsSuscribers value for this SMS_SendResponse.
     * 
     * @param smsSuscribers
     */
    public void setSmsSuscribers(com.operator.integrations.rpm.Suscriberinfo[] smsSuscribers) {
        this.smsSuscribers = smsSuscribers;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof SMS_SendResponse)) return false;
        SMS_SendResponse other = (SMS_SendResponse) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.responseCode==null && other.getResponseCode()==null) || 
             (this.responseCode!=null &&
              this.responseCode.equals(other.getResponseCode()))) &&
            ((this.responseMessage==null && other.getResponseMessage()==null) || 
             (this.responseMessage!=null &&
              this.responseMessage.equals(other.getResponseMessage()))) &&
            ((this.smsSuscribers==null && other.getSmsSuscribers()==null) || 
             (this.smsSuscribers!=null &&
              java.util.Arrays.equals(this.smsSuscribers, other.getSmsSuscribers())));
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
        if (getResponseCode() != null) {
            _hashCode += getResponseCode().hashCode();
        }
        if (getResponseMessage() != null) {
            _hashCode += getResponseMessage().hashCode();
        }
        if (getSmsSuscribers() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getSmsSuscribers());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getSmsSuscribers(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(SMS_SendResponse.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://productsandServices.com/", "SMS_SendResponse"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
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
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("smsSuscribers");
        elemField.setXmlName(new javax.xml.namespace.QName("http://productsandServices.com/", "SmsSuscribers"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://productsandServices.com/", "Suscriberinfo"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://productsandServices.com/", "Suscriberinfo"));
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
