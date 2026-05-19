package com.agent.utilities;



public class ServerConfigConstant {

    //Current Directory 
	public final static String CURRENT_PATH = System.getProperty("user.dir");
	public final static String FILE_SEPARATOR = System.getProperty("file.separator");
	public final static String CONFIG_FILE_FOLDER_NAME = "properties";
	public final static String LOG_FILE_NAME = "Log4j.properties";
	public final static String CONFIG_FILE_NAME = "Agent.properties";
	public final static String DATA_SOURCE_PROPERTIES_FILE_NAME = "Datasource.properties";
	public final static String LOG_FILE_FOLDER_NAME = "log";
	public final static String APPMONITOR_FILE_FOLDER_NAME = "appmonitorconf";
	public final static String ERICSSION_BILLING_FILE_NAME = "Ericsson_BillingSystem_config.properties";
	public final static String CONFIG_FILE_FOLDER_PATH = CURRENT_PATH +
						                                 FILE_SEPARATOR +
						                                 CONFIG_FILE_FOLDER_NAME+
														 FILE_SEPARATOR;
	public final static String LOG_FILE_FOLDER_PATH = CURRENT_PATH +
												      FILE_SEPARATOR +
												      LOG_FILE_FOLDER_NAME+
												      FILE_SEPARATOR;

	public final static String APPMONITOR_FILE_FOLDER_PATH = CURRENT_PATH +
													    FILE_SEPARATOR +
													    APPMONITOR_FILE_FOLDER_NAME+
													    FILE_SEPARATOR;
	
	public final static String ERICSSION_BILLING_AGENT_PATH = CURRENT_PATH + FILE_SEPARATOR + CONFIG_FILE_FOLDER_NAME  + FILE_SEPARATOR;
	
	
		
}
