package com.operator.integrations.telefonica;

import java.util.Timer;
import java.util.TimerTask;
import org.jpos.util.DefaultTimer;


class ReschedulableTimer extends Timer {
	private static org.apache.log4j.Logger logger	= org.apache.log4j.Logger.getLogger(ReschedulableTimer.class);

	  private Runnable task;
	  private TimerTask timerTask;

	  private void schedule(Runnable runnable, long delay) {
	    task = runnable;
	    timerTask = new TimerTask() {
	    	
	    public void run() {
	    	task.run(); }
	    };
	    DefaultTimer.getTimer().scheduleAtFixedRate(timerTask,0,delay);        
	  }

	  public void reschedule(Runnable runnable, long delay) {
		  if(timerTask!=null)
		  {
			  logger.info("ReSchedule  called...");
			  timerTask.cancel();
			  timerTask = new TimerTask() {
			    	public void run() { 
			    		task.run();
			    	}
			  		};
		    DefaultTimer.getTimer().scheduleAtFixedRate(timerTask,0,delay);  
		  }else
		  {			 
			  System.out.println("Schedule  called...");

			  schedule(runnable, delay);
		  }
	  }

}
	

