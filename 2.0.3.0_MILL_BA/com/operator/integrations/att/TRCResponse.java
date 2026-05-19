/**
 * TRCResponse.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package com.operator.integrations.att;

public class TRCResponse  implements java.io.Serializable {
    private com.operator.integrations.att.TRCResponseTRCResult TRCResult;

    public TRCResponse() {
    }

    public TRCResponse(
           com.operator.integrations.att.TRCResponseTRCResult TRCResult) {
           this.TRCResult = TRCResult;
    }


    /**
     * Gets the TRCResult value for this TRCResponse.
     * 
     * @return TRCResult
     */
    public com.operator.integrations.att.TRCResponseTRCResult getTRCResult() {
        return TRCResult;
    }


    /**
     * Sets the TRCResult value for this TRCResponse.
     * 
     * @param TRCResult
     */
    public void setTRCResult(com.operator.integrations.att.TRCResponseTRCResult TRCResult) {
        this.TRCResult = TRCResult;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof TRCResponse)) return false;
        TRCResponse other = (TRCResponse) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.TRCResult==null && other.getTRCResult()==null) || 
             (this.TRCResult!=null &&
              this.TRCResult.equals(other.getTRCResult())));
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
        if (getTRCResult() != null) {
            _hashCode += getTRCResult().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(TRCResponse.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", ">TRCResponse"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("TRCResult");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "TRCResult"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", ">>TRCResponse>TRCResult"));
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
