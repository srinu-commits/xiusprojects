package com.operator.integrations.telefonica;

import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.apache.log4j.Logger;
import org.jpos.iso.BaseChannel;
import org.jpos.iso.ISOField;
import org.jpos.iso.ISOMsg;
import org.jpos.iso.ISOPackager;

import com.operator.integrations.Configuarations;


public class TelefonicaISOClient {
	
	private static Logger log=Logger.getLogger(TelefonicaISOClient.class);
	
	public BaseChannel channel=null;
	public ISOPackager packager=null;
	private static TelefonicaISOClient logonEchoHandler=null;
	public static boolean  firsTime=true;
	ReschedulableTimer rescheduleTimer= new ReschedulableTimer();
	EchoService  echoService=null;
	long echoRequestDelay=0;
    Thread muxThread=null;
	private TelefonicaISOClient(){}
	
	public synchronized static  TelefonicaISOClient getInstance()
	{
		if(logonEchoHandler==null)
			TelefonicaISOClient.logonEchoHandler=new TelefonicaISOClient();
		
		return TelefonicaISOClient.logonEchoHandler;
	}
	
	
	public void start()
	{
		try
		{		terminateAll();
				TelefonicaClientDelegate isoFormatMsgProcessor=new TelefonicaClientDelegate();
				
				echoRequestDelay=Long.parseLong(Configuarations.config.getEchoTimeInterval())*1000;
				log.info("echoRequestDelay  ..."+echoRequestDelay+"::in milli secs");
				log.info("TelefonicaISOClient creating the Channel ...");
				channel = isoFormatMsgProcessor.createChannel();
				log.info("Created  Channel ..."+channel);
				
				log.info("Initiating the Connection...");
						
				new Thread(new Connection()).start();
		        
		}catch(Exception ex)
		{
			log.info("Exception Occured while starting the LogonEcho Mechanism..");
			
			ex.printStackTrace();
		}
	}
	
	
	
	 class Connection implements Runnable
	{	
		  public void run()
		  {	
			  while(true){
				  try{
						if(!channel.isConnected())
						{
							getConnection();
								
						}
				  }catch(Exception e){e.printStackTrace();}
				  finally
				  {
					  relax();
				  }
					}
			
		  }
	}
	
	 private void relax()
	  {
	    try {
	      Thread.sleep(5000);
	    }
	    catch (InterruptedException e)
	    {
	    }
	  }
	public class EchoService implements Runnable
	{	

		  public void run()
		  {	
			  log.info("EchoService called At::"+new Date());
			  
			  sendEchoRequest();
			
		  }
	}
	private  void sendEchoRequest()
	{
			try
			{
			
			if(channel!=null && channel.isConnected())
			{

				ISOMsg  reqMsg=new ISOMsg();
				
				reqMsg.setMTI("0800");
				reqMsg.set(7,new SimpleDateFormat("MMddhhmmss").format(new Date()));
				reqMsg.set(11, ISOUtility.generateNumber(6));
				reqMsg.set(new ISOField(ISOFieldConstants.ACQUIRING_INSTITUION_ID,Configuarations.config.getAcquiringInstitutionId()));

				
				if(TelefonicaISOClient.firsTime)
				{
			        reqMsg.set(70, "001");
			        TelefonicaISOClient.firsTime=!TelefonicaISOClient.firsTime;
				}else
					reqMsg.set(70, "301");
								
				
					log.info("Sending Echo Request At::"+new Date()+"::For Channel::"+((BaseChannel)channel).getHost());
					
					
					if(channel!=null && channel.isConnected())
					{
						channel.send(reqMsg);

					}else
						log.info("InActive Connection....");

				}else
					log.info("Unable to send Echo Request due to No Active Connection....");

				
				
			}catch(Exception _ex)
			{
				log.info("Exception ocured while processing Echo Sending Request::"+_ex.getMessage());
				
			}
			
			
	}
	
	public void  rescheduleTimer()
	{
		synchronized (this.rescheduleTimer) {
		 if(rescheduleTimer!=null)
			   rescheduleTimer.reschedule(echoService, echoRequestDelay);
		}
	}
	
	
	public void terminateAll()
	{
		try
		{
			log.info("Terminating All Connections And Threads.....");
			
			if(channel!=null && channel.isConnected())
				channel.disconnect();
			
		
		}catch(Exception e)
		{
			log.info("Exception while Terminating Connections And Threads::"+e.getMessage());

		}
	}

	public synchronized void getConnection()
	{
			
			synchronized (channel) {
				
				if(channel!=null && !channel.isConnected()){
					
				log.info("Trying to establish connection...");
				try
				{
					TelefonicaISOClient.firsTime=true;
					channel.connect();
					log.info("Connection Establihed successful..."+channel.isConnected());
	
					new Thread(new ISOResponseListener()).start();
				   
					//echo service Timer	echoServiceTimer
					if(Configuarations.config.isEnableLogonEcho())
					{ 
						   if(rescheduleTimer!=null)
							   rescheduleTimer.reschedule(new EchoService(), echoRequestDelay);
					}
				}catch(IOException io)
				{
					log.info("*******Unable to Connect*********");
				}finally
				{
					log.info("Connection Establihed..."+channel.isConnected());
	
				}
				
			}
			
		}
		
		
	}

}
