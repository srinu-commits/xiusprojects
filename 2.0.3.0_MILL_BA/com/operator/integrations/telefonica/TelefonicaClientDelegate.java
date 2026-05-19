package com.operator.integrations.telefonica;

import java.util.Date;
import java.util.Properties;

import org.jpos.core.Configuration;
import org.jpos.core.SimpleConfiguration;
import org.jpos.iso.BaseChannel;
import org.jpos.iso.ISOMsg;
import org.jpos.iso.ISOPackager;
import org.jpos.iso.header.BaseHeader;
import org.jpos.iso.packager.GenericPackager;
import org.jpos.util.Logger;

import com.agent.utilities.ObjectUtility;
import com.operator.integrations.Configuarations;
import com.operator.integrations.OperatorInterfaceDelegate;
import com.operator.integrations.ResponseMapping;
import com.xius.tuxedo.jatmi.constants.AgentDTOConstants;
import com.xius.tuxedo.jatmi.dto.AltamiraAgentDTO;


public class TelefonicaClientDelegate implements OperatorInterfaceDelegate
{
	
	private static org.apache.log4j.Logger log = org.apache.log4j.Logger.getLogger(TelefonicaClientDelegate.class);
	public final static String FILE_SEPARATOR = System.getProperty("file.separator");


	public ISOPackager createPackager()
	{
		ISOPackager isoPackager = null;
		
		try{
			isoPackager=new GenericPackager(Configuarations.config.getPackagerPath());
		}catch(Exception ex)
		{ 
			ex.printStackTrace();
			log.debug("Error in parsing packager....");
		}
		
		return isoPackager;
	}
	/**
	 * @param packager
	 * @param configFileDTO
	 * @return
	 */
	public  BaseChannel createChannel()  {

		BaseChannel channel = null;
		ISOPackager packager=null;
		try
		{
				packager=createPackager();
				System.out.println(" CreateChannel() of ISOFormatMsgProcessor class ISOPackager::"+packager);

				String messageHeader = Configuarations.config.getMessageHeader();
				String hostAddress = Configuarations.config.getIpAddress();
				int portNumber = Integer.parseInt(Configuarations.config.getPort());
				System.out.println ("ISOMsg Log File Path : "+Configuarations.config.getIsoLogConfiguaration());

				 	if (messageHeader != null && messageHeader.trim().length() > 0)
				    {
					 	BaseHeader header=new BaseHeader(messageHeader.getBytes());
				    	channel = new ETXNACChannel(hostAddress, portNumber, packager,header.pack());
						System.out.println("ETXNACChannel created with messageHeader ");
				    }
				    else
				    {
				    	channel = new ETXNACChannel(hostAddress, portNumber, packager,null);
						System.out.println("ETXNACChannel created without messageHeader ");
				    }
				 
				 	

				 	Logger isoserverlogger = new Logger ();
					Properties properties = new Properties();
					properties.put("copies","1");//not implemented-max backup index
					properties.put("window",Configuarations.config.getIsoLogTimerValue());//timer in secs
					properties.put("file",Configuarations.config.getIsoLogConfiguaration());
					properties.put("maxsize",Configuarations.config.getIsoLogFileSize());// defalut-10MB if not configured 
					properties.put("timer",Configuarations.config.getIsoLogTimerEnabled());// Y-timer is enabled new file will be write based on 'window' config in secs.. 

					Configuration simpleConfiguration = new  SimpleConfiguration(properties);
					RotateLogListener log4JListener = new RotateLogListener();
					log4JListener.setConfiguration(simpleConfiguration);
					isoserverlogger.addListener(log4JListener);
				 
					
					channel.setLogger(isoserverlogger, "channel");
					System.out.println("listener added ");	


		}
		catch (Exception ex){
			System.out.println("Unable to create channel"+ex.getMessage());
			ex.printStackTrace();
		}

		return  channel;

	}
	
	@Override
	public AltamiraAgentDTO recharge(AltamiraAgentDTO altamiraAgentDTO) {
		// TODO Auto-generated method stub
		try
		{
			
			  ISORequest transTypeMapObject=Configuarations.config.getTransactionTypeRequestMappings().get(altamiraAgentDTO.getValue(AgentDTOConstants.TRANSTYPEID));
			  
			  if(transTypeMapObject!=null)
			  {
			ISOMsg recharge=ISOFormatMsgBuilder.buildRechargeRequest(altamiraAgentDTO);
			
			System.out.println(altamiraAgentDTO.getValue(AgentDTOConstants.TRANSID)+"::TransactionId*********Sending recahrge request************ Date"+new Date());

			altamiraAgentDTO=send(altamiraAgentDTO, recharge);
			
			
			if(Configuarations.config.isAutoReversalEnable())
			{
				if("101".equalsIgnoreCase(altamiraAgentDTO.getValue("ERROR_NUMBER")))//socket timeout
				{
					System.out.println("*********AutoReversal is Enabled*********");
					System.out.println("*********AutoReversal is initiated*********");
					
					ObjectUtility.service.execute(new ISOAutoReversal(altamiraAgentDTO));
					
				}
			}
			  }else
				  mapResponse(altamiraAgentDTO,"103");//socket timeout
			
		}catch(Exception ex)
		{
			System.out.println("Error occured in recahrge::"+ex.getMessage());

		}
		
		
		return altamiraAgentDTO;
	}
/*	@Override
	public AltamiraAgentDTO reversal(AltamiraAgentDTO altamiraAgentDTO) {
		// TODO Auto-generated method stub
		try
		{
			ISOMsg reversal=ISOFormatMsgBuilder.buildReversalRequest(altamiraAgentDTO);
			System.out.println(altamiraAgentDTO.getValue(AgentDTOConstants.TRANSID)+"::TransactionId*********Sending reversal request************ Date"+new Date());

			altamiraAgentDTO=send(altamiraAgentDTO, reversal);

		}catch(Exception ex)
		{
			System.out.println("Error occured in reversal::"+ex.getMessage());

		}
		
		return altamiraAgentDTO;
	}*/
	
	
	public AltamiraAgentDTO send(AltamiraAgentDTO altamiraAgentDTO,ISOMsg req)throws Exception
	{
		BaseChannel channel=null;
		ISOMsg response=null;
		try
		{
			channel=TelefonicaISOClient.getInstance().channel;
			
			if(checkConnection(channel))
			{
				System.out.println(altamiraAgentDTO.getValue(AgentDTOConstants.TRANSID)+"::TransactionId*********Sending request************ Date"+new Date());
				
				channel.send(req);
				
				response=ISOResponse.getResponse(req.getString(37));
				
				System.out.println(altamiraAgentDTO.getValue(AgentDTOConstants.TRANSID)+"::TransactionId*********received response************"+new Date()+"response::"+response);
				
				if(response==null)
				{
					mapResponse(altamiraAgentDTO,"101");//socket timeout
				}else
				{
					mapResponse(altamiraAgentDTO,response);
				}
				
			}else
				mapResponse(altamiraAgentDTO,"102");//Unable to connect billing system
			
			
		}catch(Exception e)
		{
			mapResponse(altamiraAgentDTO,"100");//Internal server Error
		}finally
		{
			System.out.println(altamiraAgentDTO.getValue(AgentDTOConstants.TRANSID)+"::TransactionId*********received response************"+new Date()+"response::"+response);
			System.out.println("Result Status::"+altamiraAgentDTO.getValue(AgentDTOConstants.RESULT_STATUS));
			System.out.println("Error Number::"+altamiraAgentDTO.getValue(AgentDTOConstants.ERROR_NUMBER));
			System.out.println("Error Description::"+altamiraAgentDTO.getValue(AgentDTOConstants.ERROR_DESC));

		}
		
		return altamiraAgentDTO;
	}
	
	private boolean checkConnection(BaseChannel channel)
	{
		boolean isConnected=false;
		try
		{
			System.out.println("*****Checking connection*******");
			if(channel!=null && channel.isConnected())
			{
				System.out.println("*****Connected*******");

				return true;
			}else
			{
				System.out.println("*****No Connection Available*******");
				TelefonicaISOClient.getInstance().getConnection();
				
				return channel.isConnected()?true:false;
			}
			
			
		}catch(Exception _ex)
		{
			_ex.printStackTrace();
		}
		
		return isConnected;
	}
	
	
	
	
	private AltamiraAgentDTO mapResponse(AltamiraAgentDTO altamiraAgentDTO, ISOMsg response)
	{
		String responseCode=response.getString(ISOFieldConstants.RESPONSE_CODE);
		String authorizationId=response.getString(ISOFieldConstants.AUTH_ID_RESPONSE);
		
		if(responseCode!=null)
		{
			mapResponse(altamiraAgentDTO,responseCode);
			altamiraAgentDTO.setValue(AgentDTOConstants.BILLING_SYSTEM_RECHARGE_TRANS_ID, authorizationId==null?"":authorizationId);
		
		} 
		   return altamiraAgentDTO;
	}
	
	
	private AltamiraAgentDTO mapResponse(AltamiraAgentDTO altamiraAgentDTO, String errorCode)
	{
		   ResponseMapping mapping=Configuarations.config.getResponsecodesMapping().get(errorCode);
		   
		   if("00".equalsIgnoreCase( mapping.getMappedResponseCode()))
		   		   altamiraAgentDTO.setValue(AgentDTOConstants.RESULT_STATUS, "Success");
		   else
			    altamiraAgentDTO.setValue(AgentDTOConstants.RESULT_STATUS, "failure");
		   
		   altamiraAgentDTO.setValue(AgentDTOConstants.ERROR_NUMBER, mapping.getMappedResponseCode());
		   altamiraAgentDTO.setValue(AgentDTOConstants.ERROR_DESC, mapping.getMappedResponseDescription());
		   altamiraAgentDTO.setValue(AgentDTOConstants.ERROR_MSG, mapping.getMappedResponseDescription());
		   
		   return altamiraAgentDTO;
	}
	@Override
	public AltamiraAgentDTO subscriberEnquiry(AltamiraAgentDTO altamiraAgentDTO) {
		// TODO Auto-generated method stub
		return null;
	}
	@Override
	public AltamiraAgentDTO packetRecharge(AltamiraAgentDTO altamiraAgentDTO) {
		// TODO Auto-generated method stub
		return null;
	}
	@Override
	public AltamiraAgentDTO packetReversal(AltamiraAgentDTO altamiraAgentDTO) {
		// TODO Auto-generated method stub
		return null;
	}
	@Override
	public AltamiraAgentDTO rechargeReversal(AltamiraAgentDTO altamiraAgentDTO) {
		// TODO Auto-generated method stub
		return null;
	}
	@Override
	public AltamiraAgentDTO rechargePartialReversal(AltamiraAgentDTO altamiraAgentDTO) {
		// TODO Auto-generated method stub
		return null;
	}
	


}
