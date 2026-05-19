package com.operator.integrations.att;

import java.util.ArrayList;
import java.util.TimerTask;
import org.apache.log4j.Logger;
import com.agent.utilities.ObjectUtility;
import com.operator.integrations.OperatorsDataDAO;
import com.xius.tuxedo.jatmi.constants.AgentDTOConstants;
import com.xius.tuxedo.jatmi.dto.AltamiraAgentDTO;

public class AutoReversalTimerTask extends TimerTask{

		Logger log=Logger.getLogger(AutoReversalTimerTask.class);
	
	@Override
	public void run() {
		// TODO Auto-generated method stub
		log.info("***************Started AutoReversalTimerTask************");
		
		ArrayList<AltamiraAgentDTO> list=null;
		
		try
		{
			if(list!=null)
			{
		for(AltamiraAgentDTO rechargeDTO:list)
		{
			try
			{
			ObjectUtility.service.execute(new ATTClientDelegate(rechargeDTO));
			
			}catch(Exception ex)
			{
				log.info("***************Exception in AutoReversalTimerTask************"+ex.getMessage());

				new OperatorsDataDAO().updateATTAutoReversalData(rechargeDTO.getValue(AgentDTOConstants.TRANSID),rechargeDTO.getValue(AgentDTOConstants.ERROR_NUMBER),"R");


			}

		}
			}
		}catch(Exception ex){ex.printStackTrace();}
		log.info("***************end AutoReversalTimerTask************");

		
	}

}
