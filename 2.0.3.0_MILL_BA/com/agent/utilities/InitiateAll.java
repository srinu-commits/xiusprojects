package com.agent.utilities;


import java.rmi.Remote;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.rmi.server.RMIClientSocketFactory;
import java.rmi.server.UnicastRemoteObject;

import org.apache.log4j.Logger;
import org.apache.log4j.PropertyConfigurator;

import com.operator.integrations.BillingInterfaceDetails;
import com.operator.integrations.BillingInterfaceIdentifier;
import com.operator.integrations.Configuarations;
import com.operator.integrations.att.ATTConfigurations;
import com.operator.integrations.att.AutoReversalTimerTask;
import com.operator.integrations.microsafe.MicrosafeConfiguarations;
import com.operator.integrations.millicom.MillicomClientDelegate;
import com.operator.integrations.millicom.MillicomConfigurations;
import com.operator.integrations.rpm.RPMConfiguarations;
import com.operator.integrations.rpm.ValidateCredentialsTimerTask;
import com.operator.integrations.telefonica.TelefonicaClientConfiguarations;
import com.operator.integrations.telefonica.TelefonicaISOClient;
import com.operator.integrations.teria.TeriaConfigurations;
import com.operator.integrations.teria.ValidateTeriaTimerTask;
import com.xius.tuxedo.jatmi.constants.AltamiraAgentConstants;
import com.xius.tuxedo.jatmi.dto.AltamiraAgentDTO;
import com.xius.tuxedo.jatmi.rmi.AltamiraServiceRemote;
import com.xius.tuxedo.jatmi.socketfactory.AAClientSocketFactory;


public class InitiateAll
{
	private static Logger Log=Logger.getLogger(InitiateAll.class);
	
	
	public	static void main(String	args[])
	{
		RMIClientSocketFactory csf = null;
		try	{	 
			
				PropertyConfigurator.configureAndWatch(PropertiesReader.getValue("log4j.properties.path"));

				
				 if(args!=null && args.length>0 && "STOP".equalsIgnoreCase(args[0].trim()) )
				{
						Registry 			registry 				= null;
						Remote 				altamiraServiceRemote 	= null;
						AltamiraServiceRemote altarmiraStub = null;


						Log.info("Preparing for  Agent Shutdown......");
						registry 				= LocateRegistry.getRegistry(Integer.parseInt(PropertiesReader.getValue("AGENT_PORT")));
						altamiraServiceRemote 	= registry.lookup(AltamiraAgentConstants.ALTAMIRASERVICE);
						altarmiraStub 			= (AltamiraServiceRemote)altamiraServiceRemote;
						Log.info("Shutting down the Agent ......");

							try{
								altarmiraStub.serviceDisConnect();
								ObjectUtility.service.shutdown();
								JDBCConnection.close();
							}catch(java.rmi.UnmarshalException ex){
					}
							Log.info("Successfully  Agent is shutdown......");			
						
				}
				 else 
				{
				Log.info("***********************Starting Agent ********************");
				
				Log.info("RMI Socket factory  exported...");
				csf = new AAClientSocketFactory();
				
				com.xius.tuxedo.jatmi.rmi.AltamiraServiceImpl 	altamiraServiceImpl = new 	com.xius.tuxedo.jatmi.rmi.AltamiraServiceImpl();
				UnicastRemoteObject.exportObject(altamiraServiceImpl,0,csf, null);

					Log.info("Server started on RMI Port Number ......"+PropertiesReader.getValue("AGENT_PORT"));
				
				
				LocateRegistry.createRegistry(Integer.parseInt(PropertiesReader.getValue("AGENT_PORT")));
				Registry registry = LocateRegistry.getRegistry(Integer.parseInt(PropertiesReader.getValue("AGENT_PORT")));


			    registry.rebind(AltamiraAgentConstants.ALTAMIRASERVICE, altamiraServiceImpl);
					
				
				String filePath=PropertiesReader.getValue("OPERATOR_IDENTIFY_XMLFILE_PATH");
				
				Log.info("Loading BillingInterfaceDetails file path....."+filePath);

				BillingInterfaceIdentifier.interfacedetails=(BillingInterfaceDetails)ObjectUtility.XMLToObject(BillingInterfaceDetails.class,filePath);
				
				Log.info(" BillingInterfaceDetails ::"+BillingInterfaceIdentifier.interfacedetails);

					
					//loadATTConfigurations();
					
					//loadTelefonicaClientServices();
					
					//loadMicrosafeConfigurations();
					
					loadMillicomConfigurations();
					ObjectUtility.preLoadSaxParserInstance();// added by 2475
					
					//callMillicomService();// commented by 2475
					
					//loadRPMConfigurations();
					
					//loadTeriaConfigurations();
				
				}
			    
				 
        	}
		catch(Exception e)	{
			e.printStackTrace();
		}
	}
	
	private static  void callMillicomService() {
		AltamiraAgentDTO dto = prepareAltamiraObject();
		MillicomClientDelegate deligate = new MillicomClientDelegate();
		AltamiraAgentDTO altamiraAgentDTO =deligate.recharge(dto);
		System.out.println("Recharge Response:::"+altamiraAgentDTO.toString());
		AltamiraAgentDTO altamiraAgentDTO1 =deligate.subscriberEnquiry(dto);
		System.out.println("Sub Enq Response:::"+altamiraAgentDTO1.toString());
	}

	private static AltamiraAgentDTO prepareAltamiraObject() {
		
		AltamiraAgentDTO altamiraAgentDTO = new AltamiraAgentDTO();
		altamiraAgentDTO.setValue("TRANSTYPEID", "topup");
		altamiraAgentDTO.setValue("TRANSID", "34234123000001");
		altamiraAgentDTO.setValue("SUBSCRIBER_ID", "88613991");
		altamiraAgentDTO.setValue("PAYMENT_AMOUNT", "20");
		altamiraAgentDTO.setValue("CURRENCY", "USD");
		altamiraAgentDTO.setValue("TRANSTIME", "2020-03-17T01:00:00Z");
		altamiraAgentDTO.setValue("NO_OF_DAYS", "1");
		
		
		return altamiraAgentDTO;
	}

	private static void loadTelefonicaClientServices()
	{
		try
		{
			Log.info("******************Starting telefonica client iso services***********");
			
			String filePath=PropertiesReader.getValue("TELEFONICA_ISO_CONFIGUARATIONS_PATH");
			
			Log.info("Loading TelefonicaClientConfiguarations file path....."+filePath);
			Configuarations.config=(TelefonicaClientConfiguarations)ObjectUtility.XMLToObject(TelefonicaClientConfiguarations.class,filePath );
			Log.info("TelefonicaClientConfiguarations ....."+Configuarations.config);
			
			Log.info("******************Starting telefonica client iso services***********");

			TelefonicaISOClient.getInstance().start();

			
		}catch(Exception e)
		{
			Log.error("************Error While loadTelefonicaClientServices"+e.getMessage());
		}
		
	}
	
	private static void loadATTConfigurations()
	{		
		try
		{
		String filePath=PropertiesReader.getValue("ATT_CONFIGUARATIONS_XML_FILE_PATH");
		
		Log.info("Loading ATTConfigurations file path....."+filePath);
		
		Configuarations.attConfigurations=(ATTConfigurations)ObjectUtility.XMLToObject(ATTConfigurations.class, filePath);
		Log.info("ATTConfigurations::"+Configuarations.attConfigurations);

		if(Configuarations.attConfigurations.isAutoReversalEnable())
		{
		int timerPeriod=Integer.parseInt( Configuarations.attConfigurations.getAutoReversalTimerDuration());
		
		Log.info("*************Initiating AutoReversalTimer to ATT*********TimePeriod::"+timerPeriod+"::in secs");

		new TimerUtility(new AutoReversalTimerTask(),timerPeriod).processTimerTask();
		}

		}catch(Exception ex)
		{
			Log.error("************Error While loadATTConfigurations"+ex.getMessage());
		}
	}
	
	
	private static void loadMicrosafeConfigurations()
	{		
		try
		{
		String filePath=PropertiesReader.getValue("MICROSAFE_CONFIGUARATIONS_XML_FILE_PATH");
		
		Log.info("Loading MicrosafeConfigurations file path....."+filePath);
		
		Configuarations.microsafeConfiguarations=(MicrosafeConfiguarations)ObjectUtility.XMLToObject(MicrosafeConfiguarations.class, filePath);
		
		Log.info("MicrosafeConfigurations::"+Configuarations.microsafeConfiguarations);

	
		
		}catch(Exception ex)
		{
			Log.error("************Error While loadMicrosafeConfigurations"+ex.getMessage());
		}
	}
	
	private static void loadMillicomConfigurations()
	{		
		try
		{
		String filePath=PropertiesReader.getValue("MILLICOM_CONFIGUARATIONS_XML_FILE_PATH");
		
		Log.info("Loading MillicomConfigurations file path....."+filePath);
		
		Configuarations.millicomConfigurations=(MillicomConfigurations)ObjectUtility.XMLToObject(MillicomConfigurations.class, filePath);
		
		Log.info("MillicomConfigurations::"+Configuarations.millicomConfigurations);

	
		
		}catch(Exception ex)
		{
			Log.error("************Error While loadMicrosafeConfigurations"+ex.getMessage());
		}
	}
	
	
	private static void loadRPMConfigurations()
	{		
		try
		{
		String filePath=PropertiesReader.getValue("RPM_CONFIGUARATIONS_XML_FILE_PATH");
		
		Log.info("Loading RPMConfigurations file path....."+filePath);
		
		Configuarations.rpmConfiguarations=(RPMConfiguarations)ObjectUtility.XMLToObject(RPMConfiguarations.class, filePath);
		
		Log.info("RPMConfigurations::"+Configuarations.rpmConfiguarations);
		
		int timerPeriod=Integer.parseInt( Configuarations.rpmConfiguarations.getValidateCrendentialsTimerPeriod());
		
		Log.info("*************Initiating timer  requesting validateCredntials() to RPM*********TimePeriod::"+timerPeriod+"::in secs");

		new TimerUtility(new ValidateCredentialsTimerTask(),timerPeriod).processTimerTask();
		
		}catch(Exception ex)
		{
			Log.error("************Error While  loadRPMConfigurations"+ex.getMessage());
		}
	}
	
	private static void loadTeriaConfigurations()
	{		
		try
		{
		String filePath=PropertiesReader.getValue("TERIA_CONFIGUARATIONS_XML_FILE_PATH");
		
		Log.info("Loading Teria Configurations file path....."+filePath);
		
		Configuarations.teriaConfigurations=(TeriaConfigurations)ObjectUtility.XMLToObject(TeriaConfigurations.class, filePath);
		
		Log.info("TeriaConfigurations::"+Configuarations.teriaConfigurations);
		
		int timerPeriod=Integer.parseInt( Configuarations.teriaConfigurations.getValidateTicketTimerPeriod());
		
		Log.info("*************Initiating timer  requesting validateTicket() to Teria*********TimePeriod::"+timerPeriod+"::in secs");

		new TimerUtility(new ValidateTeriaTimerTask(),timerPeriod).processTimerTask();
		
		}catch(Exception ex)
		{
			Log.error("************Error While  loadRPMConfigurations"+ex.getMessage());
		}
	}
	
}

/************************** END OF PROGRAM SCRIPT ***************************/
