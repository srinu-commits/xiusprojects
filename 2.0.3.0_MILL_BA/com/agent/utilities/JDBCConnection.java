package com.agent.utilities;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Date;
import oracle.jdbc.pool.OracleConnectionCacheManager;
import oracle.jdbc.pool.OracleConnectionPoolDataSource;

import org.apache.log4j.Logger;

public class JDBCConnection {
    private final  static String CACHE_NAME = "JDBCConnection";
	static Logger Log	= Logger.getLogger(JDBCConnection.class);

    private  static OracleConnectionPoolDataSource ods = null;
    private static  JDBCConnectionPool poolMgr = null;

        static {
            Log.info("OracleConnectionPoolDataSource Initialization");
            try {
                ods = new OracleConnectionPoolDataSource();
                ods.setURL(PropertiesReader.getValue("URL"));
                ods.setUser(PropertiesReader.getValue("USER_NAME"));
                ods.setPassword(PropertiesReader.getValue("PASS_WORD"));
                
                poolMgr = new JDBCConnectionPool(ods, Integer.parseInt(PropertiesReader.getValue("MAX_CONNECTIONS")));

            }
            catch (Exception e) {
                e.printStackTrace();
            }
        }

    /**
     * private constructor for static class
     */
    private JDBCConnection() { }

    public static Connection getConnection() throws SQLException {
      return getConnection("env .unspecified");
    }


    public static Connection getConnection(String env)
       throws SQLException
    {
    	Connection con=null;
    	Log.info("Getting a connection");
      if (ods == null) {
          throw new SQLException("OracleDataSource is not Intialized.");
      }
      con=poolMgr.getConnection();
      
		Log.info("Acquired Connection="+con+"Date::"+new Date());

     //listCacheInfos();
      return con ;
    }

    public static void close() throws SQLException{
      if (ods != null ) {
          ods.close();
      }
    }

    public static void listCacheInfos() throws SQLException{
      OracleConnectionCacheManager occm =
          OracleConnectionCacheManager.getConnectionCacheManagerInstance();
      Log.info
          (occm.getNumberOfAvailableConnections(CACHE_NAME)
              + " connections are available in cache " + CACHE_NAME);
      Log.info
          (occm.getNumberOfActiveConnections(CACHE_NAME)
              + " connections are active");

    }
    
    public static void main(String args[])
    {
    	
    	ArrayList<Connection> list=new ArrayList<Connection>();
    	for(int i=0;i<100;i++)
    	{
    		Connection con=null;
    		
    			try {
    				Log.info("******************************************");

    				con=JDBCConnection.getConnection();
					Log.info("COnnection "+i+"="+con+"Date::"+new Date());
					//JDBCConnection.listCacheInfos();
					
					if(list.contains(con))
					{
						Log.info("Connection"+con+"available");

					}else
						list.add(con);
				
					

					con.close();
					
					Log.info("Connection closed");
    				Log.info("******************************************");
				/*if(i==32)
				{
					//Thread.sleep(1000*15);
					con.close();
					JDBCConnection.listCacheInfos();
				}*/
    			} catch (Exception e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
    	}
    	
    }
    
 }
