/**
 * BQResponse.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package com.operator.integrations.att;

public class BQResponse  implements java.io.Serializable {
    private com.operator.integrations.att.BQResponseBQResult BQResult;

    public BQResponse() {
    }

    public BQResponse(
           com.operator.integrations.att.BQResponseBQResult BQResult) {
           this.BQResult = BQResult;
    }


    /**
     * Gets the BQResult value for this BQResponse.
     * 
     * @return BQResult
     */
    public com.operator.integrations.att.BQResponseBQResult getBQResult() {
        return BQResult;
    }


    /**
     * Sets the BQResult value for this BQResponse.
     * 
     * @param BQResult
     */
    public void setBQResult(com.operator.integrations.att.BQResponseBQResult BQResult) {
        this.BQResult = BQResult;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof BQResponse)) return false;
        BQResponse other = (BQResponse) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.BQResult==null && other.getBQResult()==null) || 
             (this.BQResult!=null &&
              this.BQResult.equals(other.getBQResult())));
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
        if (getBQResult() != null) {
            _hashCode += getBQResult().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(BQResponse.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", ">BQResponse"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("BQResult");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "BQResult"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", ">>BQResponse>BQResult"));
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
