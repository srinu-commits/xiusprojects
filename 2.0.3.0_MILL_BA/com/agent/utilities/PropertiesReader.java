package com.agent.utilities;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

import org.apache.log4j.Logger;


/**
 * @author nookaraju.grandhi
 *
 */
public class PropertiesReader {
	private static Logger Log=Logger.getLogger(PropertiesReader.class);
	
	public static String configfilePath = ServerConfigConstant.CONFIG_FILE_FOLDER_PATH + ServerConfigConstant.CONFIG_FILE_NAME;
	
static  Properties prop = new Properties();

static 
{
try {
	prop.load(new FileInputStream(configfilePath));
	
	Log.info("configfilePath::"+configfilePath);
} catch (FileNotFoundException e) {
	// TODO Auto-generated catch block
	e.printStackTrace();
} catch (IOException e) {
	// TODO Auto-generated catch block
	e.printStackTrace();
}
}



public static String getValue(String key)
{

String value = "";

try
{
value=  prop.getProperty(key);

}
catch(Exception exception)
{
//Log.error("Exception in  PropertyReader ::getValue(String s)=>");

}

return value;

}

public static void main(String... strings)
{
	System.out.println(getValue("ftp.server.folder"));
}
	
	

}
