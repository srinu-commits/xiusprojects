/**
 * ProductExtended.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package com.operator.integrations.rpm;

public class ProductExtended  implements java.io.Serializable {
    private int productId;

    private java.lang.String productName;

    private java.lang.String reference1;

    private java.lang.String reference2;

    private java.lang.String reference3;

    private byte lenghtRef1;

    private byte lenghtRef2;

    private byte lenghtRef3;

    private java.lang.String regexRef1;

    private java.lang.String regexRef2;

    private java.lang.String regexRef3;

    private boolean validateRef1;

    private boolean validateRef2;

    private boolean validateRef3;

    private org.apache.axis.types.UnsignedShort validateCharRef1;

    private org.apache.axis.types.UnsignedShort validateCharRef2;

    private org.apache.axis.types.UnsignedShort validateCharRef3;

    private java.lang.String extraInfoLabel1;

    private java.lang.String extraInfoContent1;

    private java.lang.String extraInfoLabel2;

    private java.lang.String extraInfoContent2;

    private java.lang.String extraInfoLabel3;

    private java.lang.String extraInfoContent3;

    private java.lang.String extraInfoLabel4;

    private java.lang.String extraInfoContent4;

    private java.lang.String extraInfoLabel5;

    private java.lang.String extraInfoContent5;

    private float amount;

    private boolean fixAmount;

    private float clientUtility;

    private float extraChargeEndClient;

    private byte orderPriority;

    private byte categoryId;

    private java.lang.String productInfo;

    private java.lang.String productImageUrl;

    private int carrierId;

    private boolean include_Tax;

    private boolean isBillable;

    private boolean isRePrintable;

    private java.util.Calendar lastUpdatedDate;

    private boolean totalPaymentVisible;

    private int familyProduct;

    public ProductExtended() {
    }

    public ProductExtended(
           int productId,
           java.lang.String productName,
           java.lang.String reference1,
           java.lang.String reference2,
           java.lang.String reference3,
           byte lenghtRef1,
           byte lenghtRef2,
           byte lenghtRef3,
           java.lang.String regexRef1,
           java.lang.String regexRef2,
           java.lang.String regexRef3,
           boolean validateRef1,
           boolean validateRef2,
           boolean validateRef3,
           org.apache.axis.types.UnsignedShort validateCharRef1,
           org.apache.axis.types.UnsignedShort validateCharRef2,
           org.apache.axis.types.UnsignedShort validateCharRef3,
           java.lang.String extraInfoLabel1,
           java.lang.String extraInfoContent1,
           java.lang.String extraInfoLabel2,
           java.lang.String extraInfoContent2,
           java.lang.String extraInfoLabel3,
           java.lang.String extraInfoContent3,
           java.lang.String extraInfoLabel4,
           java.lang.String extraInfoContent4,
           java.lang.String extraInfoLabel5,
           java.lang.String extraInfoContent5,
           float amount,
           boolean fixAmount,
           float clientUtility,
           float extraChargeEndClient,
           byte orderPriority,
           byte categoryId,
           java.lang.String productInfo,
           java.lang.String productImageUrl,
           int carrierId,
           boolean include_Tax,
           boolean isBillable,
           boolean isRePrintable,
           java.util.Calendar lastUpdatedDate,
           boolean totalPaymentVisible,
           int familyProduct) {
           this.productId = productId;
           this.productName = productName;
           this.reference1 = reference1;
           this.reference2 = reference2;
           this.reference3 = reference3;
           this.lenghtRef1 = lenghtRef1;
           this.lenghtRef2 = lenghtRef2;
           this.lenghtRef3 = lenghtRef3;
           this.regexRef1 = regexRef1;
           this.regexRef2 = regexRef2;
           this.regexRef3 = regexRef3;
           this.validateRef1 = validateRef1;
           this.validateRef2 = validateRef2;
           this.validateRef3 = validateRef3;
           this.validateCharRef1 = validateCharRef1;
           this.validateCharRef2 = validateCharRef2;
           this.validateCharRef3 = validateCharRef3;
           this.extraInfoLabel1 = extraInfoLabel1;
           this.extraInfoContent1 = extraInfoContent1;
           this.extraInfoLabel2 = extraInfoLabel2;
           this.extraInfoContent2 = extraInfoContent2;
           this.extraInfoLabel3 = extraInfoLabel3;
           this.extraInfoContent3 = extraInfoContent3;
           this.extraInfoLabel4 = extraInfoLabel4;
           this.extraInfoContent4 = extraInfoContent4;
           this.extraInfoLabel5 = extraInfoLabel5;
           this.extraInfoContent5 = extraInfoContent5;
           this.amount = amount;
           this.fixAmount = fixAmount;
           this.clientUtility = clientUtility;
           this.extraChargeEndClient = extraChargeEndClient;
           this.orderPriority = orderPriority;
           this.categoryId = categoryId;
           this.productInfo = productInfo;
           this.productImageUrl = productImageUrl;
           this.carrierId = carrierId;
           this.include_Tax = include_Tax;
           this.isBillable = isBillable;
           this.isRePrintable = isRePrintable;
           this.lastUpdatedDate = lastUpdatedDate;
           this.totalPaymentVisible = totalPaymentVisible;
           this.familyProduct = familyProduct;
    }


    /**
     * Gets the productId value for this ProductExtended.
     * 
     * @return productId
     */
    public int getProductId() {
        return productId;
    }


    /**
     * Sets the productId value for this ProductExtended.
     * 
     * @param productId
     */
    public void setProductId(int productId) {
        this.productId = productId;
    }


    /**
     * Gets the productName value for this ProductExtended.
     * 
     * @return productName
     */
    public java.lang.String getProductName() {
        return productName;
    }


    /**
     * Sets the productName value for this ProductExtended.
     * 
     * @param productName
     */
    public void setProductName(java.lang.String productName) {
        this.productName = productName;
    }


    /**
     * Gets the reference1 value for this ProductExtended.
     * 
     * @return reference1
     */
    public java.lang.String getReference1() {
        return reference1;
    }


    /**
     * Sets the reference1 value for this ProductExtended.
     * 
     * @param reference1
     */
    public void setReference1(java.lang.String reference1) {
        this.reference1 = reference1;
    }


    /**
     * Gets the reference2 value for this ProductExtended.
     * 
     * @return reference2
     */
    public java.lang.String getReference2() {
        return reference2;
    }


    /**
     * Sets the reference2 value for this ProductExtended.
     * 
     * @param reference2
     */
    public void setReference2(java.lang.String reference2) {
        this.reference2 = reference2;
    }


    /**
     * Gets the reference3 value for this ProductExtended.
     * 
     * @return reference3
     */
    public java.lang.String getReference3() {
        return reference3;
    }


    /**
     * Sets the reference3 value for this ProductExtended.
     * 
     * @param reference3
     */
    public void setReference3(java.lang.String reference3) {
        this.reference3 = reference3;
    }


    /**
     * Gets the lenghtRef1 value for this ProductExtended.
     * 
     * @return lenghtRef1
     */
    public byte getLenghtRef1() {
        return lenghtRef1;
    }


    /**
     * Sets the lenghtRef1 value for this ProductExtended.
     * 
     * @param lenghtRef1
     */
    public void setLenghtRef1(byte lenghtRef1) {
        this.lenghtRef1 = lenghtRef1;
    }


    /**
     * Gets the lenghtRef2 value for this ProductExtended.
     * 
     * @return lenghtRef2
     */
    public byte getLenghtRef2() {
        return lenghtRef2;
    }


    /**
     * Sets the lenghtRef2 value for this ProductExtended.
     * 
     * @param lenghtRef2
     */
    public void setLenghtRef2(byte lenghtRef2) {
        this.lenghtRef2 = lenghtRef2;
    }


    /**
     * Gets the lenghtRef3 value for this ProductExtended.
     * 
     * @return lenghtRef3
     */
    public byte getLenghtRef3() {
        return lenghtRef3;
    }


    /**
     * Sets the lenghtRef3 value for this ProductExtended.
     * 
     * @param lenghtRef3
     */
    public void setLenghtRef3(byte lenghtRef3) {
        this.lenghtRef3 = lenghtRef3;
    }


    /**
     * Gets the regexRef1 value for this ProductExtended.
     * 
     * @return regexRef1
     */
    public java.lang.String getRegexRef1() {
        return regexRef1;
    }


    /**
     * Sets the regexRef1 value for this ProductExtended.
     * 
     * @param regexRef1
     */
    public void setRegexRef1(java.lang.String regexRef1) {
        this.regexRef1 = regexRef1;
    }


    /**
     * Gets the regexRef2 value for this ProductExtended.
     * 
     * @return regexRef2
     */
    public java.lang.String getRegexRef2() {
        return regexRef2;
    }


    /**
     * Sets the regexRef2 value for this ProductExtended.
     * 
     * @param regexRef2
     */
    public void setRegexRef2(java.lang.String regexRef2) {
        this.regexRef2 = regexRef2;
    }


    /**
     * Gets the regexRef3 value for this ProductExtended.
     * 
     * @return regexRef3
     */
    public java.lang.String getRegexRef3() {
        return regexRef3;
    }


    /**
     * Sets the regexRef3 value for this ProductExtended.
     * 
     * @param regexRef3
     */
    public void setRegexRef3(java.lang.String regexRef3) {
        this.regexRef3 = regexRef3;
    }


    /**
     * Gets the validateRef1 value for this ProductExtended.
     * 
     * @return validateRef1
     */
    public boolean isValidateRef1() {
        return validateRef1;
    }


    /**
     * Sets the validateRef1 value for this ProductExtended.
     * 
     * @param validateRef1
     */
    public void setValidateRef1(boolean validateRef1) {
        this.validateRef1 = validateRef1;
    }


    /**
     * Gets the validateRef2 value for this ProductExtended.
     * 
     * @return validateRef2
     */
    public boolean isValidateRef2() {
        return validateRef2;
    }


    /**
     * Sets the validateRef2 value for this ProductExtended.
     * 
     * @param validateRef2
     */
    public void setValidateRef2(boolean validateRef2) {
        this.validateRef2 = validateRef2;
    }


    /**
     * Gets the validateRef3 value for this ProductExtended.
     * 
     * @return validateRef3
     */
    public boolean isValidateRef3() {
        return validateRef3;
    }


    /**
     * Sets the validateRef3 value for this ProductExtended.
     * 
     * @param validateRef3
     */
    public void setValidateRef3(boolean validateRef3) {
        this.validateRef3 = validateRef3;
    }


    /**
     * Gets the validateCharRef1 value for this ProductExtended.
     * 
     * @return validateCharRef1
     */
    public org.apache.axis.types.UnsignedShort getValidateCharRef1() {
        return validateCharRef1;
    }


    /**
     * Sets the validateCharRef1 value for this ProductExtended.
     * 
     * @param validateCharRef1
     */
    public void setValidateCharRef1(org.apache.axis.types.UnsignedShort validateCharRef1) {
        this.validateCharRef1 = validateCharRef1;
    }


    /**
     * Gets the validateCharRef2 value for this ProductExtended.
     * 
     * @return validateCharRef2
     */
    public org.apache.axis.types.UnsignedShort getValidateCharRef2() {
        return validateCharRef2;
    }


    /**
     * Sets the validateCharRef2 value for this ProductExtended.
     * 
     * @param validateCharRef2
     */
    public void setValidateCharRef2(org.apache.axis.types.UnsignedShort validateCharRef2) {
        this.validateCharRef2 = validateCharRef2;
    }


    /**
     * Gets the validateCharRef3 value for this ProductExtended.
     * 
     * @return validateCharRef3
     */
    public org.apache.axis.types.UnsignedShort getValidateCharRef3() {
        return validateCharRef3;
    }


    /**
     * Sets the validateCharRef3 value for this ProductExtended.
     * 
     * @param validateCharRef3
     */
    public void setValidateCharRef3(org.apache.axis.types.UnsignedShort validateCharRef3) {
        this.validateCharRef3 = validateCharRef3;
    }


    /**
     * Gets the extraInfoLabel1 value for this ProductExtended.
     * 
     * @return extraInfoLabel1
     */
    public java.lang.String getExtraInfoLabel1() {
        return extraInfoLabel1;
    }


    /**
     * Sets the extraInfoLabel1 value for this ProductExtended.
     * 
     * @param extraInfoLabel1
     */
    public void setExtraInfoLabel1(java.lang.String extraInfoLabel1) {
        this.extraInfoLabel1 = extraInfoLabel1;
    }


    /**
     * Gets the extraInfoContent1 value for this ProductExtended.
     * 
     * @return extraInfoContent1
     */
    public java.lang.String getExtraInfoContent1() {
        return extraInfoContent1;
    }


    /**
     * Sets the extraInfoContent1 value for this ProductExtended.
     * 
     * @param extraInfoContent1
     */
    public void setExtraInfoContent1(java.lang.String extraInfoContent1) {
        this.extraInfoContent1 = extraInfoContent1;
    }


    /**
     * Gets the extraInfoLabel2 value for this ProductExtended.
     * 
     * @return extraInfoLabel2
     */
    public java.lang.String getExtraInfoLabel2() {
        return extraInfoLabel2;
    }


    /**
     * Sets the extraInfoLabel2 value for this ProductExtended.
     * 
     * @param extraInfoLabel2
     */
    public void setExtraInfoLabel2(java.lang.String extraInfoLabel2) {
        this.extraInfoLabel2 = extraInfoLabel2;
    }


    /**
     * Gets the extraInfoContent2 value for this ProductExtended.
     * 
     * @return extraInfoContent2
     */
    public java.lang.String getExtraInfoContent2() {
        return extraInfoContent2;
    }


    /**
     * Sets the extraInfoContent2 value for this ProductExtended.
     * 
     * @param extraInfoContent2
     */
    public void setExtraInfoContent2(java.lang.String extraInfoContent2) {
        this.extraInfoContent2 = extraInfoContent2;
    }


    /**
     * Gets the extraInfoLabel3 value for this ProductExtended.
     * 
     * @return extraInfoLabel3
     */
    public java.lang.String getExtraInfoLabel3() {
        return extraInfoLabel3;
    }


    /**
     * Sets the extraInfoLabel3 value for this ProductExtended.
     * 
     * @param extraInfoLabel3
     */
    public void setExtraInfoLabel3(java.lang.String extraInfoLabel3) {
        this.extraInfoLabel3 = extraInfoLabel3;
    }


    /**
     * Gets the extraInfoContent3 value for this ProductExtended.
     * 
     * @return extraInfoContent3
     */
    public java.lang.String getExtraInfoContent3() {
        return extraInfoContent3;
    }


    /**
     * Sets the extraInfoContent3 value for this ProductExtended.
     * 
     * @param extraInfoContent3
     */
    public void setExtraInfoContent3(java.lang.String extraInfoContent3) {
        this.extraInfoContent3 = extraInfoContent3;
    }


    /**
     * Gets the extraInfoLabel4 value for this ProductExtended.
     * 
     * @return extraInfoLabel4
     */
    public java.lang.String getExtraInfoLabel4() {
        return extraInfoLabel4;
    }


    /**
     * Sets the extraInfoLabel4 value for this ProductExtended.
     * 
     * @param extraInfoLabel4
     */
    public void setExtraInfoLabel4(java.lang.String extraInfoLabel4) {
        this.extraInfoLabel4 = extraInfoLabel4;
    }


    /**
     * Gets the extraInfoContent4 value for this ProductExtended.
     * 
     * @return extraInfoContent4
     */
    public java.lang.String getExtraInfoContent4() {
        return extraInfoContent4;
    }


    /**
     * Sets the extraInfoContent4 value for this ProductExtended.
     * 
     * @param extraInfoContent4
     */
    public void setExtraInfoContent4(java.lang.String extraInfoContent4) {
        this.extraInfoContent4 = extraInfoContent4;
    }


    /**
     * Gets the extraInfoLabel5 value for this ProductExtended.
     * 
     * @return extraInfoLabel5
     */
    public java.lang.String getExtraInfoLabel5() {
        return extraInfoLabel5;
    }


    /**
     * Sets the extraInfoLabel5 value for this ProductExtended.
     * 
     * @param extraInfoLabel5
     */
    public void setExtraInfoLabel5(java.lang.String extraInfoLabel5) {
        this.extraInfoLabel5 = extraInfoLabel5;
    }


    /**
     * Gets the extraInfoContent5 value for this ProductExtended.
     * 
     * @return extraInfoContent5
     */
    public java.lang.String getExtraInfoContent5() {
        return extraInfoContent5;
    }


    /**
     * Sets the extraInfoContent5 value for this ProductExtended.
     * 
     * @param extraInfoContent5
     */
    public void setExtraInfoContent5(java.lang.String extraInfoContent5) {
        this.extraInfoContent5 = extraInfoContent5;
    }


    /**
     * Gets the amount value for this ProductExtended.
     * 
     * @return amount
     */
    public float getAmount() {
        return amount;
    }


    /**
     * Sets the amount value for this ProductExtended.
     * 
     * @param amount
     */
    public void setAmount(float amount) {
        this.amount = amount;
    }


    /**
     * Gets the fixAmount value for this ProductExtended.
     * 
     * @return fixAmount
     */
    public boolean isFixAmount() {
        return fixAmount;
    }


    /**
     * Sets the fixAmount value for this ProductExtended.
     * 
     * @param fixAmount
     */
    public void setFixAmount(boolean fixAmount) {
        this.fixAmount = fixAmount;
    }


    /**
     * Gets the clientUtility value for this ProductExtended.
     * 
     * @return clientUtility
     */
    public float getClientUtility() {
        return clientUtility;
    }


    /**
     * Sets the clientUtility value for this ProductExtended.
     * 
     * @param clientUtility
     */
    public void setClientUtility(float clientUtility) {
        this.clientUtility = clientUtility;
    }


    /**
     * Gets the extraChargeEndClient value for this ProductExtended.
     * 
     * @return extraChargeEndClient
     */
    public float getExtraChargeEndClient() {
        return extraChargeEndClient;
    }


    /**
     * Sets the extraChargeEndClient value for this ProductExtended.
     * 
     * @param extraChargeEndClient
     */
    public void setExtraChargeEndClient(float extraChargeEndClient) {
        this.extraChargeEndClient = extraChargeEndClient;
    }


    /**
     * Gets the orderPriority value for this ProductExtended.
     * 
     * @return orderPriority
     */
    public byte getOrderPriority() {
        return orderPriority;
    }


    /**
     * Sets the orderPriority value for this ProductExtended.
     * 
     * @param orderPriority
     */
    public void setOrderPriority(byte orderPriority) {
        this.orderPriority = orderPriority;
    }


    /**
     * Gets the categoryId value for this ProductExtended.
     * 
     * @return categoryId
     */
    public byte getCategoryId() {
        return categoryId;
    }


    /**
     * Sets the categoryId value for this ProductExtended.
     * 
     * @param categoryId
     */
    public void setCategoryId(byte categoryId) {
        this.categoryId = categoryId;
    }


    /**
     * Gets the productInfo value for this ProductExtended.
     * 
     * @return productInfo
     */
    public java.lang.String getProductInfo() {
        return productInfo;
    }


    /**
     * Sets the productInfo value for this ProductExtended.
     * 
     * @param productInfo
     */
    public void setProductInfo(java.lang.String productInfo) {
        this.productInfo = productInfo;
    }


    /**
     * Gets the productImageUrl value for this ProductExtended.
     * 
     * @return productImageUrl
     */
    public java.lang.String getProductImageUrl() {
        return productImageUrl;
    }


    /**
     * Sets the productImageUrl value for this ProductExtended.
     * 
     * @param productImageUrl
     */
    public void setProductImageUrl(java.lang.String productImageUrl) {
        this.productImageUrl = productImageUrl;
    }


    /**
     * Gets the carrierId value for this ProductExtended.
     * 
     * @return carrierId
     */
    public int getCarrierId() {
        return carrierId;
    }


    /**
     * Sets the carrierId value for this ProductExtended.
     * 
     * @param carrierId
     */
    public void setCarrierId(int carrierId) {
        this.carrierId = carrierId;
    }


    /**
     * Gets the include_Tax value for this ProductExtended.
     * 
     * @return include_Tax
     */
    public boolean isInclude_Tax() {
        return include_Tax;
    }


    /**
     * Sets the include_Tax value for this ProductExtended.
     * 
     * @param include_Tax
     */
    public void setInclude_Tax(boolean include_Tax) {
        this.include_Tax = include_Tax;
    }


    /**
     * Gets the isBillable value for this ProductExtended.
     * 
     * @return isBillable
     */
    public boolean isIsBillable() {
        return isBillable;
    }


    /**
     * Sets the isBillable value for this ProductExtended.
     * 
     * @param isBillable
     */
    public void setIsBillable(boolean isBillable) {
        this.isBillable = isBillable;
    }


    /**
     * Gets the isRePrintable value for this ProductExtended.
     * 
     * @return isRePrintable
     */
    public boolean isIsRePrintable() {
        return isRePrintable;
    }


    /**
     * Sets the isRePrintable value for this ProductExtended.
     * 
     * @param isRePrintable
     */
    public void setIsRePrintable(boolean isRePrintable) {
        this.isRePrintable = isRePrintable;
    }


    /**
     * Gets the lastUpdatedDate value for this ProductExtended.
     * 
     * @return lastUpdatedDate
     */
    public java.util.Calendar getLastUpdatedDate() {
        return lastUpdatedDate;
    }


    /**
     * Sets the lastUpdatedDate value for this ProductExtended.
     * 
     * @param lastUpdatedDate
     */
    public void setLastUpdatedDate(java.util.Calendar lastUpdatedDate) {
        this.lastUpdatedDate = lastUpdatedDate;
    }


    /**
     * Gets the totalPaymentVisible value for this ProductExtended.
     * 
     * @return totalPaymentVisible
     */
    public boolean isTotalPaymentVisible() {
        return totalPaymentVisible;
    }


    /**
     * Sets the totalPaymentVisible value for this ProductExtended.
     * 
     * @param totalPaymentVisible
     */
    public void setTotalPaymentVisible(boolean totalPaymentVisible) {
        this.totalPaymentVisible = totalPaymentVisible;
    }


    /**
     * Gets the familyProduct value for this ProductExtended.
     * 
     * @return familyProduct
     */
    public int getFamilyProduct() {
        return familyProduct;
    }


    /**
     * Sets the familyProduct value for this ProductExtended.
     * 
     * @param familyProduct
     */
    public void setFamilyProduct(int familyProduct) {
        this.familyProduct = familyProduct;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof ProductExtended)) return false;
        ProductExtended other = (ProductExtended) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            this.productId == other.getProductId() &&
            ((this.productName==null && other.getProductName()==null) || 
             (this.productName!=null &&
              this.productName.equals(other.getProductName()))) &&
            ((this.reference1==null && other.getReference1()==null) || 
             (this.reference1!=null &&
              this.reference1.equals(other.getReference1()))) &&
            ((this.reference2==null && other.getReference2()==null) || 
             (this.reference2!=null &&
              this.reference2.equals(other.getReference2()))) &&
            ((this.reference3==null && other.getReference3()==null) || 
             (this.reference3!=null &&
              this.reference3.equals(other.getReference3()))) &&
            this.lenghtRef1 == other.getLenghtRef1() &&
            this.lenghtRef2 == other.getLenghtRef2() &&
            this.lenghtRef3 == other.getLenghtRef3() &&
            ((this.regexRef1==null && other.getRegexRef1()==null) || 
             (this.regexRef1!=null &&
              this.regexRef1.equals(other.getRegexRef1()))) &&
            ((this.regexRef2==null && other.getRegexRef2()==null) || 
             (this.regexRef2!=null &&
              this.regexRef2.equals(other.getRegexRef2()))) &&
            ((this.regexRef3==null && other.getRegexRef3()==null) || 
             (this.regexRef3!=null &&
              this.regexRef3.equals(other.getRegexRef3()))) &&
            this.validateRef1 == other.isValidateRef1() &&
            this.validateRef2 == other.isValidateRef2() &&
            this.validateRef3 == other.isValidateRef3() &&
            ((this.validateCharRef1==null && other.getValidateCharRef1()==null) || 
             (this.validateCharRef1!=null &&
              this.validateCharRef1.equals(other.getValidateCharRef1()))) &&
            ((this.validateCharRef2==null && other.getValidateCharRef2()==null) || 
             (this.validateCharRef2!=null &&
              this.validateCharRef2.equals(other.getValidateCharRef2()))) &&
            ((this.validateCharRef3==null && other.getValidateCharRef3()==null) || 
             (this.validateCharRef3!=null &&
              this.validateCharRef3.equals(other.getValidateCharRef3()))) &&
            ((this.extraInfoLabel1==null && other.getExtraInfoLabel1()==null) || 
             (this.extraInfoLabel1!=null &&
              this.extraInfoLabel1.equals(other.getExtraInfoLabel1()))) &&
            ((this.extraInfoContent1==null && other.getExtraInfoContent1()==null) || 
             (this.extraInfoContent1!=null &&
              this.extraInfoContent1.equals(other.getExtraInfoContent1()))) &&
            ((this.extraInfoLabel2==null && other.getExtraInfoLabel2()==null) || 
             (this.extraInfoLabel2!=null &&
              this.extraInfoLabel2.equals(other.getExtraInfoLabel2()))) &&
            ((this.extraInfoContent2==null && other.getExtraInfoContent2()==null) || 
             (this.extraInfoContent2!=null &&
              this.extraInfoContent2.equals(other.getExtraInfoContent2()))) &&
            ((this.extraInfoLabel3==null && other.getExtraInfoLabel3()==null) || 
             (this.extraInfoLabel3!=null &&
              this.extraInfoLabel3.equals(other.getExtraInfoLabel3()))) &&
            ((this.extraInfoContent3==null && other.getExtraInfoContent3()==null) || 
             (this.extraInfoContent3!=null &&
              this.extraInfoContent3.equals(other.getExtraInfoContent3()))) &&
            ((this.extraInfoLabel4==null && other.getExtraInfoLabel4()==null) || 
             (this.extraInfoLabel4!=null &&
              this.extraInfoLabel4.equals(other.getExtraInfoLabel4()))) &&
            ((this.extraInfoContent4==null && other.getExtraInfoContent4()==null) || 
             (this.extraInfoContent4!=null &&
              this.extraInfoContent4.equals(other.getExtraInfoContent4()))) &&
            ((this.extraInfoLabel5==null && other.getExtraInfoLabel5()==null) || 
             (this.extraInfoLabel5!=null &&
              this.extraInfoLabel5.equals(other.getExtraInfoLabel5()))) &&
            ((this.extraInfoContent5==null && other.getExtraInfoContent5()==null) || 
             (this.extraInfoContent5!=null &&
              this.extraInfoContent5.equals(other.getExtraInfoContent5()))) &&
            this.amount == other.getAmount() &&
            this.fixAmount == other.isFixAmount() &&
            this.clientUtility == other.getClientUtility() &&
            this.extraChargeEndClient == other.getExtraChargeEndClient() &&
            this.orderPriority == other.getOrderPriority() &&
            this.categoryId == other.getCategoryId() &&
            ((this.productInfo==null && other.getProductInfo()==null) || 
             (this.productInfo!=null &&
              this.productInfo.equals(other.getProductInfo()))) &&
            ((this.productImageUrl==null && other.getProductImageUrl()==null) || 
             (this.productImageUrl!=null &&
              this.productImageUrl.equals(other.getProductImageUrl()))) &&
            this.carrierId == other.getCarrierId() &&
            this.include_Tax == other.isInclude_Tax() &&
            this.isBillable == other.isIsBillable() &&
            this.isRePrintable == other.isIsRePrintable() &&
            ((this.lastUpdatedDate==null && other.getLastUpdatedDate()==null) || 
             (this.lastUpdatedDate!=null &&
              this.lastUpdatedDate.equals(other.getLastUpdatedDate()))) &&
            this.totalPaymentVisible == other.isTotalPaymentVisible() &&
            this.familyProduct == other.getFamilyProduct();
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
        _hashCode += getProductId();
        if (getProductName() != null) {
            _hashCode += getProductName().hashCode();
        }
        if (getReference1() != null) {
            _hashCode += getReference1().hashCode();
        }
        if (getReference2() != null) {
            _hashCode += getReference2().hashCode();
        }
        if (getReference3() != null) {
            _hashCode += getReference3().hashCode();
        }
        _hashCode += getLenghtRef1();
        _hashCode += getLenghtRef2();
        _hashCode += getLenghtRef3();
        if (getRegexRef1() != null) {
            _hashCode += getRegexRef1().hashCode();
        }
        if (getRegexRef2() != null) {
            _hashCode += getRegexRef2().hashCode();
        }
        if (getRegexRef3() != null) {
            _hashCode += getRegexRef3().hashCode();
        }
        _hashCode += (isValidateRef1() ? Boolean.TRUE : Boolean.FALSE).hashCode();
        _hashCode += (isValidateRef2() ? Boolean.TRUE : Boolean.FALSE).hashCode();
        _hashCode += (isValidateRef3() ? Boolean.TRUE : Boolean.FALSE).hashCode();
        if (getValidateCharRef1() != null) {
            _hashCode += getValidateCharRef1().hashCode();
        }
        if (getValidateCharRef2() != null) {
            _hashCode += getValidateCharRef2().hashCode();
        }
        if (getValidateCharRef3() != null) {
            _hashCode += getValidateCharRef3().hashCode();
        }
        if (getExtraInfoLabel1() != null) {
            _hashCode += getExtraInfoLabel1().hashCode();
        }
        if (getExtraInfoContent1() != null) {
            _hashCode += getExtraInfoContent1().hashCode();
        }
        if (getExtraInfoLabel2() != null) {
            _hashCode += getExtraInfoLabel2().hashCode();
        }
        if (getExtraInfoContent2() != null) {
            _hashCode += getExtraInfoContent2().hashCode();
        }
        if (getExtraInfoLabel3() != null) {
            _hashCode += getExtraInfoLabel3().hashCode();
        }
        if (getExtraInfoContent3() != null) {
            _hashCode += getExtraInfoContent3().hashCode();
        }
        if (getExtraInfoLabel4() != null) {
            _hashCode += getExtraInfoLabel4().hashCode();
        }
        if (getExtraInfoContent4() != null) {
            _hashCode += getExtraInfoContent4().hashCode();
        }
        if (getExtraInfoLabel5() != null) {
            _hashCode += getExtraInfoLabel5().hashCode();
        }
        if (getExtraInfoContent5() != null) {
            _hashCode += getExtraInfoContent5().hashCode();
        }
        _hashCode += new Float(getAmount()).hashCode();
        _hashCode += (isFixAmount() ? Boolean.TRUE : Boolean.FALSE).hashCode();
        _hashCode += new Float(getClientUtility()).hashCode();
        _hashCode += new Float(getExtraChargeEndClient()).hashCode();
        _hashCode += getOrderPriority();
        _hashCode += getCategoryId();
        if (getProductInfo() != null) {
            _hashCode += getProductInfo().hashCode();
        }
        if (getProductImageUrl() != null) {
            _hashCode += getProductImageUrl().hashCode();
        }
        _hashCode += getCarrierId();
        _hashCode += (isInclude_Tax() ? Boolean.TRUE : Boolean.FALSE).hashCode();
        _hashCode += (isIsBillable() ? Boolean.TRUE : Boolean.FALSE).hashCode();
        _hashCode += (isIsRePrintable() ? Boolean.TRUE : Boolean.FALSE).hashCode();
        if (getLastUpdatedDate() != null) {
            _hashCode += getLastUpdatedDate().hashCode();
        }
        _hashCode += (isTotalPaymentVisible() ? Boolean.TRUE : Boolean.FALSE).hashCode();
        _hashCode += getFamilyProduct();
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(ProductExtended.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://productsandServices.com/", "ProductExtended"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("productId");
        elemField.setXmlName(new javax.xml.namespace.QName("http://productsandServices.com/", "ProductId"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("productName");
        elemField.setXmlName(new javax.xml.namespace.QName("http://productsandServices.com/", "ProductName"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("reference1");
        elemField.setXmlName(new javax.xml.namespace.QName("http://productsandServices.com/", "Reference1"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("reference2");
        elemField.setXmlName(new javax.xml.namespace.QName("http://productsandServices.com/", "Reference2"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("reference3");
        elemField.setXmlName(new javax.xml.namespace.QName("http://productsandServices.com/", "Reference3"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("lenghtRef1");
        elemField.setXmlName(new javax.xml.namespace.QName("http://productsandServices.com/", "LenghtRef1"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "byte"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("lenghtRef2");
        elemField.setXmlName(new javax.xml.namespace.QName("http://productsandServices.com/", "LenghtRef2"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "byte"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("lenghtRef3");
        elemField.setXmlName(new javax.xml.namespace.QName("http://productsandServices.com/", "LenghtRef3"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "byte"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("regexRef1");
        elemField.setXmlName(new javax.xml.namespace.QName("http://productsandServices.com/", "RegexRef1"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("regexRef2");
        elemField.setXmlName(new javax.xml.namespace.QName("http://productsandServices.com/", "RegexRef2"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("regexRef3");
        elemField.setXmlName(new javax.xml.namespace.QName("http://productsandServices.com/", "RegexRef3"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("validateRef1");
        elemField.setXmlName(new javax.xml.namespace.QName("http://productsandServices.com/", "ValidateRef1"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "boolean"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("validateRef2");
        elemField.setXmlName(new javax.xml.namespace.QName("http://productsandServices.com/", "ValidateRef2"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "boolean"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("validateRef3");
        elemField.setXmlName(new javax.xml.namespace.QName("http://productsandServices.com/", "ValidateRef3"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "boolean"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("validateCharRef1");
        elemField.setXmlName(new javax.xml.namespace.QName("http://productsandServices.com/", "ValidateCharRef1"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "unsignedShort"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("validateCharRef2");
        elemField.setXmlName(new javax.xml.namespace.QName("http://productsandServices.com/", "ValidateCharRef2"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "unsignedShort"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("validateCharRef3");
        elemField.setXmlName(new javax.xml.namespace.QName("http://productsandServices.com/", "ValidateCharRef3"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "unsignedShort"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("extraInfoLabel1");
        elemField.setXmlName(new javax.xml.namespace.QName("http://productsandServices.com/", "ExtraInfoLabel1"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("extraInfoContent1");
        elemField.setXmlName(new javax.xml.namespace.QName("http://productsandServices.com/", "ExtraInfoContent1"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("extraInfoLabel2");
        elemField.setXmlName(new javax.xml.namespace.QName("http://productsandServices.com/", "ExtraInfoLabel2"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("extraInfoContent2");
        elemField.setXmlName(new javax.xml.namespace.QName("http://productsandServices.com/", "ExtraInfoContent2"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("extraInfoLabel3");
        elemField.setXmlName(new javax.xml.namespace.QName("http://productsandServices.com/", "ExtraInfoLabel3"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("extraInfoContent3");
        elemField.setXmlName(new javax.xml.namespace.QName("http://productsandServices.com/", "ExtraInfoContent3"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("extraInfoLabel4");
        elemField.setXmlName(new javax.xml.namespace.QName("http://productsandServices.com/", "ExtraInfoLabel4"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("extraInfoContent4");
        elemField.setXmlName(new javax.xml.namespace.QName("http://productsandServices.com/", "ExtraInfoContent4"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("extraInfoLabel5");
        elemField.setXmlName(new javax.xml.namespace.QName("http://productsandServices.com/", "ExtraInfoLabel5"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("extraInfoContent5");
        elemField.setXmlName(new javax.xml.namespace.QName("http://productsandServices.com/", "ExtraInfoContent5"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("amount");
        elemField.setXmlName(new javax.xml.namespace.QName("http://productsandServices.com/", "Amount"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "float"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("fixAmount");
        elemField.setXmlName(new javax.xml.namespace.QName("http://productsandServices.com/", "FixAmount"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "boolean"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("clientUtility");
        elemField.setXmlName(new javax.xml.namespace.QName("http://productsandServices.com/", "ClientUtility"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "float"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("extraChargeEndClient");
        elemField.setXmlName(new javax.xml.namespace.QName("http://productsandServices.com/", "ExtraChargeEndClient"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "float"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("orderPriority");
        elemField.setXmlName(new javax.xml.namespace.QName("http://productsandServices.com/", "OrderPriority"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "byte"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("categoryId");
        elemField.setXmlName(new javax.xml.namespace.QName("http://productsandServices.com/", "CategoryId"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "byte"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("productInfo");
        elemField.setXmlName(new javax.xml.namespace.QName("http://productsandServices.com/", "ProductInfo"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("productImageUrl");
        elemField.setXmlName(new javax.xml.namespace.QName("http://productsandServices.com/", "ProductImageUrl"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("carrierId");
        elemField.setXmlName(new javax.xml.namespace.QName("http://productsandServices.com/", "CarrierId"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("include_Tax");
        elemField.setXmlName(new javax.xml.namespace.QName("http://productsandServices.com/", "Include_Tax"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "boolean"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("isBillable");
        elemField.setXmlName(new javax.xml.namespace.QName("http://productsandServices.com/", "IsBillable"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "boolean"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("isRePrintable");
        elemField.setXmlName(new javax.xml.namespace.QName("http://productsandServices.com/", "IsRePrintable"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "boolean"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("lastUpdatedDate");
        elemField.setXmlName(new javax.xml.namespace.QName("http://productsandServices.com/", "LastUpdatedDate"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "dateTime"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("totalPaymentVisible");
        elemField.setXmlName(new javax.xml.namespace.QName("http://productsandServices.com/", "TotalPaymentVisible"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "boolean"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("familyProduct");
        elemField.setXmlName(new javax.xml.namespace.QName("http://productsandServices.com/", "FamilyProduct"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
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
