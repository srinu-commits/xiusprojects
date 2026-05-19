package com.operator.integrations.telefonica;

import java.util.Date;

import org.apache.log4j.Logger;
import org.jpos.iso.ISOMsg;

import com.xius.tuxedo.jatmi.constants.AgentDTOConstants;
import com.xius.tuxedo.jatmi.dto.AltamiraAgentDTO;

public class ISOAutoReversal implements Runnable{
	
	private static Logger log=Logger.getLogger(ISOAutoReversal.class);
	
	AltamiraAgentDTO altamiraAgentDTO=null;
	
	public ISOAutoReversal(AltamiraAgentDTO altamiraAgentDTO)
	{
		this.altamiraAgentDTO=altamiraAgentDTO;
	}
	@Override
	public void run() {
		// TODO Auto-generated method stub
		
		try
		{
			ISOMsg autoReversal=ISOFormatMsgBuilder.buildAutoReversalRequest(altamiraAgentDTO);
			
			System.out.println(altamiraAgentDTO.getValue(AgentDTOConstants.TRANSID)+"::TransactionId*********Sending reversal request************ Date"+new Date());
			altamiraAgentDTO=new TelefonicaClientDelegate().send(altamiraAgentDTO, autoReversal);
			
		}catch(Exception _ex)
		{
			_ex.printStackTrace();
		}
		
	}

}
