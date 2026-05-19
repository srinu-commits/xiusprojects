package com.operator.integrations;

import com.xius.tuxedo.jatmi.dto.AltamiraAgentDTO;

public interface OperatorInterfaceDelegate {

	//Added for Millicom  Requirement REQ 2194
	public AltamiraAgentDTO recharge(AltamiraAgentDTO altamiraAgentDTO);
	public AltamiraAgentDTO rechargeReversal(AltamiraAgentDTO altamiraAgentDTO);
	public AltamiraAgentDTO packetRecharge(AltamiraAgentDTO altamiraAgentDTO);
	public AltamiraAgentDTO packetReversal(AltamiraAgentDTO altamiraAgentDTO);
	public AltamiraAgentDTO subscriberEnquiry(AltamiraAgentDTO altamiraAgentDTO);
	public AltamiraAgentDTO rechargePartialReversal(AltamiraAgentDTO altamiraAgentDTO);
	
}
