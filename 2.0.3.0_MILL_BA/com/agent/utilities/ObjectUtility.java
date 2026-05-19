package com.agent.utilities;

import java.io.File;
import java.io.StringReader;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import javax.xml.bind.JAXBContext;
import javax.xml.bind.Unmarshaller;

import org.apache.log4j.Logger;

import com.xius.ericsson.bs.singletonClasses.SAXParserSingleton;


public class ObjectUtility {
	
	public static ExecutorService service=null;
	public static int count=0;
	static{
		service=Executors.newFixedThreadPool(100);
	 }
	private static Logger log=Logger.getLogger(ObjectUtility.class);
	
	
	//2475 added
	public static void preLoadSaxParserInstance() {
		
		for (int i = 0; i < 100; i++) {
			service.submit(() -> SAXParserSingleton.getSAXParser());
		}	
			
	}
	
	
	//2475 ended
	
	
	public static Object createInstance(String className)
	{
		try
		{
			if(className!=null)
			{
				Class processorClass=Class.forName(className);

				return processorClass.newInstance();
			}
		}catch(Exception e)
		{
			e.printStackTrace();

		}

		return null;
	}
	
	public static Object  invokedMethod(Object className,String methodName,Object paramValue )
	{
		Object respObject = null;
		try
		{
			if(paramValue==null)
				respObject=className.getClass().getMethod(methodName).invoke(className);
			else
				respObject=className.getClass().getMethod(methodName, paramValue.getClass()).invoke(className, paramValue);
			
		}
		catch(Exception e)
		{
			
		}
		
		return respObject;
	}
	
	public static Object XMLToObject(Class name,String xmlFileName)throws Exception
	{  
		Object dist=null;
		try
		{
		
		log.info("XML TO Object Conversion for xmlFile ...."+xmlFileName);
			File file = new File(xmlFileName);  
	    JAXBContext jaxbContext = JAXBContext.newInstance(name);    

	    Unmarshaller jaxbUnmarshaller = jaxbContext.createUnmarshaller();  
	    dist= jaxbUnmarshaller.unmarshal(file);  	     
	     System.out.println("XML TO Object Conversion done successfully::>> "+dist);
	     log.info("XML TO Object Conversion done successfully::>>"+dist);
	    
		}catch(Exception e)
		{
			log.error("Error Coccured while converting in to XML to java...."+e.getMessage());
			e.printStackTrace();
		}
		
		return dist;
	}
	
	public static Object XMLObject(Class name,String xml)throws Exception
	{  
		Object dist=null;
		try
		{
		
		log.info("XML TO Object Conversion for xml ...."+xml);
	    JAXBContext jaxbContext = JAXBContext.newInstance(name);    

	    Unmarshaller jaxbUnmarshaller = jaxbContext.createUnmarshaller();  
	    dist= jaxbUnmarshaller.unmarshal(new StringReader(xml));  	     
	     System.out.println("XML TO Object Conversion done successfully::>> "+dist);
	     log.info("XML TO Object Conversion done successfully::>>"+dist);
	    
		}catch(Exception e)
		{
			log.error("Error Coccured while converting in to XML to java...."+e.getMessage());
			e.printStackTrace();
		}
		
		return dist;
	}
	
	/*public String write(Object... reqresObject)
	{
		StringBuffer successData=new StringBuffer();
		try
		{
			
			for(String field:successfields)
			{
				
				try
				{
				
				successData.append((String)distributorDataDTO.getClass().getMethod("get"+field, null).invoke(distributorDataDTO, null));
				successData.append(",");
				
				}catch(Exception e)
				{
					successData.append(",");
					log.info("No data/Object found for field::"+field);
				}
			}
			successData.deleteCharAt(successData.toString().length()-1);
			
		
		
		return successData.toString();
	}*/
	
	
	public static void main(String args[])
	{
		
		
	/*	TransactionResponse response=null;
		
		ArrayList< String> data=null;
		
		
		for(String dat:data)
		{
			System.out.println(dat);
		}*/
	/*	System.out.println(response);
		System.out.println(new SimpleDateFormat("dd/MM/yyyy HH:mm:ss").format(Calendar.getInstance().getTime()));*/
		
		
		/*AltamiraAgentDTO altamiraAgentDTO=new AltamiraAgentDTO();
		
		altamiraAgentDTO.setValue(AgentDTOConstants.REFERENCE1, "SUBSCRIBER_ID");
		altamiraAgentDTO.setValue(AgentDTOConstants.REFERENCE2, "");
		altamiraAgentDTO.setValue(AgentDTOConstants.REFERENCE3,"CUSTOMER_ACCOUNT_ID");
		
		altamiraAgentDTO.setValue(AgentDTOConstants.SUBSCRIBER_ID,"345345345345");

		System.out.println("1::"+(String)ObjectUtility.invokedMethod(altamiraAgentDTO, "getValue", altamiraAgentDTO.getValue(AgentDTOConstants.REFERENCE1)));
		System.out.println("2::"+(String)ObjectUtility.invokedMethod(altamiraAgentDTO, "getValue", altamiraAgentDTO.getValue(AgentDTOConstants.REFERENCE2)));
		System.out.println("3:"+(String)ObjectUtility.invokedMethod(altamiraAgentDTO, "getValue", altamiraAgentDTO.getValue(AgentDTOConstants.REFERENCE3)));*/
		
		
	}
	
	
	
}
