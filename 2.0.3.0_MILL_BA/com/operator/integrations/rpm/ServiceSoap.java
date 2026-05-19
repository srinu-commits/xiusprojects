/**
 * ServiceSoap.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package com.operator.integrations.rpm;

public interface ServiceSoap extends java.rmi.Remote {
    public com.operator.integrations.rpm.TransactionResponse doTransaction(com.operator.integrations.rpm.TransactionRequest transactionRequest) throws java.rmi.RemoteException;
    public com.operator.integrations.rpm.TransactionResponse doTransactionRetPosTrxId(com.operator.integrations.rpm.TransactionRequest transactionRequest) throws java.rmi.RemoteException;
    public com.operator.integrations.rpm.TransactionResponse cancelTransaction(com.operator.integrations.rpm.TransactionRequest transactionRequest) throws java.rmi.RemoteException;
    public com.operator.integrations.rpm.TransactionResponse checkTransaction(com.operator.integrations.rpm.TransactionRequest transactionRequest) throws java.rmi.RemoteException;
    public com.operator.integrations.rpm.TransactionsSales[] getTransactionFromPeriod(java.lang.String dtStartyyyyMMdd, java.lang.String dtEndyyyyMMdd, java.lang.String clientId, java.lang.String storeId, java.lang.String posid, java.lang.String productcategory) throws java.rmi.RemoteException;
    public java.lang.String getAllBalances(com.operator.integrations.rpm.Credentials credentials) throws java.rmi.RemoteException;
    public java.lang.String getBalancebyCarrierId(com.operator.integrations.rpm.Credentials credentials, int carrierId) throws java.rmi.RemoteException;
    public java.lang.String getAllProductList(com.operator.integrations.rpm.Credentials credentials) throws java.rmi.RemoteException;
    public com.operator.integrations.rpm.ProductExtended[] getAllProductExtendList(com.operator.integrations.rpm.Credentials credentials) throws java.rmi.RemoteException;
    public java.lang.String getProductsByCarrier(com.operator.integrations.rpm.Credentials credentials, int carrierId) throws java.rmi.RemoteException;
    public com.operator.integrations.rpm.ProductExtended[] getProductExtendByCarrier(com.operator.integrations.rpm.Credentials credentials, int carrierId) throws java.rmi.RemoteException;
    public java.lang.String getProductsByCategoryId(com.operator.integrations.rpm.Credentials credentials, int categoryId) throws java.rmi.RemoteException;
    public com.operator.integrations.rpm.ProductExtended[] getProductExtendByCategory(com.operator.integrations.rpm.Credentials credentials, int categoryId) throws java.rmi.RemoteException;
    public com.operator.integrations.rpm.PayNotificationResult submitPayNotification(java.lang.String clientId, java.lang.String storeId, java.lang.String clerkCode, java.lang.String amount, java.lang.String bank, java.lang.String documentNumber, java.lang.String documentDateyyyyMMdd, java.lang.String originAccountNumber, java.lang.String paymentMethod, java.lang.String carriername) throws java.rmi.RemoteException;
    public com.operator.integrations.rpm.PaymentsInfo[] paymentsStatus(java.lang.String clientId, java.lang.String storeId, java.lang.String clerkCode) throws java.rmi.RemoteException;
    public java.lang.String[] getAvailablePaymentMethods() throws java.rmi.RemoteException;
    public java.lang.String[] getAvailableBanks() throws java.rmi.RemoteException;
    public com.operator.integrations.rpm.Carrier[] getAvailableCarriers() throws java.rmi.RemoteException;
    public com.operator.integrations.rpm.Carrier[] getAvailableCarriersbyCategory(int categoryId) throws java.rmi.RemoteException;
    public com.operator.integrations.rpm.Carrier[] getCarriersSMSMarketing() throws java.rmi.RemoteException;
    public com.operator.integrations.rpm.TransactionResponse insertSuscriberSMSMarketing(com.operator.integrations.rpm.Credentials credentials, java.lang.String phoneNumber, java.lang.String carriername) throws java.rmi.RemoteException;
    public com.operator.integrations.rpm.TransactionResponse unSuscribeSMSMarketing(com.operator.integrations.rpm.Credentials credentials, java.lang.String phoneNumber, java.lang.String comments) throws java.rmi.RemoteException;
    public boolean checkSuscriberSMSMarketing(com.operator.integrations.rpm.Credentials credentials, java.lang.String phoneNumber) throws java.rmi.RemoteException;
    public com.operator.integrations.rpm.SMS_SendResponse sendSMS(java.lang.String username, java.lang.String password, com.operator.integrations.rpm.Suscriberinfo[] suscribers, int storeid, java.lang.String message, int messagetype) throws java.rmi.RemoteException;
    public com.operator.integrations.rpm.SMS_Suscriber[] getActiveSuscribers(com.operator.integrations.rpm.Credentials credentials) throws java.rmi.RemoteException;
    public boolean validateCredentials(com.operator.integrations.rpm.Credentials credentials) throws java.rmi.RemoteException;
    public com.operator.integrations.rpm.BalanceBagType getClientBalanceType(com.operator.integrations.rpm.Credentials credentials) throws java.rmi.RemoteException;
    public com.operator.integrations.rpm.TransactionResponse changeClerkCode(long clientId, int storeId, java.lang.String clerk_Old, java.lang.String clerk_New) throws java.rmi.RemoteException;
    public com.operator.integrations.rpm.ProductCategories[] getProductCategory() throws java.rmi.RemoteException;
    public com.operator.integrations.rpm.FTP_ReconciliationInfo getFTPReconciliationInfo(long clientId, int storeId) throws java.rmi.RemoteException;
    public com.operator.integrations.rpm.AccountBalance[] getBalancesbyClient(com.operator.integrations.rpm.Credentials credentials) throws java.rmi.RemoteException;
    public com.operator.integrations.rpm.AccountBalance[] getBalancebyCarrier(com.operator.integrations.rpm.Credentials credentials, int carrierId) throws java.rmi.RemoteException;
    public com.operator.integrations.rpm.FinantialOperations[] getFinantialOperationsFromDate(int clientId, int storeId, java.util.Calendar dtStart, java.util.Calendar dtEnd) throws java.rmi.RemoteException;
    public com.operator.integrations.rpm.Carrier_UP[] getAvailableCarriers_UP(java.lang.String username, java.lang.String password) throws java.rmi.RemoteException;
    public com.operator.integrations.rpm.ProductExtended[] getProductExtendByCarrier_UP(java.lang.String username, java.lang.String password, int carrierId) throws java.rmi.RemoteException;
    public com.operator.integrations.rpm.ProductExtended[] getProductExtendByCategory_UP(java.lang.String username, java.lang.String password, int categoryId) throws java.rmi.RemoteException;
    public com.operator.integrations.rpm.ProductExtended[] getAllProductExtendList_UP(java.lang.String username, java.lang.String password) throws java.rmi.RemoteException;
    public com.operator.integrations.rpm.TransactionResponse doTransaction_UP(java.lang.String username, java.lang.String password, java.lang.String clerkCode, int productId, java.math.BigDecimal amount, java.lang.String reference1, java.lang.String reference2, java.lang.String reference3, int posTransactionId) throws java.rmi.RemoteException;
    public com.operator.integrations.rpm.TransactionResponse checkTransaction_UP(java.lang.String username, java.lang.String password, java.lang.String clerkCode, int productId, java.math.BigDecimal amount, java.lang.String reference1, java.lang.String reference2, java.lang.String reference3, int posTransactionId) throws java.rmi.RemoteException;
    public com.operator.integrations.rpm.PayNotificationResult submitPayNotification_UP(java.lang.String username, java.lang.String password, java.lang.String clerkCode, java.lang.String amount, java.lang.String bank, java.lang.String documentNumber, java.lang.String documentDateyyyyMMdd, java.lang.String originAccountNumber, java.lang.String paymentMethod, int carrierId) throws java.rmi.RemoteException;
    public boolean validateCredentials_UP(java.lang.String username, java.lang.String password, java.lang.String clerkCode) throws java.rmi.RemoteException;
    public com.operator.integrations.rpm.AccountBalance[] getBalancesbyClient_UP(java.lang.String username, java.lang.String password) throws java.rmi.RemoteException;
    public com.operator.integrations.rpm.AccountBalance[] getBalancebyCarrierId_UP(java.lang.String username, java.lang.String password, int carrierId) throws java.rmi.RemoteException;
    public com.operator.integrations.rpm.TransactionsSales[] getTransactionFromPeriod_UP(java.lang.String dtStartyyyyMMdd, java.lang.String dtEndyyyyMMdd, java.lang.String username, java.lang.String password, java.lang.String productcategory) throws java.rmi.RemoteException;
    public com.operator.integrations.rpm.TransactionResponse changeClerkCode_UP(java.lang.String username, java.lang.String password, java.lang.String oldClerkCode, java.lang.String newClerkCode) throws java.rmi.RemoteException;
    public com.operator.integrations.rpm.BalanceBagType getClientBalanceType_UP(java.lang.String username, java.lang.String password) throws java.rmi.RemoteException;
    public com.operator.integrations.rpm.ProductFamily[] getProductFamilies() throws java.rmi.RemoteException;
    public com.operator.integrations.rpm.PayNotificationResult submitPayNotificationReferences(java.lang.String clientId, java.lang.String storeId, java.lang.String clerkCode, java.lang.String amount, java.lang.String bank, java.lang.String documentDateyyyyMMdd, java.lang.String ref1, java.lang.String ref2, java.lang.String ref3, java.lang.String ref4, java.lang.String ref5) throws java.rmi.RemoteException;
    public com.operator.integrations.rpm.PayNotificationResult submitPayNotificationReferences_UP(java.lang.String username, java.lang.String password, java.lang.String clerkCode, java.lang.String amount, java.lang.String bank, java.lang.String documentDateyyyyMMdd, java.lang.String ref1, java.lang.String ref2, java.lang.String ref3, java.lang.String ref4, java.lang.String ref5) throws java.rmi.RemoteException;
    public com.operator.integrations.rpm.TransactionResponse doTransactionSms(com.operator.integrations.rpm.TransactionRequestSms transactionRequest) throws java.rmi.RemoteException;
}
