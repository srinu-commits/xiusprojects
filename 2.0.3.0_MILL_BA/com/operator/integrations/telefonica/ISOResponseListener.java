package com.operator.integrations.telefonica;

import org.jpos.iso.BaseChannel;
import org.jpos.iso.ISOMsg;

public class ISOResponseListener implements Runnable{
	
	
	
	
	public void  storeResponse()
	{
		BaseChannel channel=TelefonicaISOClient.getInstance().channel;
		
		System.out.println("*************ISO reposne listenener started**********");
		while(channel.isConnected())
		{
			
			if(channel!=null && channel.isConnected())
			{
				try
				{
					ISOMsg response=channel.receive();
					
					if(response!=null && !"0810".equals(response.getMTI()))
						ISOResponse.storeresponse.put(response.getString(37), response);//key is RRN
				}catch(Exception ex)
				{
					ex.printStackTrace();
				}
			}
			
		}
	}



	@Override
	public void run() {
		// TODO Auto-generated method stub
		storeResponse();
	}

}
