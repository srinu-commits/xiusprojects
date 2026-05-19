/**
 * TRSResponse.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package com.operator.integrations.att;

public class TRSResponse  implements java.io.Serializable {
    private com.operator.integrations.att.TRSResponseTRSResult TRSResult;

    public TRSResponse() {
    }

    public TRSResponse(
           com.operator.integrations.att.TRSResponseTRSResult TRSResult) {
           this.TRSResult = TRSResult;
    }


    /**
     * Gets the TRSResult value for this TRSResponse.
     * 
     * @return TRSResult
     */
    public com.operator.integrations.att.TRSResponseTRSResult getTRSResult() {
        return TRSResult;
    }


    /**
     * Sets the TRSResult value for this TRSResponse.
     * 
     * @param TRSResult
     */
    public void setTRSResult(com.operator.integrations.att.TRSResponseTRSResult TRSResult) {
        this.TRSResult = TRSResult;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof TRSResponse)) return false;
        TRSResponse other = (TRSResponse) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.TRSResult==null && other.getTRSResult()==null) || 
             (this.TRSResult!=null &&
              this.TRSResult.equals(other.getTRSResult())));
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
        if (getTRSResult() != null) {
            _hashCode += getTRSResult().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(TRSResponse.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", ">TRSResponse"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("TRSResult");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "TRSResult"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", ">>TRSResponse>TRSResult"));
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
