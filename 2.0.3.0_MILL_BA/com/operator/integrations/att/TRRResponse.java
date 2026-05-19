/**
 * TRRResponse.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package com.operator.integrations.att;

public class TRRResponse  implements java.io.Serializable {
    private com.operator.integrations.att.TRRResponseTRRResult TRRResult;

    public TRRResponse() {
    }

    public TRRResponse(
           com.operator.integrations.att.TRRResponseTRRResult TRRResult) {
           this.TRRResult = TRRResult;
    }


    /**
     * Gets the TRRResult value for this TRRResponse.
     * 
     * @return TRRResult
     */
    public com.operator.integrations.att.TRRResponseTRRResult getTRRResult() {
        return TRRResult;
    }


    /**
     * Sets the TRRResult value for this TRRResponse.
     * 
     * @param TRRResult
     */
    public void setTRRResult(com.operator.integrations.att.TRRResponseTRRResult TRRResult) {
        this.TRRResult = TRRResult;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof TRRResponse)) return false;
        TRRResponse other = (TRRResponse) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.TRRResult==null && other.getTRRResult()==null) || 
             (this.TRRResult!=null &&
              this.TRRResult.equals(other.getTRRResult())));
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
        if (getTRRResult() != null) {
            _hashCode += getTRRResult().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(TRRResponse.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", ">TRRResponse"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("TRRResult");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "TRRResult"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", ">>TRRResponse>TRRResult"));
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
