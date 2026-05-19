package com.operator.integrations.teria;

import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;

@XmlRootElement(name="xml")
@XmlType(propOrder = {"ticket","name","profile","companyId","storeId","terminalId","accountNo","postae","postaeproduct","productId","phone","amount","region","trnresponse","trntelcel","trndate","trntime","trnno","seller","externalId","validity","include"})
public class TeriaDTO {
	private String ticket;
	private String name;
	private String profile;
	private String companyId;
	private int storeId;
	private String terminalId;
	private String accountNo;
	private String postae;
	private String postaeproduct;	
	private String productId;	
	private String phone;
	private String amount;
	private String region;
	private String trnresponse;
	private String trntelcel;
	private String trndate;
	private String trntime;
	private String trnno;
	private String seller;
	private String externalId;
	private String validity;
	private String include;
	
	public String getTicket() {
		return ticket;
	}
	public void setTicket(String ticket) {
		this.ticket = ticket;
	}	
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getProfile() {
		return profile;
	}
	public void setProfile(String profile) {
		this.profile = profile;
	}
	public String getCompanyId() {
		return companyId;
	}
	public void setCompanyId(String companyId) {
		this.companyId = companyId;
	}
	public int getStoreId() {
		return storeId;
	}
	public void setStoreId(int storeId) {
		this.storeId = storeId;
	}
	
	public String getTerminalId() {
		return terminalId;
	}
	public void setTerminalId(String terminalId) {
		this.terminalId = terminalId;
	}
	public String getAccountNo() {
		return accountNo;
	}
	public void setAccountNo(String accountNo) {
		this.accountNo = accountNo;
	}
	public String getPostae() {
		return postae;
	}
	public void setPostae(String postae) {
		this.postae = postae;
	}
	public String getPostaeproduct() {
		return postaeproduct;
	}
	public void setPostaeproduct(String postaeproduct) {
		this.postaeproduct = postaeproduct;
	}	
	public String getProductId() {
		return productId;
	}
	public void setProductId(String productId) {
		this.productId = productId;
	}
	public String getPhone() {
		return phone;
	}
	public void setPhone(String phone) {
		this.phone = phone;
	}
	public String getAmount() {
		return amount;
	}
	public void setAmount(String amount) {
		this.amount = amount;
	}
	public String getRegion() {
		return region;
	}
	public void setRegion(String region) {
		this.region = region;
	}
	public String getTrnresponse() {
		return trnresponse;
	}
	public void setTrnresponse(String trnresponse) {
		this.trnresponse = trnresponse;
	}
	public String getTrntelcel() {
		return trntelcel;
	}
	public void setTrntelcel(String trntelcel) {
		this.trntelcel = trntelcel;
	}
	public String getTrndate() {
		return trndate;
	}
	public void setTrndate(String trndate) {
		this.trndate = trndate;
	}
	public String getTrntime() {
		return trntime;
	}
	public void setTrntime(String trntime) {
		this.trntime = trntime;
	}
	public String getTrnno() {
		return trnno;
	}
	public void setTrnno(String trnno) {
		this.trnno = trnno;
	}
	public String getSeller() {
		return seller;
	}
	public void setSeller(String seller) {
		this.seller = seller;
	}	
	public String getExternalId() {
		return externalId;
	}
	public void setExternalId(String externalId) {
		this.externalId = externalId;
	}
	public String getValidity() {
		return validity;
	}
	public void setValidity(String validity) {
		this.validity = validity;
	}
	public String getInclude() {
		return include;
	}
	public void setInclude(String include) {
		this.include = include;
	}
	@Override
	public String toString() {
		return "TeriaDTO [accountNo=" + accountNo + ", amount=" + amount
				+ ", companyId=" + companyId + ", externalId=" + externalId
				+ ", include=" + include + ", name=" + name + ", phone="
				+ phone + ", postae=" + postae + ", postaeproduct="
				+ postaeproduct + ", productId=" + productId + ", profile="
				+ profile + ", region=" + region + ", seller=" + seller
				+ ", storeId=" + storeId + ", terminalId=" + terminalId
				+ ", ticket=" + ticket + ", trndate=" + trndate + ", trnno="
				+ trnno + ", trnresponse=" + trnresponse + ", trntelcel="
				+ trntelcel + ", trntime=" + trntime + ", validity=" + validity
				+ "]";
	}	
	
}
