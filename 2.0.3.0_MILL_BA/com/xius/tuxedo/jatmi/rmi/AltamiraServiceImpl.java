package com.xius.tuxedo.jatmi.rmi;

import java.rmi.RemoteException;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

import org.apache.log4j.Logger;

import com.agent.utilities.PropertiesReader;
import com.operator.integrations.BillingInterfaceIdentifier;
import com.operator.integrations.OperatorInterfaceDelegate;
import com.operator.integrations.telefonica.TelefonicaISOClient;
import com.xius.ericsson.bs.integration.EricssonRestInterfaceDelegate;
import com.xius.ericsson.bs.integrationImpl.EricssonRestInterfaceDelegateImpl;
import com.xius.ericsson.bs.singletonClasses.EricssonBillingSystemConfigConstants;
import com.xius.tuxedo.jatmi.constants.AgentDTOConstants;
import com.xius.tuxedo.jatmi.constants.AltamiraAgentConstants;
import com.xius.tuxedo.jatmi.dto.AltamiraAgentDTO;


public class AltamiraServiceImpl implements AltamiraServiceRemote
{
	private static 	Logger 	log	 = Logger.getLogger(AltamiraServiceImpl.class);

	public AltamiraAgentDTO serviceConnection(AltamiraAgentDTO altamiraAgentDTO, String reqType) throws RemoteException {
		
		String systemNm = null;
		String transId = altamiraAgentDTO.getValue(AgentDTOConstants.TRANSID);
		log.info(transId + ":" + reqType + " AltamiraServiceImpl.serviceConnection() Start ");
		String reqInitTime = altamiraAgentDTO.getValue(AgentDTOConstants.AGENT_REQ_INITIATED_TIME_IN_PM);
		long PmReqInitTime = Long.valueOf((reqInitTime != null && reqInitTime.trim().length() > 0) ? reqInitTime.trim() : "0");
		log.info(reqType + " : PmReqInitTime ==> " + PmReqInitTime + "  Total Time Taken to Land PM Req in Agent ===> " + (System.currentTimeMillis() - PmReqInitTime) + " milli seconds");
		long startTime = System.currentTimeMillis();
		OperatorInterfaceDelegate operatorInterfaceDelegate=null;
		//New Interfaces for Implementation of REQ-2247 by EMPID-2481
		EricssonRestInterfaceDelegate ericssonRestInterfaceDelegate = null;
		log.info("altamiraAgentDTO FROM PM APPLICATION ======>" + altamiraAgentDTO.toString());
		try {
			systemNm = altamiraAgentDTO.getValue(AgentDTOConstants.SYSTEM_TYPE);
			
			log.info(transId + ":" + reqType + " AltamiraServiceImpl.serviceConnection() Start SYSTEM_TYPE=====>>>" + systemNm);
			log.info(transId + ":" + reqType + " AltamiraServiceImpl.serviceConnection() Start INTERFACE_NAME=====>>>" + altamiraAgentDTO.getValue(AgentDTOConstants.INTERFACE_NAME));
	
			log.info("PLANENAME:::"+altamiraAgentDTO.getValue(AgentDTOConstants.PLANENAME));
					operatorInterfaceDelegate=BillingInterfaceIdentifier.getBillingDelegator(altamiraAgentDTO.getValue(AgentDTOConstants.INTERFACE_NAME));
					ericssonRestInterfaceDelegate = new EricssonRestInterfaceDelegateImpl();
					EricssonBillingSystemConfigConstants ericssonBillingSystemConfigConstants=  EricssonBillingSystemConfigConstants.getInstance();
					
					// Based on Configuration 'Y' value The New Billing System will Connected. 
					if (ericssonBillingSystemConfigConstants.getERICSSION_BILLING_SYSTEM_ENABLED().equals("Y")){
						if(AltamiraAgentConstants.TOPUP.equalsIgnoreCase(reqType))
						{
							log.info("Ericsson TOPUP Service");
							altamiraAgentDTO=ericssonRestInterfaceDelegate.recharge(altamiraAgentDTO);
							//temp
						}
						else if(AltamiraAgentConstants.TOPUP_REV.equalsIgnoreCase(reqType)||AltamiraAgentConstants.ASYNCH_TOPUP_REV.equalsIgnoreCase(reqType))
						{
							
							log.info("Ericsson TOPUP Reversal Service");
							altamiraAgentDTO=ericssonRestInterfaceDelegate.rechargeReversal(altamiraAgentDTO);
						
						}
						else if(AltamiraAgentConstants.SERVICE_ACCOUNT_INQUIRY.equalsIgnoreCase(reqType) || AltamiraAgentConstants.PACKET_ENQ.equalsIgnoreCase(reqType))
						{
							log.info("Ericsson Subscriber Enqquiry Service");
							altamiraAgentDTO=ericssonRestInterfaceDelegate.subscriberEnquiry(altamiraAgentDTO);
						}else if(AltamiraAgentConstants.PACKET_REC.equalsIgnoreCase(reqType))
						{
							log.info("Ericsson PACKET Recharge Service");
							altamiraAgentDTO=ericssonRestInterfaceDelegate.packetRecharge(altamiraAgentDTO);
						}
						else {
							log.info("Ericsson Appropriate service not found");
						}
						
					} else {
					altamiraAgentDTO.setValue(AgentDTOConstants.TRANSTYPEID, reqType);
					if(AltamiraAgentConstants.TOPUP.equalsIgnoreCase(reqType))
					{
						log.info("TOPUP Service");
						altamiraAgentDTO=operatorInterfaceDelegate.recharge(altamiraAgentDTO);
					}
					else if(AltamiraAgentConstants.TOPUP_REV.equalsIgnoreCase(reqType)||AltamiraAgentConstants.ASYNCH_TOPUP_REV.equalsIgnoreCase(reqType))
					{
						
						if(altamiraAgentDTO.getValue(AgentDTOConstants.PLANENAME).equalsIgnoreCase("Y")) {
							log.info("TOPUP Partial Reversal Service");
							altamiraAgentDTO=operatorInterfaceDelegate.rechargePartialReversal(altamiraAgentDTO);

						}else {
						log.info("TOPUP Reversal Service");
						altamiraAgentDTO=operatorInterfaceDelegate.rechargeReversal(altamiraAgentDTO);
					}
					}
					else if(AltamiraAgentConstants.SERVICE_ACCOUNT_INQUIRY.equalsIgnoreCase(reqType) || AltamiraAgentConstants.PACKET_ENQ.equalsIgnoreCase(reqType))
					{
						log.info("Subscriber Enqquiry Service");
						altamiraAgentDTO=operatorInterfaceDelegate.subscriberEnquiry(altamiraAgentDTO);
					}else if(AltamiraAgentConstants.PACKET_REC.equalsIgnoreCase(reqType))
					{
						log.info("PACKET Recharge Service");
						altamiraAgentDTO=operatorInterfaceDelegate.packetRecharge(altamiraAgentDTO);
					}
					else {
						log.info("Appropriate service not found");
					}
					}
					
					log.info(transId + ":" + reqType + " AltamiraServiceImpl.serviceConnection() Start CLASS_NAME=====>>>" + operatorInterfaceDelegate);

		} catch (Exception exp) {
			exp.printStackTrace();
			log.error(transId + ":" + reqType + " Exception in serviceConnection(String request) of AltamiraServiceConnector class :: ");
		} finally {
			log.info(transId + " : Total time duration with in JATMI Agent " + (System.currentTimeMillis() - startTime) + "milli seconds");
		}

		log.info(transId + ":" + reqType + " AltamiraServiceImpl.serviceConnection() End ");
		return altamiraAgentDTO;
	}
	

	public void serviceDisConnect()
	{

		try
		{
			log.info("***********************Stopping Agent ********************");

			log.info("Shutting down the Agent");
			System.out.println("RMI Port Number ......"+PropertiesReader.getValue("AGENT_PORT"));

			Registry registry = LocateRegistry.getRegistry(Integer.parseInt(PropertiesReader.getValue("AGENT_PORT")));

			if(registry != null)
			{
				registry.unbind(AltamiraAgentConstants.ALTAMIRASERVICE);
				TelefonicaISOClient.getInstance().terminateAll();
				log.info("About to halt the JVM............");
				System.exit(0);
			}
			log.info("***********************Stoped Agent Successful********************");
		}
		catch(Exception _ex)
		{
			log.error("Exception while terminating the RMI registry>>>>>>> "+_ex.toString());
		}
	}

	
}
