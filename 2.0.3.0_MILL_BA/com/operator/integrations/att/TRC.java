/**
 * TRC.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package com.operator.integrations.att;

public class TRC  implements java.io.Serializable {
    private java.lang.String laccount;

    private java.lang.String sessionIdTran;

    private java.lang.String sessionID;

    public TRC() {
    }

    public TRC(
           java.lang.String laccount,
           java.lang.String sessionIdTran,
           java.lang.String sessionID) {
           this.laccount = laccount;
           this.sessionIdTran = sessionIdTran;
           this.sessionID = sessionID;
    }


    /**
     * Gets the laccount value for this TRC.
     * 
     * @return laccount
     */
    public java.lang.String getLaccount() {
        return laccount;
    }


    /**
     * Sets the laccount value for this TRC.
     * 
     * @param laccount
     */
    public void setLaccount(java.lang.String laccount) {
        this.laccount = laccount;
    }


    /**
     * Gets the sessionIdTran value for this TRC.
     * 
     * @return sessionIdTran
     */
    public java.lang.String getSessionIdTran() {
        return sessionIdTran;
    }


    /**
     * Sets the sessionIdTran value for this TRC.
     * 
     * @param sessionIdTran
     */
    public void setSessionIdTran(java.lang.String sessionIdTran) {
        this.sessionIdTran = sessionIdTran;
    }


    /**
     * Gets the sessionID value for this TRC.
     * 
     * @return sessionID
     */
    public java.lang.String getSessionID() {
        return sessionID;
    }


    /**
     * Sets the sessionID value for this TRC.
     * 
     * @param sessionID
     */
    public void setSessionID(java.lang.String sessionID) {
        this.sessionID = sessionID;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof TRC)) return false;
        TRC other = (TRC) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.laccount==null && other.getLaccount()==null) || 
             (this.laccount!=null &&
              this.laccount.equals(other.getLaccount()))) &&
            ((this.sessionIdTran==null && other.getSessionIdTran()==null) || 
             (this.sessionIdTran!=null &&
              this.sessionIdTran.equals(other.getSessionIdTran()))) &&
            ((this.sessionID==null && other.getSessionID()==null) || 
             (this.sessionID!=null &&
              this.sessionID.equals(other.getSessionID())));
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
        if (getLaccount() != null) {
            _hashCode += getLaccount().hashCode();
        }
        if (getSessionIdTran() != null) {
            _hashCode += getSessionIdTran().hashCode();
        }
        if (getSessionID() != null) {
            _hashCode += getSessionID().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(TRC.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", ">TRC"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("laccount");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "laccount"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("sessionIdTran");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "SessionIdTran"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("sessionID");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "SessionID"));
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
