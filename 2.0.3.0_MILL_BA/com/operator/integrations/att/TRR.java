/**
 * TRR.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package com.operator.integrations.att;

public class TRR  implements java.io.Serializable {
    private java.lang.String laccount;

    private java.lang.String lmin;

    private java.lang.String lcarrier;

    private java.lang.String lammount;

    private java.lang.String responseTran;

    private java.lang.String responseCause;

    private java.lang.String sessionID;

    public TRR() {
    }

    public TRR(
           java.lang.String laccount,
           java.lang.String lmin,
           java.lang.String lcarrier,
           java.lang.String lammount,
           java.lang.String responseTran,
           java.lang.String responseCause,
           java.lang.String sessionID) {
           this.laccount = laccount;
           this.lmin = lmin;
           this.lcarrier = lcarrier;
           this.lammount = lammount;
           this.responseTran = responseTran;
           this.responseCause = responseCause;
           this.sessionID = sessionID;
    }


    /**
     * Gets the laccount value for this TRR.
     * 
     * @return laccount
     */
    public java.lang.String getLaccount() {
        return laccount;
    }


    /**
     * Sets the laccount value for this TRR.
     * 
     * @param laccount
     */
    public void setLaccount(java.lang.String laccount) {
        this.laccount = laccount;
    }


    /**
     * Gets the lmin value for this TRR.
     * 
     * @return lmin
     */
    public java.lang.String getLmin() {
        return lmin;
    }


    /**
     * Sets the lmin value for this TRR.
     * 
     * @param lmin
     */
    public void setLmin(java.lang.String lmin) {
        this.lmin = lmin;
    }


    /**
     * Gets the lcarrier value for this TRR.
     * 
     * @return lcarrier
     */
    public java.lang.String getLcarrier() {
        return lcarrier;
    }


    /**
     * Sets the lcarrier value for this TRR.
     * 
     * @param lcarrier
     */
    public void setLcarrier(java.lang.String lcarrier) {
        this.lcarrier = lcarrier;
    }


    /**
     * Gets the lammount value for this TRR.
     * 
     * @return lammount
     */
    public java.lang.String getLammount() {
        return lammount;
    }


    /**
     * Sets the lammount value for this TRR.
     * 
     * @param lammount
     */
    public void setLammount(java.lang.String lammount) {
        this.lammount = lammount;
    }


    /**
     * Gets the responseTran value for this TRR.
     * 
     * @return responseTran
     */
    public java.lang.String getResponseTran() {
        return responseTran;
    }


    /**
     * Sets the responseTran value for this TRR.
     * 
     * @param responseTran
     */
    public void setResponseTran(java.lang.String responseTran) {
        this.responseTran = responseTran;
    }


    /**
     * Gets the responseCause value for this TRR.
     * 
     * @return responseCause
     */
    public java.lang.String getResponseCause() {
        return responseCause;
    }


    /**
     * Sets the responseCause value for this TRR.
     * 
     * @param responseCause
     */
    public void setResponseCause(java.lang.String responseCause) {
        this.responseCause = responseCause;
    }


    /**
     * Gets the sessionID value for this TRR.
     * 
     * @return sessionID
     */
    public java.lang.String getSessionID() {
        return sessionID;
    }


    /**
     * Sets the sessionID value for this TRR.
     * 
     * @param sessionID
     */
    public void setSessionID(java.lang.String sessionID) {
        this.sessionID = sessionID;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof TRR)) return false;
        TRR other = (TRR) obj;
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
            ((this.lmin==null && other.getLmin()==null) || 
             (this.lmin!=null &&
              this.lmin.equals(other.getLmin()))) &&
            ((this.lcarrier==null && other.getLcarrier()==null) || 
             (this.lcarrier!=null &&
              this.lcarrier.equals(other.getLcarrier()))) &&
            ((this.lammount==null && other.getLammount()==null) || 
             (this.lammount!=null &&
              this.lammount.equals(other.getLammount()))) &&
            ((this.responseTran==null && other.getResponseTran()==null) || 
             (this.responseTran!=null &&
              this.responseTran.equals(other.getResponseTran()))) &&
            ((this.responseCause==null && other.getResponseCause()==null) || 
             (this.responseCause!=null &&
              this.responseCause.equals(other.getResponseCause()))) &&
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
        if (getLmin() != null) {
            _hashCode += getLmin().hashCode();
        }
        if (getLcarrier() != null) {
            _hashCode += getLcarrier().hashCode();
        }
        if (getLammount() != null) {
            _hashCode += getLammount().hashCode();
        }
        if (getResponseTran() != null) {
            _hashCode += getResponseTran().hashCode();
        }
        if (getResponseCause() != null) {
            _hashCode += getResponseCause().hashCode();
        }
        if (getSessionID() != null) {
            _hashCode += getSessionID().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(TRR.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", ">TRR"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("laccount");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "laccount"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("lmin");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "lmin"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("lcarrier");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "lcarrier"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("lammount");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "lammount"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("responseTran");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "ResponseTran"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("responseCause");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "ResponseCause"));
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
