package com.operator.integrations.telefonica;

import java.lang.reflect.Field;
import java.math.BigDecimal;
import java.text.NumberFormat;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.TimeZone;

import org.jpos.iso.ISOException;
import org.jpos.iso.ISOMsg;

import com.operator.integrations.Configuarations;


public class ISOUtility {

		
	public static String padDelimiterToData(String value,int length,boolean isRightSide,String delimiter)
	{
		StringBuffer orginalValue=isRightSide?new StringBuffer(value):new StringBuffer();
		
		for(int i=0;i<length;i++)
			orginalValue.append(delimiter);
		
		if(!isRightSide)
			orginalValue.append(value);
		
		return orginalValue.toString();
	}
	
	/*
	 * Amount should be 12 digits exactly, remaining digits filled with zeros
	 * add amount with 100
	 */
	public static String getISOFormatAmount(String amount)
	{
		
		System.out.println("before Amount===>"+amount);
		amount=amount.indexOf(".")>=0?getValidAmount(amount, "2"):amount+"00";
		
		amount=padDelimiterToData(amount,12-amount.length(),false,"0");
		System.out.println("after Amount===>"+amount);
		return amount;
	}
	
	/*
	 * total 16 digitsPositions: 1-8->Identification of Terminal. Pushed to the
	 * right with zeros to the left 9-16->Spaces/'0'
	 */
	public static String getISOFormatTerminalId(String terminalId)
	{	
		terminalId=padDelimiterToData(terminalId,8-terminalId.length(),false,"0");
		terminalId=padDelimiterToData(terminalId,8,true,"0");//need to know '0' or space
		
		return terminalId;
	}

	
	public static String getISOFormatAdditionalData(String addData)
	{	
		addData=padDelimiterToData(addData,(19-addData.length()),true," ");//spaces
		addData=padDelimiterToData(addData,8,true,"0");//need to know '0' 
		
		return addData;
	}
	
	public static String getOrginalTransactionData(ISOMsg isoReq)
	{
		StringBuffer orginalTrasData=new StringBuffer();
		try {
			
			orginalTrasData.append(isoReq.getMTI());
			orginalTrasData.append(isoReq.getString(ISOFieldConstants.RRN));
			orginalTrasData.append(isoReq.getString(ISOFieldConstants.LOCAL_TRANS_DATE));
			orginalTrasData.append(isoReq.getString(ISOFieldConstants.LOCAL_TRANS_TIME));
			orginalTrasData.append("00");
			orginalTrasData.append(isoReq.getString(ISOFieldConstants.CAPTURE_DATE));
			orginalTrasData.append(padDelimiterToData("", 10, true, "0"));//spaces
			
		} catch (ISOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return orginalTrasData.toString();
	}
	
	public static String getISORrn(String userId)
	{
		
		userId=userId+generateNumber(4);
		
		return userId;
	}
	
	public static String tokenFormation(String subscriberId,String packetCode,String transactionType)
	{
		 String token= Configuarations.config.getTransactionTypeRequestMappings().get(transactionType).getToken()+subscriberId;
		 
		if(packetCode!=null && packetCode.length()>0)
		{
			int packetCodeStartPosition=Integer.parseInt(Configuarations.config.getPacketCodeStartingPosition());
		 
			token=ISOUtility.padDelimiterToData(token,(packetCodeStartPosition)-token.length(),true," ");
		 
			token=token+packetCode;
		}
		
		return token;
	}

public static String generateNumber(int length){
    
StringBuffer randomNumber=new StringBuffer();

	for(int i=0;i<length;i++)
		randomNumber.append((int)(Math.random() * 9));

return randomNumber.toString();
	
}
	
public  static Object trimData(Object objData)
{
	try
	{
		
	if(objData!=null)
	{
	 Class c=Class.forName(objData.getClass().getName());
	
	 Field[] fields=c.getFields();
	 	
	 for(Field f:fields)
	 {	
		if(f.get(objData)!=null)
		{
			f.set(objData,f.get(objData).toString().trim());
		}
	 }
	 System.out.println("Trimmed Data sucessful....");
	}
	}catch(Exception _ex)
	{
		_ex.printStackTrace();
		System.out.println("Error occured while processing at line "+_ex.getStackTrace()[2]+":: Error desc"+_ex.getMessage());

	}
	
	return objData;
} 


public static String getTodaysDate(TimeZone timeZone,String format)
{
	String today = "";
	try
	{
		Date date = Calendar.getInstance().getTime();
		SimpleDateFormat dateFormatter = new SimpleDateFormat (format);

		if(timeZone!=null)
			dateFormatter.setTimeZone(timeZone);

		today = dateFormatter.format(date);
	}
	catch(Exception e)
	{
		//Log.error("Exception occured while getting the current date with the specified format");
	}
	return today;
} // End of String getTodaysDate(TimeZone timeZone,String format)
public static String getTransactionTime(){
	String HHMMSS = null;
	String HH, MM, SS;

	GregorianCalendar gc = new GregorianCalendar();

	HH = gc.get(GregorianCalendar.HOUR_OF_DAY)+"";
	if (HH.length()<2)
		HH = "0"+HH;

	MM = gc.get(GregorianCalendar.MINUTE)+"";
	if (MM.length()<2)
		MM = "0"+MM;

	SS = gc.get(GregorianCalendar.SECOND)+"";
	if (SS.length()<2)
		SS = "0"+SS;

	HHMMSS = HH+MM+SS;
	return HHMMSS;
}

public static String getTransactionDate(){

	String MMDD = null;

	String MM, DD;
	GregorianCalendar gc = new GregorianCalendar();

	MM = (gc.get(GregorianCalendar.MONTH)+1)+"";
	if (MM.length()<2)
		MM = "0"+MM;

	DD = gc.get(GregorianCalendar.DATE)+"";
	if (DD.length()<2)
		DD = "0"+DD;

	MMDD =  MM+DD;

	return MMDD;
}
public static String getSystemTraceAuditNumber() {
	// TODO Auto-generated method stub

	String strNumber = "";		

	strNumber = getTransactionTime();	

	return strNumber;
}

public static void main(String...strings)
	{	
		
	
System.out.println(getISOFormatAmount("60.1299"));
	
		//creates a random number between 1000 to 9999
	
	/*	for(int i=0;i<9999;i++)
			System.out.println((int)(Math.random() * 9999));*/


		
		/*try{
			
			throw new EFundTechnicalException(BankServiceErrorCode.REQUEST_TIME_OUT);
		}catch(Exception e)
		{
			try {
				try {
					System.out.println(((Object)e.getClass().getMethod("getBankErrorCode").invoke(e).getClass().getMethod("getCode").invoke((Object)e.getClass().getMethod("getBankErrorCode").invoke(e))));
				} catch (IllegalArgumentException e1) {
					// TODO Auto-generated catch block
					e1.printStackTrace();
				} catch (IllegalAccessException e1) {
					// TODO Auto-generated catch block
					e1.printStackTrace();
				} catch (InvocationTargetException e1) {
					// TODO Auto-generated catch block
					e1.printStackTrace();
				}
			} catch (SecurityException e1) {
				// TODO Auto-generated catch block
				e1.printStackTrace();
			} catch (NoSuchMethodException e1) {
				// TODO Auto-generated catch block
				e1.printStackTrace();
			}
		}*/
		

	}

public static String getValidAmount(String amount, String precision)
{
	String amountStr = "";
    try
    {
		int precisionInt = 0;   //modified by krishna on jan 29 06 return"0.00" replaced to amount = "0"
		
		if(amount == null || amount.trim().length()==0)
			amount = "0";

		
		if(precision==null || precision.trim().equals("") || precision.equals("0"))
			precisionInt = 0;
		else
			precisionInt = Integer.parseInt(precision);

    	amountStr = getValidAmount(new BigDecimal(amount), precisionInt);
    	
    
	}
    catch(Exception e)
    {
        e.printStackTrace();
    }
    return amountStr;
} 

public static String getValidAmount(BigDecimal amount, int precision)
{
	String amountStr = "";
	try
	{
		NumberFormat numFormat = NumberFormat.getInstance();
		numFormat.setMinimumFractionDigits(precision);
		numFormat.setMaximumFractionDigits(precision);

		BigDecimal bdAmount = amount;


		// RAMP # 5247
		// changed BigDecimal.ROUND_HALF_DOWN  to BigDecimal.ROUND_HALF_UP

		bdAmount = bdAmount.setScale(precision, BigDecimal.ROUND_HALF_UP);
		amountStr = numFormat.format(bdAmount.doubleValue());
		
		amountStr=amountStr.replace(",", "");
		amountStr=amountStr.replace(".", "");
	}
    catch(Exception e)
    {
       e.printStackTrace();
    }
    return amountStr;
} //End of String getValidAmount(BigDecimal amount, int precision)
	
}
