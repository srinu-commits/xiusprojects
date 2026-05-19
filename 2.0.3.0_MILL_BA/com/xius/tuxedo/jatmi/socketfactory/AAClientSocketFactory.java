package com.xius.tuxedo.jatmi.socketfactory;

import java.io.*;
import java.net.*;
import java.rmi.server.*;
import java.util.Locale;
import java.util.ResourceBundle;

import org.apache.log4j.Logger;

/*
 * @author : Vasu
 */
public class AAClientSocketFactory
    implements RMIClientSocketFactory, Serializable {
		private static Logger log	= Logger.getLogger(AAClientSocketFactory.class);
		 static int clntRmiSocketReadTimeOut = 0;
	     static int clntRmiSocketConnTimeOut = 0;

	private static final long serialVersionUID = 1L;

	static
    {

		 try
		 {
		 	clntRmiSocketReadTimeOut = getValue("altamira.rmi.tuxedo.socket.read.timeout");
		 	clntRmiSocketConnTimeOut = getValue("altamira.rmi.tuxedo.socket.connection.timeout");
		 }
		 catch(Exception e)
		 {
			 log.info("Client Response time out value is not set in properties file .....");
			 clntRmiSocketReadTimeOut = 0;
			 clntRmiSocketConnTimeOut = 0;
		 }


		 log.info("Setting the RMI Config values for clntRmiSocketReadTimeOut=="+clntRmiSocketReadTimeOut);
		 log.info("Setting the RMI Config values for clntRmiSocketConnTimeOut=="+clntRmiSocketConnTimeOut);


	 }

    public AAClientSocketFactory() {
    }

    public Socket createSocket(String host, int port)
	throws IOException
    {
    	//return new AASocket(host, port);
	Socket aaSocket = new Socket();
	aaSocket.connect(new InetSocketAddress(host, port), clntRmiSocketConnTimeOut);
	aaSocket.setSoTimeout(clntRmiSocketReadTimeOut);
	log.debug("New Socket object:-" + aaSocket + "-:created with "+host+":"+port);
	return aaSocket;
    }
    
    private static int getValue(String key)
	{
		int value = 0;

		try
		{
			ResourceBundle resourcebundle = ResourceBundle.getBundle("RMIConfig",Locale.ENGLISH);

			String rmiConfigVal =  resourcebundle.getString(key);
			rmiConfigVal =(rmiConfigVal==null || rmiConfigVal.trim().length()==0)?"0":rmiConfigVal.trim();

			value = Integer.parseInt(rmiConfigVal);
		}
		catch(Exception exception)
		{
			log.info("Unable to get the value from the properties file ....");
			value = 0;
		}

		return value;
	}

    
    
}


