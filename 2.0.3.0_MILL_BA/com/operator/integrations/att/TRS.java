/**
 * TRS.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package com.operator.integrations.att;

public class TRS  implements java.io.Serializable {
    private java.lang.String laccount;

    private java.lang.String lmin;

    private java.lang.String lcarrier;

    private java.lang.String lammount;

    private java.lang.String sessionIdTran;

    private java.lang.String responseCause;

    private java.lang.String sessionID;

    public TRS() {
    }

    public TRS(
           java.lang.String laccount,
           java.lang.String lmin,
           java.lang.String lcarrier,
           java.lang.String lammount,
           java.lang.String sessionIdTran,
           java.lang.String responseCause,
           java.lang.String sessionID) {
           this.laccount = laccount;
           this.lmin = lmin;
           this.lcarrier = lcarrier;
           this.lammount = lammount;
           this.sessionIdTran = sessionIdTran;
           this.responseCause = responseCause;
           this.sessionID = sessionID;
    }


    /**
     * Gets the laccount value for this TRS.
     * 
     * @return laccount
     */
    public java.lang.String getLaccount() {
        return laccount;
    }


    /**
     * Sets the laccount value for this TRS.
     * 
     * @param laccount
     */
    public void setLaccount(java.lang.String laccount) {
        this.laccount = laccount;
    }


    /**
     * Gets the lmin value for this TRS.
     * 
     * @return lmin
     */
    public java.lang.String getLmin() {
        return lmin;
    }


    /**
     * Sets the lmin value for this TRS.
     * 
     * @param lmin
     */
    public void setLmin(java.lang.String lmin) {
        this.lmin = lmin;
    }


    /**
     * Gets the lcarrier value for this TRS.
     * 
     * @return lcarrier
     */
    public java.lang.String getLcarrier() {
        return lcarrier;
    }


    /**
     * Sets the lcarrier value for this TRS.
     * 
     * @param lcarrier
     */
    public void setLcarrier(java.lang.String lcarrier) {
        this.lcarrier = lcarrier;
    }


    /**
     * Gets the lammount value for this TRS.
     * 
     * @return lammount
     */
    public java.lang.String getLammount() {
        return lammount;
    }


    /**
     * Sets the lammount value for this TRS.
     * 
     * @param lammount
     */
    public void setLammount(java.lang.String lammount) {
        this.lammount = lammount;
    }


    /**
     * Gets the sessionIdTran value for this TRS.
     * 
     * @return sessionIdTran
     */
    public java.lang.String getSessionIdTran() {
        return sessionIdTran;
    }


    /**
     * Sets the sessionIdTran value for this TRS.
     * 
     * @param sessionIdTran
     */
    public void setSessionIdTran(java.lang.String sessionIdTran) {
        this.sessionIdTran = sessionIdTran;
    }


    /**
     * Gets the responseCause value for this TRS.
     * 
     * @return responseCause
     */
    public java.lang.String getResponseCause() {
        return responseCause;
    }


    /**
     * Sets the responseCause value for this TRS.
     * 
     * @param responseCause
     */
    public void setResponseCause(java.lang.String responseCause) {
        this.responseCause = responseCause;
    }


    /**
     * Gets the sessionID value for this TRS.
     * 
     * @return sessionID
     */
    public java.lang.String getSessionID() {
        return sessionID;
    }


    /**
     * Sets the sessionID value for this TRS.
     * 
     * @param sessionID
     */
    public void setSessionID(java.lang.String sessionID) {
        this.sessionID = sessionID;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof TRS)) return false;
        TRS other = (TRS) obj;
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
            ((this.sessionIdTran==null && other.getSessionIdTran()==null) || 
             (this.sessionIdTran!=null &&
              this.sessionIdTran.equals(other.getSessionIdTran()))) &&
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
        if (getSessionIdTran() != null) {
            _hashCode += getSessionIdTran().hashCode();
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
        new org.apache.axis.description.TypeDesc(TRS.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", ">TRS"));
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
        elemField.setFieldName("sessionIdTran");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "SessionIdTran"));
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
