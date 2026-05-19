package com.xius.ericsson.bs.dto;

//MethodResponseDTO.java
public class DedicatedAccountInformationResponseDTO {
	 public AccountDTO accountBeforeRefill;
	    public AccountDTO accountAfterRefill;
	    public String responseCode="";
	    public String faultCode = "";
	    public String faultString="";
	    public String originTransactionID="";
		
	    public String getResponseCode() {
			return responseCode;
		}

		public String getOriginTransactionID() {
			return originTransactionID;
		}

		public void setOriginTransactionID(String originTransactionID) {
			this.originTransactionID = originTransactionID;
		}

		public void setResponseCode(String responseCode) {
			this.responseCode = responseCode;
		}

		public String getFaultCode() {
			return faultCode;
		}

		public void setFaultCode(String faultCode) {
			this.faultCode = faultCode;
		}

		public String getFaultString() {
			return faultString;
		}

		public void setFaultString(String faultString) {
			this.faultString = faultString;
		}

		@Override
		public String toString() {
			return "DedicatedAccountInformationResponseDTO [accountBeforeRefill=" + accountBeforeRefill
					+ ", accountAfterRefill=" + accountAfterRefill + ", responseCode=" + responseCode + ", faultCode="
					+ faultCode + ", faultString=" + faultString + ", originTransactionID=" + originTransactionID + "]";
		}


		 

	    
	    
	
 
}
