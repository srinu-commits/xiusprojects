/**
 * TRQResponse.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package com.operator.integrations.att;

public class TRQResponse  implements java.io.Serializable {
    private com.operator.integrations.att.TRQResponseTRQResult TRQResult;

    public TRQResponse() {
    }

    public TRQResponse(
           com.operator.integrations.att.TRQResponseTRQResult TRQResult) {
           this.TRQResult = TRQResult;
    }


    /**
     * Gets the TRQResult value for this TRQResponse.
     * 
     * @return TRQResult
     */
    public com.operator.integrations.att.TRQResponseTRQResult getTRQResult() {
        return TRQResult;
    }


    /**
     * Sets the TRQResult value for this TRQResponse.
     * 
     * @param TRQResult
     */
    public void setTRQResult(com.operator.integrations.att.TRQResponseTRQResult TRQResult) {
        this.TRQResult = TRQResult;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof TRQResponse)) return false;
        TRQResponse other = (TRQResponse) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.TRQResult==null && other.getTRQResult()==null) || 
             (this.TRQResult!=null &&
              this.TRQResult.equals(other.getTRQResult())));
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
        if (getTRQResult() != null) {
            _hashCode += getTRQResult().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(TRQResponse.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", ">TRQResponse"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("TRQResult");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "TRQResult"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", ">>TRQResponse>TRQResult"));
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
