package com.operator.integrations.rpm;

import java.util.TimerTask;

import org.apache.log4j.Logger;

public class ValidateCredentialsTimerTask extends TimerTask{

		Logger log=Logger.getLogger(ValidateCredentialsTimerTask.class);
	
	@Override
	public void run() {
		// TODO Auto-generated method stub
		RPMClientDelegate client=new RPMClientDelegate();
		
		client.validateCredentials();
		
	}

}
