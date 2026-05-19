package com.agent.utilities;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;

import javax.naming.Context;
import org.apache.log4j.Logger;


public class DBConnection
{
	static Logger Log	= Logger.getLogger(DBConnection.class);

	public static Context ctxt;
   
	public DBConnection(){};
	

	/**
	 * @param Nothing
	 * @return Connection		 Database connection
	 * Reader AttributeReader Class to get Driver / URL / Username/ Password
	 * These 4 Paramters are defined in PoolBundle.properties file.
	 */
    public static Connection getConnection()
    {
    	Connection con=null;

        try
        {
			
			con = JDBCConnection.getConnection();
        }
        catch(Exception exception)
        {
        	exception.printStackTrace();
  			Log.error("Exception in DBConnection:getConnection()=>"+
  					exception.getMessage() );
        }

        return con;
    }

    
    /**
	 * @param  Nothing
	 * @return Nothing
	 * This static method closes the airada pool connection
	 */
    public static void closeDBConnection(Connection con,String BEAN_NAME)
    {
		try
		{
			if(con != null)
				con.close();
		}
		catch(Exception exception)
		{
			exception.printStackTrace();
  			Log.error("Exception in DBConnection::closeDBConnection(Connection con,String BEAN_NAME)=>"+
  					exception.getMessage());
		}
	}

	/**
	* This is a public method used to get close connection
	*
	* @param  	ResultSet rs
	* @param 	PreparedStatement pstmt
	* @param 	ConnectionConstants con
	* @param	String BEAN_NAME used for writing bean class name in error.txt file
	* @return	nothing
	*/
	public static void closeConnection(	ResultSet rs,
								 		PreparedStatement pstmt,
								 		Connection con,
								 		String	BEAN_NAME)
	{
		try
		{
			if(rs!=null)
				rs.close();
			if(pstmt!=null)
				pstmt.close();
			if(con!=null)
				con.close();
		}
		catch(Exception e)
		{
			e.printStackTrace();
  			Log.error("Exception in DBConnection::closeConnection(ResultSet rs,PreparedStatement pstmt,Connection con,String BEAN_NAME)=>"+
  					e.getMessage());
		}
	}

	/**
	* This is a public method used to get close connection
	*
	* @param  	ResultSet rs
	* @param 	Statement stmt
	* @param 	ConnectionConstants con
	* @param	String BEAN_NAME used for writing bean class name in error.txt file
	* @return	nothing
	*/
	public static void closeConnection(	ResultSet rs,
										Statement stmt,
										Connection con,
										String	BEAN_NAME)
	{
		try
		{
			if(rs!=null)
				rs.close();
			if(stmt!=null)
				stmt.close();
			if(con!=null)
				con.close();
		}
		catch(Exception e)
		{
			e.printStackTrace();
  			Log.error("Exception in DBConnection::closeConnection(ResultSet rs,Statement stmt,Connection con,String BEAN_NAME)=>"+
  					e.getMessage());
		}
	}

	/**
	* This is a public method used to get close connection
	*
	* @param 	PreparedStatement pstmt
	* @param 	ConnectionConstants con
	* @param	String BEAN_NAME used for writing bean class name in error.txt file
	* @return	nothing
	*/
	public static void closeConnection(	PreparedStatement pstmt,
										Connection con,
										String	BEAN_NAME)
	{
		try
		{
			if(pstmt!=null)
				pstmt.close();
			if(con!=null)
				con.close();
		}
		catch(Exception e)
		{
			e.printStackTrace();
  			Log.error("Exception in DBConnection::closeConnection(PreparedStatement pstmt,Connection con,String BEAN_NAME)=>"+
  					e.getMessage());
		}
	}

	/**
	* This is a public method used to get close connection
	*
	* @param 	Statement stmt
	* @param 	ConnectionConstants con
	* @param	String BEAN_NAME used for writing bean class name in error.txt file
	* @return	nothing
	*/
	public static void closeConnection(	Statement stmt,
										Connection con,
										String	BEAN_NAME)
	{
		try
		{
			if(stmt!=null)
				stmt.close();
			if(con!=null)
				con.close();
		}
		catch(Exception e)
		{
			e.printStackTrace();
  			Log.error("Exception in DBConnection::closeConnection(Statement stmt,Connection con,String BEAN_NAME)=>"+
  					e.getMessage());
		}
	}

	/**
	* This is a public method used to get close connection
	*
	* @param 	Statement stmt
	* @param	String BEAN_NAME used for writing bean class name in error.txt file
	* @return	nothing
	*/
	public static void closeConnection(	Statement stmt,
										String	BEAN_NAME)
	{
		try
		{
			if(stmt!=null)
				stmt.close();
		}
		catch(Exception e)
		{
			e.printStackTrace();
  			Log.error("Exception in DBConnection::closeConnection(Statement stmt,String BEAN_NAME)=>"+
  					e.getMessage());
		}
	}

	/**
	* This is a public method used to get close connection
	*
	* @param 	PreparedStatement pstmt
	* @param	String BEAN_NAME used for writing bean class name in error.txt file
	* @return	nothing
	*/
	public static void closeConnection(	PreparedStatement pstmt,
										String	BEAN_NAME)
	{
		try
		{
			if(pstmt!=null)
				pstmt.close();
		}
		catch(Exception e)
		{
			e.printStackTrace();
  			Log.error("Exception in DBConnection::closeConnection(PreparedStatement pstmt,String BEAN_NAME)=>"+
  					e.getMessage());
		}
	}

	/**
	* This is a public method used to get close connection
	*
	* @param 	ResultSet rs
	* @param	String BEAN_NAME used for writing bean class name in error.txt file
	* @return	nothing
	*/
	public static void closeConnection(	ResultSet rs,
										String	BEAN_NAME)
	{
		try
		{
			if(rs != null)
				rs.close();
		}
		catch(Exception e)
		{
			e.printStackTrace();
  			Log.error("Exception in DBConnection::closeConnection(ResultSet rs,String BEAN_NAME)=>"+
  					e.getMessage());
		}
	}


   /**
	* This is a public method used to get close connection
	*
	* @param 	CallableStatement cstmt
	* @param	String BEAN_NAME used for writing bean class name in error.txt file
	* @return	nothing
	*/
	public static void closeConnection(	CallableStatement cstmt,
										String	BEAN_NAME)
	{
		try
		{
			if(cstmt!=null)
				cstmt.close();
		}
		catch(Exception e)
		{
			e.printStackTrace();
  			Log.error("Exception in DBConnection::closeConnection(CallableStatement cstmt,String BEAN_NAME)=>"+
  					e.getMessage());
		}
	}

	/**
	* This is a public method used to get close connection
	*
	* @param  	ResultSet rs
	* @param 	CallableStatement stmt
	* @param 	ConnectionConstants con
	* @param	String BEAN_NAME used for writing bean class name in error.txt file
	* @return	nothing
	*/
	public static void closeConnection(	ResultSet rs,
										CallableStatement cstmt,
										Connection con,
										String	BEAN_NAME)
	{
		try
		{
			if(rs!=null)
				rs.close();
			if(cstmt!=null)
				cstmt.close();
			if(con!=null)
				con.close();
		}
		catch(Exception e)
		{
			e.printStackTrace();
  			Log.error("Exception in DBConnection::closeConnection(ResultSet rs,CallableStatement cstmt,Connection con,String BEAN_NAME)=>"+
  					e.getMessage());
		}
	}

}

//**************END OF PROGRAM SCRIPT ****************************************
