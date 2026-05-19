package com.operator.integrations;

import java.util.HashMap;

import javax.xml.bind.annotation.XmlRootElement;

@XmlRootElement
public class BillingInterfaceDetails {

	private HashMap<String, String> billinginterfaces;

	public HashMap<String, String> getBillinginterfaces() {
		return billinginterfaces;
	}

	public void setBillinginterfaces(HashMap<String, String> billinginterfaces) {
		this.billinginterfaces = billinginterfaces;
	}

	@Override
	public String toString() {
		return "BillingInterfaceDetails [billinginterfaces="
				+ billinginterfaces + "]";
	}
	
	
}
