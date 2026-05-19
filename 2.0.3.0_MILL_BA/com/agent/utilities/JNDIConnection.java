package com.agent.utilities;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Types;
import java.util.ArrayList;
import java.util.Properties;

import javax.naming.Context;
import javax.naming.InitialContext;
import javax.rmi.PortableRemoteObject;
import javax.sql.DataSource;

import org.apache.log4j.Logger;

import com.xius.tuxedo.jatmi.constants.AgentDTOConstants;
import com.xius.tuxedo.jatmi.dto.AltamiraAgentDTO;


public class JNDIConnection {

	private static Logger log=Logger.getLogger(JNDIConnection.class);

	
	public static void main(String[] args)
	  {
	    Connection con = null;
	    Properties env = new Properties();

	    env.setProperty("java.naming.factory.initial", "org.jnp.interfaces.NamingContextFactory");
	    env.setProperty("java.naming.provider.url", "jnp://10.10.21.69:1299");
	    try
	    {
	      Context ctxt = new InitialContext(env);
	      Object datasource = ctxt.lookup("airersDS");

	      
          Object obj = PortableRemoteObject.narrow(datasource, DataSource.class);

          DataSource ds=(DataSource)obj;
          
	      con = ds.getConnection();
	      System.out.println(con+"Conenction " + con.getClass().getSimpleName());
	      
	      
			CallableStatement ctst=null;
			int index=0;
			AltamiraAgentDTO rechargeDTO=null;
			 ArrayList<AltamiraAgentDTO> list=null;
			 ResultSet result=null;
			
			
				log.info("**************fetching ATTAutoReversalData********");


				
				ctst=con.prepareCall("{ ? = call pkg_recon_boznet.fn_get_att_autorev_trans(?,?,?,?,?) } ");
			
				ctst.registerOutParameter(++index, Types.VARCHAR);

				ctst.setString(++index, null);
				ctst.setString(++index, null);
				ctst.registerOutParameter(++index, oracle.jdbc.OracleTypes.CURSOR);
				ctst.registerOutParameter(++index, Types.VARCHAR);
				ctst.registerOutParameter(++index, Types.VARCHAR);

				ctst.executeQuery();
				
				if(ctst.getInt(1)==0)
				{
					list=new ArrayList<AltamiraAgentDTO>();
					
					//result=(ResultSet)ctst.getObject(4);
					
					ResultSet f = (ResultSet) ctst.getObject(4);

					
					while(result!=null &&result.next())
					{
					rechargeDTO=new AltamiraAgentDTO();
					
					rechargeDTO.setValue(AgentDTOConstants.TRANSID, result.getString("c_trans_id"));
					rechargeDTO.setValue(AgentDTOConstants.SUBSCRIBER_ID, result.getString("c_subscirber_id"));
					rechargeDTO.setValue(AgentDTOConstants.MVNO, result.getString("c_carrier"));
					rechargeDTO.setValue(AgentDTOConstants.PAYMENT_AMOUNT, result.getString("c_amount"));
					rechargeDTO.setValue(AgentDTOConstants.RECHARGE_SESSION_ID, result.getString("c_session_id"));
					rechargeDTO.setValue(AgentDTOConstants.ERROR_NUMBER, result.getString("c_responsecode"));
					rechargeDTO.setValue(AgentDTOConstants.RETRY_COUNT, result.getString("c_retrycount"));

					list.add(rechargeDTO);
					
					log.info("************Fetched records::"+list.size());

					}
					
					log.info("************Fetched records::"+list);


				}else
					log.info("************No ATT AutoReversalData Found**********");
	      
			}
	    catch (Exception e) {
	      e.printStackTrace();
	    }
	  }
}
