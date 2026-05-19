package com.agent.utilities;

import java.util.Timer;
import java.util.TimerTask;
import org.apache.log4j.Logger;


/*
 * By using this class we can schedule anytype timer task
 */

public class TimerUtility {

	static 	Logger Log	= Logger.getLogger(TimerUtility.class);

	int timePeriod=0;//time period gap 
	TimerTask timerTask=null;
	
	public TimerUtility(TimerTask timerTask,int timePeriod)
	{
		this.timePeriod=timePeriod;
		this.timerTask=timerTask;
	}
	
	public  void processTimerTask() 
	{
		Timer timer  = null;
		try {
				System.out.println("Initiating "+timerTask.getClass().getSimpleName()+" Time Period::"+timePeriod+"Secs");
				timer  = new Timer();
				
				timer.scheduleAtFixedRate (timerTask, new java.util.Date(), timePeriod*1000);
				System.out.println("********************Started timer "+timerTask.getClass().getSimpleName()+"****************************");

			
		} catch(Exception e) {
			System.out.println("Exception in  "+timerTask.getClass()+" job will not run");
			e.printStackTrace();
		}
    }
}
