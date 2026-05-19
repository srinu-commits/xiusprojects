package com.operator.integrations.microsafe;

import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.text.SimpleDateFormat;
import java.util.Date;
import org.apache.http.HttpEntity;
import org.apache.http.HttpResponse;
import org.apache.http.client.HttpClient;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.entity.ByteArrayEntity;
import org.apache.http.impl.client.DefaultHttpClient;
import org.apache.log4j.Logger;
import org.json.JSONObject;
import sun.misc.BASE64Encoder;

import com.operator.integrations.AES256;
import com.operator.integrations.Configuarations;


public class RestClient {

	private Logger Log=Logger.getLogger(RestClient.class);
	
	public  JSONObject  getResponse(JSONObject jsonRequestObject)
	{
		JSONObject 		jResultObject  	= null;
		BufferedReader br=null;
    	try
    	{
    	
    		/*SSLSocketFactory sslFactory = new SimpleSSLSocketFactory(null);
    		sslFactory.setHostnameVerifier(SSLSocketFactory.ALLOW_ALL_HOSTNAME_VERIFIER);
    		 
    		// Enable HTTP parameters
    		HttpParams params = new BasicHttpParams();
    		HttpProtocolParams.setVersion(params, HttpVersion.HTTP_1_1);
    		HttpProtocolParams.setContentCharset(params, HTTP.UTF_8);
    		 
    		// Register the HTTP and HTTPS Protocols. For HTTPS, register our custom SSL Factory object.
    		SchemeRegistry registry = new SchemeRegistry();
    		registry.register(new Scheme("http", PlainSocketFactory.getSocketFactory(), 80));
    		registry.register(new Scheme("https", sslFactory, 443));
    		 
    		// Create a new connection manager using the newly created registry and then create a new HTTP client
    		// using this connection manager
    		ClientConnectionManager ccm = new ThreadSafeClientConnManager(params, registry);
    		HttpClient httpClient = new DefaultHttpClient(ccm, params);*/
    		HttpClient httpClient = new DefaultHttpClient();

    		HttpPost postRequest   = new HttpPost(Configuarations.microsafeConfiguarations.getRestServiceUrl()); 

    		Log.info("Calling Microsafe URL-->"+Configuarations.microsafeConfiguarations.getRestServiceUrl());

    		Log.info("Request-->"+jsonRequestObject.toString());
    		
    		postRequest.addHeader("Request", "Post "+Configuarations.microsafeConfiguarations.getIdTerminalId()+" HTTP/1.1");
    		postRequest.addHeader("Content-type", "application/x-www-form-urlencoded");
    		postRequest.addHeader("Host", Configuarations.microsafeConfiguarations.getHost());
    		
    		String idTerminal=Configuarations.microsafeConfiguarations.getIdTerminalId();
    		String dateFormat=new SimpleDateFormat("yyMMddHHmmss").format(new Date());
    			
    		postRequest.addHeader("Authorization", "Basic "+new BASE64Encoder().encode((idTerminal+":"+dateFormat).getBytes()));
    		
    	    
    		byte[] encrypt=AES256.encrypt(jsonRequestObject.toString());
    	    
    	    HttpEntity e = new ByteArrayEntity(encrypt);
    	   
    	 
             //Prepare payload
    	    postRequest.setEntity(e);

    	    Log.info("******************Header part****************");
    	    for(org.apache.http.Header header:postRequest.getAllHeaders())
    	    {
    	    	Log.info(header.getName()+":"+header.getValue());
    	    }
    	    Log.info("******************Header part****************");
    	    
    	    
		    HttpResponse response = httpClient.execute(postRequest);
		    
		    Log.info("Response Code::"+response.getStatusLine().getStatusCode());

			if (response.getStatusLine().getStatusCode() != 200) 
				Log.info("Failed."+response.getStatusLine().getStatusCode());
			else
			{

				 byte[] responseData= getBytesFromInputStream(response.getEntity().getContent());
	
				 Log.info("hexaFormat response::"+AES256.toHEX(responseData));
					
				jResultObject 	= new JSONObject(AES256.decrypt(responseData));

				Log.info("Response Success::--->"+jResultObject.toString());
		    	

				}


    	}catch(Exception e)
		{
			e.printStackTrace();
		}finally
		{
			try
			{
				if(br!=null)
					br.close();
				
			}catch(Exception e)
			{
				e.printStackTrace();
			}
			
		}
		return jResultObject;
	}
	
	

	public String toBinary( byte[] bytes )
	{
	    StringBuilder sb = new StringBuilder(bytes.length * Byte.SIZE);
	    for( int i = 0; i < Byte.SIZE * bytes.length; i++ )
	        sb.append((bytes[i / Byte.SIZE] << i % Byte.SIZE & 0x80) == 0 ? '0' : '1');
	    return sb.toString();
	}

	public byte[] fromBinary( String s )
	{
	    int sLen = s.length();
	    byte[] toReturn = new byte[(sLen + Byte.SIZE - 1) / Byte.SIZE];
	    char c;
	    for( int i = 0; i < sLen; i++ )
	        if( (c = s.charAt(i)) == '1' )
	            toReturn[i / Byte.SIZE] = (byte) (toReturn[i / Byte.SIZE] | (0x80 >>> (i % Byte.SIZE)));
	        else if ( c != '0' )
	            throw new IllegalArgumentException();
	    return toReturn;
	}
	

	public static byte[] getBytesFromInputStream(InputStream is) throws IOException {
	    ByteArrayOutputStream os = new ByteArrayOutputStream(); 
	    byte[] buffer = new byte[0xFFFF];
	    for (int len = is.read(buffer); len != -1; len = is.read(buffer)) { 
	        os.write(buffer, 0, len);
	    }
	    return os.toByteArray();
	}

	
}
