package com.operator.integrations;

import org.apache.log4j.Logger;

import com.agent.utilities.ObjectUtility;

public class BillingInterfaceIdentifier {

	
	private static 	Logger 	log	= Logger.getLogger(BillingInterfaceIdentifier.class);
	
	public static BillingInterfaceDetails interfacedetails=null;

	public  static OperatorInterfaceDelegate getBillingDelegator(String interfaceName)
	{
		OperatorInterfaceDelegate serviceObj = null;
        
		if(interfacedetails!=null && interfacedetails.getBillinginterfaces()!=null)
		{
			String interfaceClass=interfacedetails.getBillinginterfaces().get(interfaceName)==null?interfacedetails.getBillinginterfaces().get("default"):interfacedetails.getBillinginterfaces().get(interfaceName);
			serviceObj=(OperatorInterfaceDelegate)ObjectUtility.createInstance(interfaceClass);
		}
		
		return serviceObj;
    }
}
