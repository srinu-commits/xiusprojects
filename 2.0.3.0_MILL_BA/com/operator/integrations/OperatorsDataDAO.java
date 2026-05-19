package com.operator.integrations;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Types;
import java.util.ArrayList;

import org.apache.log4j.Logger;

import com.agent.utilities.DBConnection;
import com.agent.utilities.ObjectUtility;
import com.xius.tuxedo.jatmi.constants.AgentDTOConstants;
import com.xius.tuxedo.jatmi.dto.AltamiraAgentDTO;

public class OperatorsDataDAO implements Runnable{

	private static Logger log=Logger.getLogger(OperatorsDataDAO.class);
	String[] operatorData=null;
	
	public OperatorsDataDAO(String... operatorData)
	{
		this.operatorData=operatorData;
	}
	
	public void save(String... operatorData)
	{
		Connection con=null;
		CallableStatement ctst=null;
		int index=0;
		try
		{
			log.info("**************Saving the operators data********"+((String[])operatorData)[0] );

			con=DBConnection.getConnection();

			oracle.sql.ArrayDescriptor arrayDesc1 = oracle.sql.ArrayDescriptor.createDescriptor("STR0128_TBLTYP", con);
			oracle.sql.ARRAY array1 = new oracle.sql.ARRAY(arrayDesc1,con,(String[])operatorData );//operator data

			ctst=con.prepareCall("{ ?= call pkg_recon_boznet.fn_write_recon_tbl(?,?,?) } ");
			
			ctst.registerOutParameter(++index, Types.VARCHAR);
			ctst.setArray(++index, array1);
			ctst.registerOutParameter(++index, Types.VARCHAR);
			ctst.registerOutParameter(++index, Types.VARCHAR);

			ctst.executeQuery();
			
			if(ctst.getInt(1)!=0)
			{
				log.info("Error Code::"+ctst.getString(3));
				log.info("Error Desc::"+ctst.getString(4));

			}else
				log.info("************successfully saved operators data**********");

			
		}catch(Exception e)
		{
			log.info("**************unable to save the operators data********"+operatorData);
			e.printStackTrace();
		}finally
		{
			DBConnection.closeConnection(ctst,con,"OperatorsDataDAO");

		}
		
	}
	public void updateATTAutoReversalData(String...autoreversaldata)
	{
		Connection con=null;
		CallableStatement ctst=null;
		int index=0;
		try
		{
			con=DBConnection.getConnection();
		
			log.info("**************updateATTAutoReversalData********TransactionId::"+autoreversaldata[0]);


			
			ctst=con.prepareCall("{ ? = call  pkg_recon_boznet.fn_att_rech_status_update(?,?,?,?,?) } ");
			
			ctst.registerOutParameter(++index, Types.VARCHAR);
			
			ctst.setString(++index, autoreversaldata[0]);
			ctst.setString(++index, autoreversaldata[1]);
			ctst.setString(++index, autoreversaldata[2]);
			ctst.registerOutParameter(++index, Types.VARCHAR);
			ctst.registerOutParameter(++index, Types.VARCHAR);
		
			ctst.executeQuery();
			
			if(ctst.getInt(1)!=0)
			{
				log.info("Error Code::"+ctst.getString(3));
				log.info("Error Desc::"+ctst.getString(4));

			}else
				log.info("************successfully updateATTAutoReversalData operators data***********TransactionId::"+autoreversaldata[0]);

			
		}catch(Exception e)
		{
			log.info("**************unable to updateATTAutoReversalData the operators data********");
			e.printStackTrace();
		}finally
		{
			DBConnection.closeConnection(ctst,con,"OperatorsDataDAO");

	}
	}
	
	
	public ArrayList<AltamiraAgentDTO>  getATTAutoReversalData()
	{
		Connection con=null;
		CallableStatement ctst=null;
		int index=0;
		AltamiraAgentDTO rechargeDTO=null;
		 ArrayList<AltamiraAgentDTO> list=null;
		 ResultSet result=null;
		try
		{
			con=DBConnection.getConnection();
		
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
				
				result=(ResultSet)ctst.getObject(4);
				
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

			}else
				log.info("************No ATT AutoReversalData Found**********");

			
		}catch(Exception e)
		{
			log.info("**************Unable to getATTAutoReversalData the operators data********");
			e.printStackTrace();
		}finally
		{
			DBConnection.closeConnection(result,ctst,con,"OperatorsDataDAO");

		}
	
		return list;
	}

	@Override
	public void run() {
		// TODO Auto-generated method stub
		try
		{
			++ObjectUtility.count;
		log.info("Thread::"+ObjectUtility.count);
		save(this.operatorData);
		}catch(Exception e)
		{
			e.printStackTrace();
		}finally
		{
			log.info("Thread::"+ObjectUtility.count+"::operation completed");
			--ObjectUtility.count;
		}
	}
	
}
