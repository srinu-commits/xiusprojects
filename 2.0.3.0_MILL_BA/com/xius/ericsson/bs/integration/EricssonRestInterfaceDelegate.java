package com.xius.ericsson.bs.integration;

import com.xius.tuxedo.jatmi.dto.AltamiraAgentDTO;

// New Interfaces for Implementation of REQ-2247 by EMPID-2481 
public interface EricssonRestInterfaceDelegate {
	public AltamiraAgentDTO recharge(AltamiraAgentDTO altamiraAgentDTO);

	public AltamiraAgentDTO rechargeReversal(AltamiraAgentDTO altamiraAgentDTO);

	public AltamiraAgentDTO packetRecharge(AltamiraAgentDTO altamiraAgentDTO);

	public AltamiraAgentDTO packetReversal(AltamiraAgentDTO altamiraAgentDTO);

	public AltamiraAgentDTO subscriberEnquiry(AltamiraAgentDTO altamiraAgentDTO);


}
