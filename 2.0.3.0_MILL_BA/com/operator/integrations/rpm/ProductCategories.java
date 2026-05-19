/**
 * ProductCategories.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package com.operator.integrations.rpm;

public class ProductCategories  implements java.io.Serializable {
    private int productCategoryId;

    private java.lang.String productCategoryName;

    private java.lang.String imageUrl;

    private java.util.Calendar lastUpdateDate;

    public ProductCategories() {
    }

    public ProductCategories(
           int productCategoryId,
           java.lang.String productCategoryName,
           java.lang.String imageUrl,
           java.util.Calendar lastUpdateDate) {
           this.productCategoryId = productCategoryId;
           this.productCategoryName = productCategoryName;
           this.imageUrl = imageUrl;
           this.lastUpdateDate = lastUpdateDate;
    }


    /**
     * Gets the productCategoryId value for this ProductCategories.
     * 
     * @return productCategoryId
     */
    public int getProductCategoryId() {
        return productCategoryId;
    }


    /**
     * Sets the productCategoryId value for this ProductCategories.
     * 
     * @param productCategoryId
     */
    public void setProductCategoryId(int productCategoryId) {
        this.productCategoryId = productCategoryId;
    }


    /**
     * Gets the productCategoryName value for this ProductCategories.
     * 
     * @return productCategoryName
     */
    public java.lang.String getProductCategoryName() {
        return productCategoryName;
    }


    /**
     * Sets the productCategoryName value for this ProductCategories.
     * 
     * @param productCategoryName
     */
    public void setProductCategoryName(java.lang.String productCategoryName) {
        this.productCategoryName = productCategoryName;
    }


    /**
     * Gets the imageUrl value for this ProductCategories.
     * 
     * @return imageUrl
     */
    public java.lang.String getImageUrl() {
        return imageUrl;
    }


    /**
     * Sets the imageUrl value for this ProductCategories.
     * 
     * @param imageUrl
     */
    public void setImageUrl(java.lang.String imageUrl) {
        this.imageUrl = imageUrl;
    }


    /**
     * Gets the lastUpdateDate value for this ProductCategories.
     * 
     * @return lastUpdateDate
     */
    public java.util.Calendar getLastUpdateDate() {
        return lastUpdateDate;
    }


    /**
     * Sets the lastUpdateDate value for this ProductCategories.
     * 
     * @param lastUpdateDate
     */
    public void setLastUpdateDate(java.util.Calendar lastUpdateDate) {
        this.lastUpdateDate = lastUpdateDate;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof ProductCategories)) return false;
        ProductCategories other = (ProductCategories) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            this.productCategoryId == other.getProductCategoryId() &&
            ((this.productCategoryName==null && other.getProductCategoryName()==null) || 
             (this.productCategoryName!=null &&
              this.productCategoryName.equals(other.getProductCategoryName()))) &&
            ((this.imageUrl==null && other.getImageUrl()==null) || 
             (this.imageUrl!=null &&
              this.imageUrl.equals(other.getImageUrl()))) &&
            ((this.lastUpdateDate==null && other.getLastUpdateDate()==null) || 
             (this.lastUpdateDate!=null &&
              this.lastUpdateDate.equals(other.getLastUpdateDate())));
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
        _hashCode += getProductCategoryId();
        if (getProductCategoryName() != null) {
            _hashCode += getProductCategoryName().hashCode();
        }
        if (getImageUrl() != null) {
            _hashCode += getImageUrl().hashCode();
        }
        if (getLastUpdateDate() != null) {
            _hashCode += getLastUpdateDate().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(ProductCategories.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://productsandServices.com/", "ProductCategories"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("productCategoryId");
        elemField.setXmlName(new javax.xml.namespace.QName("http://productsandServices.com/", "ProductCategoryId"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("productCategoryName");
        elemField.setXmlName(new javax.xml.namespace.QName("http://productsandServices.com/", "ProductCategoryName"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("imageUrl");
        elemField.setXmlName(new javax.xml.namespace.QName("http://productsandServices.com/", "ImageUrl"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("lastUpdateDate");
        elemField.setXmlName(new javax.xml.namespace.QName("http://productsandServices.com/", "LastUpdateDate"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "dateTime"));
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
