package com.operator.integrations.telefonica;

import java.util.HashMap;

import org.jpos.iso.ISOMsg;

import com.operator.integrations.Configuarations;

public class ISOResponse {

	public static HashMap<String, ISOMsg> storeresponse=new HashMap<String, ISOMsg>();
	static int timeOut=Integer.parseInt(Configuarations.config.getResponseTimeout());//30secs
	
	public static ISOMsg getResponse(String key)
	{
		ISOMsg response=null;
		
		for (int index=0; index<timeOut; index++) {
			
			if(storeresponse.containsKey(key))
			{
				response=storeresponse.get(key);
				
				storeresponse.remove(key);
				break;
			}else
				relax();
		}
		
		return response;
	}
	
	
	private static void relax()
	  {
	    try {
	      Thread.sleep(1000);
	    }
	    catch (InterruptedException e)
	    {
	    }
	  }
}
