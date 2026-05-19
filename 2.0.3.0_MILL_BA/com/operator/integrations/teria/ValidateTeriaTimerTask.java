package com.operator.integrations.teria;

import java.util.TimerTask;

import org.apache.log4j.Logger;

public class ValidateTeriaTimerTask extends TimerTask{

		Logger log=Logger.getLogger(ValidateTeriaTimerTask.class);
	
	@Override
	public void run() {
		// TODO Auto-generated method stub
		TeriaClientDelegate client=new TeriaClientDelegate();		
		client.login();
		
	}

}
