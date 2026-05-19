package com.operator.integrations.att;

import org.apache.log4j.Logger;

public class Logout implements Runnable{
	
	static Logger log=Logger.getLogger(Logout.class);

	 WSTDSTSoapStub attstub=null;
	 String sessionId=null;
	 String transactionId=null;
	
	 public Logout(WSTDSTSoapStub attstub,String sessionId,String transactionId)
	 {
		 this.attstub=attstub;
		 this.sessionId=sessionId;
		 this.transactionId=transactionId;
	 }
	
	@Override
	public void run() {
		// TODO Auto-generated method stub
		
		try
		{
			log.info("Calling Logout service SessionId::"+sessionId+"TransactionId::"+transactionId);
			if(attstub!=null)
			{
				attstub.LGF(sessionId);
				log.info("logout successful");

			}
		}catch(Exception ex)
		{
			log.error("Error Occured While Processing Logut Service::"+ex.getMessage());
		}
	
		
	}

}
