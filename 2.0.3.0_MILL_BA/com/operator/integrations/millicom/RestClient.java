package com.operator.integrations.millicom;

import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.UnsupportedEncodingException;
import java.net.URL;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.util.Date;

import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSession;
import javax.net.ssl.TrustManager;
import javax.net.ssl.X509TrustManager;
import org.apache.http.HttpEntity;
import org.apache.http.HttpResponse;
import org.apache.http.client.HttpClient;
import org.apache.http.client.HttpResponseException;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.conn.ClientConnectionManager;
import org.apache.http.conn.ConnectTimeoutException;
import org.apache.http.conn.HttpHostConnectException;
import org.apache.http.conn.scheme.Scheme;
import org.apache.http.conn.scheme.SchemeRegistry;
import org.apache.http.conn.ssl.SSLSocketFactory;
import org.apache.http.entity.ByteArrayEntity;
import org.apache.http.impl.client.DefaultHttpClient;
import org.apache.http.params.HttpConnectionParams;
import org.apache.http.params.HttpParams;
import org.apache.http.util.EntityUtils;
import org.apache.log4j.Logger;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import com.agent.utilities.PropertiesReader;
import com.operator.integrations.Configuarations;
import com.operator.integrations.InternalErrorCodes;


public class RestClient {

	private Logger Log=Logger.getLogger(RestClient.class);
	String serviceURL=Configuarations.millicomConfigurations.getRestServiceUrl();
	public  JSONObject  getRechargeResponse(JSONObject jsonRequestObject)
	{
		JSONObject 		jResultObject  	= null;
		BufferedReader br=null;
		String rechargeServiceURI=PropertiesReader.getValue("rechargeServiceURI");
		try
		{
			SSLContext ctx = SSLContext.getInstance("TLS");
			System.setProperty("https.protocols", "TLSv1.2");
			X509TrustManager tm = new X509TrustManager() {
				public void checkClientTrusted(X509Certificate[] xcs, String string) throws CertificateException {
				}
				public void checkServerTrusted(X509Certificate[] xcs, String string) throws CertificateException {
				}
				public X509Certificate[] getAcceptedIssuers() {
					return null;
				}
			};
			ctx.init(null, new TrustManager[]{tm}, null);
			HttpClient httpClient = new DefaultHttpClient();
			int timeout = 5; // seconds 
			HttpParams httpParams = httpClient.getParams();
			HttpConnectionParams.setConnectionTimeout( httpParams, timeout * 1000); // http.connection.timeout 
			HttpConnectionParams.setSoTimeout( httpParams, timeout * 1000); // http.socket.timeout
			SSLSocketFactory ssf = new SSLSocketFactory(ctx,SSLSocketFactory.ALLOW_ALL_HOSTNAME_VERIFIER);
			ClientConnectionManager ccm = httpClient.getConnectionManager();
			SchemeRegistry sr = ccm.getSchemeRegistry();
			sr.register(new Scheme("https", 443, ssf));
			httpClient = new DefaultHttpClient(ccm, httpClient.getParams());
			Log.info("Recharge URL:-->"+serviceURL+rechargeServiceURI);
			HttpPost postRequest   = new HttpPost(serviceURL+rechargeServiceURI); 
			Log.info("Recharge Request-->"+jsonRequestObject.toString());
			postRequest.addHeader("Content-type", "application/json");
			postRequest.addHeader("apiKey", Configuarations.millicomConfigurations.getApiKey());
			byte[] encrypt= jsonRequestObject.toString().getBytes();
			HttpEntity e = new ByteArrayEntity(encrypt);
			postRequest.setEntity(e);
			for(org.apache.http.Header header:postRequest.getAllHeaders())
			{
				Log.info("Recharge Headers::"+header.getName()+":"+header.getValue());
			}
			long start = System.currentTimeMillis( );
			Log.info("Recharge Requested Time****************"+new Date( ) + "\n");
			HttpResponse response = httpClient.execute(postRequest);
			Log.info("Recharge Response Time****************"+new Date( ) + "\n");
			 HttpEntity entity = response.getEntity();
	         long end = System.currentTimeMillis( );
	         long diff = end - start;
			Log.info("Recharge Response Time difference is:::"+diff);
			if (response.getStatusLine().getStatusCode() != 200) 
			{
				Log.info("Recharge Failed with Response Code::"+response.getStatusLine().getStatusCode());
				jResultObject=prepareErrorJsonResponse(entity);
				Log.error("Recharge Error Response Json:::"+jResultObject.toString());
				
			}
			else{
				String responseBody = EntityUtils.toString(response.getEntity());
				Log.info("Recharge REST response*======================="+responseBody);
				jResultObject = new JSONObject(responseBody);  
				jResultObject.put("status", "SUCCESS");
				Log.info("Recharge Rest Response Json:::"+jResultObject.toString());  
			}
		}catch(HttpHostConnectException e)
		{
			Log.error("Recharge HttpHostConnectException catched");
			try {
				jResultObject= new JSONObject();
				jResultObject.put("status", "FAIL");
				jResultObject.put("errorCode", InternalErrorCodes.UNABLE_TO_CONNECT);
				jResultObject.put("errorDescription", "Unable to Connect");
				Log.error("Recharge HttpHostConnectException Error Json:::"+jResultObject.toString());
			} catch (JSONException e1) {
			}
		}
		catch(ConnectTimeoutException e)
		{
			Log.error("Recharge ConnectTimeoutException catched");
			try {
				jResultObject= new JSONObject();
				jResultObject.put("status", "FAIL");
				jResultObject.put("errorCode", InternalErrorCodes.CONNECTION_TIMEOUT);
				jResultObject.put("errorDescription", "Connection Time Out");
				Log.error("Recharge ConnectTimeoutException Error Json:::"+jResultObject.toString());
			} catch (JSONException e1) {
			}
		}
		catch(Exception e)
		{
			Log.error("Recharge Generic Exception catched");
			try {
				jResultObject= new JSONObject();
				jResultObject.put("status", "FAIL");
				jResultObject.put("errorCode", InternalErrorCodes.GENERAL_ERROR);
				jResultObject.put("errorDescription", "Internal Server Error");
				Log.error("Recharge Generic Exception Error Json:::"+jResultObject.toString());
			} catch (JSONException e1) {
			}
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
	public  JSONObject  getSubscriberEnquiryResponse(JSONObject jsonRequestObject)
	{
		Log.info("Subscriber Enquiry Started****************"+jsonRequestObject.toString());
		
		BufferedReader br=null;
		String resourceType=null;
		String primaryId=null;
		JSONObject 		jResultObject  	= null;
		URL url =null;
		String subscriberEnquiryServiceURI=PropertiesReader.getValue("subscriberEnquiryServiceURI");
		try
		{
			SSLContext ctx = SSLContext.getInstance("TLS");
			System.setProperty("https.protocols", "TLSv1.2");
			X509TrustManager tm = new X509TrustManager() {
				public void checkClientTrusted(X509Certificate[] xcs, String string) throws CertificateException {
				}
				public void checkServerTrusted(X509Certificate[] xcs, String string) throws CertificateException {
				}
				public X509Certificate[] getAcceptedIssuers() {
					return null;
				}
			};
			ctx.init(null, new TrustManager[]{tm}, null);
			HttpClient httpClient = new DefaultHttpClient();
			int timeout = 5; // seconds 
			HttpParams httpParams = httpClient.getParams();
			HttpConnectionParams.setConnectionTimeout( httpParams, timeout * 1000); // http.connection.timeout 
			HttpConnectionParams.setSoTimeout( httpParams, timeout * 1000); // http.socket.timeout
			SSLSocketFactory ssf = new SSLSocketFactory(ctx,SSLSocketFactory.ALLOW_ALL_HOSTNAME_VERIFIER);
			ClientConnectionManager ccm = httpClient.getConnectionManager();
			SchemeRegistry sr = ccm.getSchemeRegistry();
			sr.register(new Scheme("https", 443, ssf));
			httpClient = new DefaultHttpClient(ccm, httpClient.getParams());
			primaryId = jsonRequestObject.getString("msisdn");
			resourceType = jsonRequestObject.getString("resourceType");
			Log.info("Subscriber Enquiry URL:-->"+serviceURL+subscriberEnquiryServiceURI+"resourceType="+resourceType+"&primaryId="+primaryId);
			HttpGet getRequest   = new HttpGet(serviceURL+subscriberEnquiryServiceURI+"resourceType="+resourceType+"&primaryId="+primaryId); 
			getRequest.addHeader("Content-type", "application/json");
			getRequest.addHeader("apiKey", Configuarations.millicomConfigurations.getApiKey());
			for(org.apache.http.Header header:getRequest.getAllHeaders())
			{
				Log.info("Headers::"+header.getName()+":"+header.getValue());
			}
			long start = System.currentTimeMillis( );
			Log.info("Subscriber Enquiry Requested Time****************"+new Date( ) + "\n");
			HttpResponse response = httpClient.execute(getRequest);
			Log.info("Subscriber Enquiry Rested Time****************"+new Date( ) + "\n");
			 HttpEntity entity = response.getEntity();
	         long end = System.currentTimeMillis( );
	         long diff = end - start;
			Log.info("Subscriber Enquiry Response Time difference is:::"+diff);
			if (response.getStatusLine().getStatusCode() != 200) 
			{
				
				Log.error("Subscriber Enquiry Failed With response code:::"+response.getStatusLine().getStatusCode());
				jResultObject=prepareErrorJsonResponse(entity);
				Log.error("Subscriber Enquiry Error Response Json:::"+jResultObject.toString());
			}
			else{
				String responseBody = EntityUtils.toString(response.getEntity());
				Log.info("Subscriber Enquiry REST response*======================="+responseBody);
				jResultObject = new JSONObject(responseBody);  
				jResultObject.put("status", "SUCCESS");
				Log.info("Subscriber Enquiry Rest Response Json:::"+jResultObject.toString());  
			}
		
		}
		catch(HttpHostConnectException e)
		{
			Log.error("HttpHostConnectException catched");
			try {
				jResultObject= new JSONObject();
				jResultObject.put("status", "FAIL");
				jResultObject.put("errorCode", InternalErrorCodes.UNABLE_TO_CONNECT);
				jResultObject.put("errorDescription", "Unable to Connect");
				Log.error("Subscriber Enquiry HttpHostConnectException Response Json:::"+jResultObject.toString());
			} catch (JSONException e1) {
			}

		}
		catch(ConnectTimeoutException e)
		{
			Log.error("ConnectTimeoutException catched");
			try {
				jResultObject= new JSONObject();
				jResultObject.put("status", "FAIL");
				jResultObject.put("errorCode", InternalErrorCodes.CONNECTION_TIMEOUT);
				jResultObject.put("errorDescription", "Connection Time Out");
				Log.error("Subscriber Enquiry ConnectTimeoutException Response Json:::"+jResultObject.toString());
			} catch (JSONException e1) {
			}
		}
		catch(Exception e)
		{
			Log.info("Generic Exception catched");
			try {
				jResultObject= new JSONObject();
				jResultObject.put("status", "FAIL");
				jResultObject.put("errorCode", InternalErrorCodes.GENERAL_ERROR);
				jResultObject.put("errorDescription", "Internal Server Error");
				Log.error("Subscriber Enquiry Generic Exception Response Json:::"+jResultObject.toString());
			} catch (JSONException e1) {
			}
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
		Log.info("Subscriber Enquiry Completed****************");
		return jResultObject;
	}
	private JSONObject prepareErrorJsonResponse(HttpEntity entity)throws JSONException, IOException, UnsupportedEncodingException{

		InputStream inStream = entity.getContent();
		String errorResponse=null;
		String status=null;
		String message=null;
		JSONObject 		jResultObject  	= null;

        BufferedReader reader = new BufferedReader(new InputStreamReader(inStream, "UTF-8"), 8);
        StringBuilder sb = new StringBuilder();

        String line = null;

        while ((line = reader.readLine()) != null) {
            sb.append(line + "\n");
        }
        errorResponse=sb.toString();
	    JSONObject errorJson = new JSONObject(sb.toString());
		Log.info("errorJson::::"+errorJson);
		JSONArray JsonArr=errorJson.getJSONArray("errors");
		Log.info("JsonArr::::"+JsonArr);
		for (int i = 0; i < JsonArr.length(); i++)
		{
			JSONObject jsonObj = JsonArr.getJSONObject(i);
			Log.info("jsonObj::::"+jsonObj);
			
			status=(String) jsonObj.optJSONObject("extensions").get("status");
			message=(String) jsonObj.optJSONObject("extensions").get("message");
			Log.info("status::::"+status);
			Log.info("message::::"+message);

		}

		try {
			jResultObject= new JSONObject();
			jResultObject.put("status", "FAIL");
			jResultObject.put("errorCode", status);
			jResultObject.put("errorDescription", message);
		} catch (JSONException e1) {
		}
	return jResultObject;
	}
	
	public  JSONObject  getPartialResponse(JSONObject jsonRequestObject)
	{
		JSONObject 		jResultObject  	= null;
		BufferedReader br=null;
		String rechargeServiceURI=PropertiesReader.getValue("rechargeServiceURI");
		try
		{
			SSLContext ctx = SSLContext.getInstance("TLS");
			System.setProperty("https.protocols", "TLSv1.2");
			X509TrustManager tm = new X509TrustManager() {
				public void checkClientTrusted(X509Certificate[] xcs, String string) throws CertificateException {
				}
				public void checkServerTrusted(X509Certificate[] xcs, String string) throws CertificateException {
				}
				public X509Certificate[] getAcceptedIssuers() {
					return null;
				}
			};
			ctx.init(null, new TrustManager[]{tm}, null);
			HttpClient httpClient = new DefaultHttpClient();
			int timeout = 5; // seconds 
			HttpParams httpParams = httpClient.getParams();
			HttpConnectionParams.setConnectionTimeout( httpParams, timeout * 1000); // http.connection.timeout 
			HttpConnectionParams.setSoTimeout( httpParams, timeout * 1000); // http.socket.timeout
			SSLSocketFactory ssf = new SSLSocketFactory(ctx,SSLSocketFactory.ALLOW_ALL_HOSTNAME_VERIFIER);
			ClientConnectionManager ccm = httpClient.getConnectionManager();
			SchemeRegistry sr = ccm.getSchemeRegistry();
			sr.register(new Scheme("https", 443, ssf));
			httpClient = new DefaultHttpClient(ccm, httpClient.getParams());
			Log.info("Partila Reversal URL:-->"+serviceURL+rechargeServiceURI);
			HttpPost postRequest   = new HttpPost(serviceURL+rechargeServiceURI); 
			Log.info("Partila Reversal Request-->"+jsonRequestObject.toString());
			postRequest.addHeader("Content-type", "application/json");
			postRequest.addHeader("apiKey", Configuarations.millicomConfigurations.getApiKey());
			byte[] encrypt= jsonRequestObject.toString().getBytes();
			HttpEntity e = new ByteArrayEntity(encrypt);
			postRequest.setEntity(e);
			for(org.apache.http.Header header:postRequest.getAllHeaders())
			{
				Log.info("Partila Reversal Headers::"+header.getName()+":"+header.getValue());
			}
			long start = System.currentTimeMillis( );
			Log.info("Partila Reversal Requested Time****************"+new Date( ) + "\n");
			HttpResponse response = httpClient.execute(postRequest);
			Log.info("Partila Reversal Response Time****************"+new Date( ) + "\n");
			 HttpEntity entity = response.getEntity();
	         long end = System.currentTimeMillis( );
	         long diff = end - start;
			Log.info("Partila Reversal Response Time difference is:::"+diff);
			if (response.getStatusLine().getStatusCode() != 200) 
			{
				Log.info("Recharge Failed with Response Code::"+response.getStatusLine().getStatusCode());
				jResultObject=prepareErrorJsonResponse(entity);
				Log.error("Recharge Error Response Json:::"+jResultObject.toString());
				
			}
			else{
				String responseBody = EntityUtils.toString(response.getEntity());
				Log.info("Partila Reversal REST response*======================="+responseBody);
				jResultObject = new JSONObject(responseBody);  
				jResultObject.put("status", "SUCCESS");
				Log.info("Partila Reversal Rest Response Json:::"+jResultObject.toString());  
			}
		}catch(HttpHostConnectException e)
		{
			Log.error("Partila Reversal HttpHostConnectException catched");
			try {
				jResultObject= new JSONObject();
				jResultObject.put("status", "FAIL");
				jResultObject.put("errorCode", InternalErrorCodes.UNABLE_TO_CONNECT);
				jResultObject.put("errorDescription", "Unable to Connect");
				Log.error("Partila Reversal HttpHostConnectException Error Json:::"+jResultObject.toString());
			} catch (JSONException e1) {
			}
		}
		catch(ConnectTimeoutException e)
		{
			Log.error("Recharge ConnectTimeoutException catched");
			try {
				jResultObject= new JSONObject();
				jResultObject.put("status", "FAIL");
				jResultObject.put("errorCode", InternalErrorCodes.CONNECTION_TIMEOUT);
				jResultObject.put("errorDescription", "Connection Time Out");
				Log.error("Recharge ConnectTimeoutException Error Json:::"+jResultObject.toString());
			} catch (JSONException e1) {
			}
		}
		catch(Exception e)
		{
			Log.error("Recharge Generic Exception catched");
			try {
				jResultObject= new JSONObject();
				jResultObject.put("status", "FAIL");
				jResultObject.put("errorCode", InternalErrorCodes.GENERAL_ERROR);
				jResultObject.put("errorDescription", "Internal Server Error");
				Log.error("Recharge Generic Exception Error Json:::"+jResultObject.toString());
			} catch (JSONException e1) {
			}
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
}
