package com.xius.ericsson.bs.integrationImpl;

import com.operator.integrations.InternalErrorCodes;
import com.xius.ericsson.bs.integration.EricssonRestInterfaceDelegate;
import com.xius.ericsson.bs.singletonClasses.EricssonBillingSystemConfigConstants;
import com.xius.tuxedo.jatmi.constants.AgentDTOConstants;
import com.xius.tuxedo.jatmi.dto.AltamiraAgentDTO;

//New Interfaces for Implementation of REQ-2247 by EMPID-2481 
public class EricssonRestInterfaceDelegateImpl implements EricssonRestInterfaceDelegate {

	@Override
	public AltamiraAgentDTO recharge(AltamiraAgentDTO altamiraAgentDTO) {
	//EricssonTopUpRecharge ericssonTopUpRecharge = new EricssonTopUpRecharge();
	 EricssonBillingSystemConfigConstants ericssonBillingSystemConfigConstants=  EricssonBillingSystemConfigConstants.getInstance();

		
	 altamiraAgentDTO.setValue(AgentDTOConstants.RESULT_STATUS, "failure");
	 altamiraAgentDTO.setValue(AgentDTOConstants.ERROR_NUMBER, ericssonBillingSystemConfigConstants.getSubEnqGeneralError());// need to set Error code
	 return altamiraAgentDTO;
				
			//ericssonTopUpRecharge.rechargeRequestRefil(altamiraAgentDTO);
	
	}

	@Override
	public AltamiraAgentDTO rechargeReversal(AltamiraAgentDTO altamiraAgentDTO) {
		EricssonReversal ericssonReversal = new EricssonReversal();
		return ericssonReversal.reversalRequestGeneralUpdate(altamiraAgentDTO);
	}

	@Override
	public AltamiraAgentDTO packetRecharge(AltamiraAgentDTO altamiraAgentDTO) {
		
		EricssonTopUpPacketRecharge ericssonTopUpPacketRecharge = new EricssonTopUpPacketRecharge();
		return ericssonTopUpPacketRecharge.packetRechargeRequestRefil(altamiraAgentDTO);

	}

	@Override
	public AltamiraAgentDTO packetReversal(AltamiraAgentDTO altamiraAgentDTO) {
		EricssonReversal ericssonReversal = new EricssonReversal();
		return ericssonReversal.reversalRequestGeneralUpdate(altamiraAgentDTO);
	}

	@Override
	public AltamiraAgentDTO subscriberEnquiry(AltamiraAgentDTO altamiraAgentDTO) {
		SubscriberInfoGeneralGet subscriberinfogeneralget = new SubscriberInfoGeneralGet();
		return subscriberinfogeneralget.subscriberGeneralGet(altamiraAgentDTO);
	}

	

}
