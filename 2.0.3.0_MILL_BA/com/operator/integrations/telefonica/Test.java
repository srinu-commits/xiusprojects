package com.operator.integrations.telefonica;

import com.agent.utilities.ObjectUtility;
import com.operator.integrations.Configuarations;
import com.xius.tuxedo.jatmi.dto.AltamiraAgentDTO;

public class Test {

	/*public static void main(String argsp[])
	{
		try
		{
			System.out.println("******************Starting telefonica client iso services***********");
			String filePath=null;
			//String filePath=Utilities.getPropertyValue( ResourceBundle.getBundle("AltamiraAgentBundle"), "TELEFONICA_ISO_CONFIGUARATIONS_PATH");
			
			System.out.println("Loading TelefonicaClientConfiguarations file path....."+filePath);
			Configuarations.config=(TelefonicaClientConfiguarations)ObjectUtility.XMLToObject(TelefonicaClientConfiguarations.class,filePath );
			System.out.println("TelefonicaClientConfiguarations ....."+Configuarations.config);
			
			System.out.println("******************Starting telefonica client iso services***********");

			TelefonicaISOClient.getInstance().start();
			TelefonicaClientDelegate delegate=new TelefonicaClientDelegate();
			
			AltamiraAgentDTO altamiraAgentDTO=new AltamiraAgentDTO();
			
			altamiraAgentDTO.setValue("TRANSID", "12345672");
			altamiraAgentDTO.setValue("PAYMENT_AMOUNT", "10");
			altamiraAgentDTO.setValue("SUBSCRIBER_ID", "0911111111");
			
			delegate.recharge(altamiraAgentDTO);
			
			
			//BillingInterfaceDetails billingInterfacedetails=(BillingInterfaceDetails)ObjectUtility.XMLToObject(BillingInterfaceDetails.class,"E:/Old D Drive Data/perforcecode/TMC/BillingAgent/1.1.0.1/properties/billingInterfaceProcessor.xml");

			
			//System.out.println(delegate.recharge(altamiraAgentDTO));
			
		}catch(Exception e)
		{
			System.out.println("************Error While startTelefonicaClientServices"+e.getMessage());
		}
	
	
	}*/
	
	
	public static void demoGetRESTAPI() throws Exception 
	{
	    /*DefaultHttpClient httpClient = new DefaultHttpClient();
	    try
	    {
	        //Define a HttpGet request; You can choose between HttpPost, HttpDelete or HttpPut also.
	        //Choice depends on type of method you will be invoking.
	        HttpGet getRequest = new HttpGet("http://localhost:8080/RESTfulDemoApplication/user-management/users/10");
	         
	        //Set the API media type in http accept header
	        getRequest.addHeader("accept", "application/xml");
	          
	        //Send the request; It will immediately return the response in HttpResponse object
	        HttpResponse response = httpClient.execute(getRequest);
	         
	        //verify the valid error code first
	        int statusCode = response.getStatusLine().getStatusCode();
	        if (statusCode != 200) 
	        {
	            throw new RuntimeException("Failed with HTTP error code : " + statusCode);
	        }
	         
	        //Now pull back the response object
	        HttpEntity httpEntity = response.getEntity();
	        String apiOutput = EntityUtils.toString(httpEntity);
	         
	        //Lets see what we got from API
	        System.out.println(apiOutput); //<user id="10"><firstName>demo</firstName><lastName>user</lastName></user>
	         
	        //In realtime programming, you will need to convert this http response to some java object to re-use it.
	        //Lets see how to jaxb unmarshal the api response content
	        JAXBContext jaxbContext = JAXBContext.newInstance(User.class);
	        Unmarshaller jaxbUnmarshaller = jaxbContext.createUnmarshaller();
	        User user = (User) jaxbUnmarshaller.unmarshal(new StringReader(apiOutput));
	         
	        //Verify the populated object
	        System.out.println(user.getId());
	        System.out.println(user.getFirstName());
	        System.out.println(user.getLastName());
	    }
	    finally
	    {
	        //Important: Close the connect
	        httpClient.getConnectionManager().shutdown();
	    }*/
	}
	
	
	
}
