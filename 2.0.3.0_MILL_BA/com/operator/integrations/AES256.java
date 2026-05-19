package com.operator.integrations;

import java.security.MessageDigest;
import java.util.Arrays;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
	 
	public class AES256 {
	 
	    private static SecretKeySpec secretKey;
	    private static byte[] key;
	    static Cipher cipher;
	    
	     static 
	    {
	    	String myKey = "QfHQ&pWLSTK1EHgyawASVSxSbAJjsWmR";
	        MessageDigest sha = null;
	        try {
	            key = myKey.getBytes("UTF-8");
	            //sha = MessageDigest.getInstance("SHA-1");
	            //key = sha.digest(key);
	            key = Arrays.copyOf(key, 32);
	            secretKey = new SecretKeySpec(key, "AES");
	            
	        }
	        catch (Exception e) {
	            e.printStackTrace();
	        }
	    }
	 
			    private static String doEncrypt(String strToEncrypt)
	    {
	        try
	        {
			            Cipher cipher = Cipher.getInstance("AES/ECB/NoPadding");
	            cipher.init(Cipher.ENCRYPT_MODE, secretKey);
	            String encrptedData=toHEX(cipher.doFinal(strToEncrypt.getBytes("UTF-8")));

	            return encrptedData;
	        }
	        catch (Exception e)
	        {
	        	e.printStackTrace();
	        }
	        return null;
			    }
	    
			    public static String padDelimiterToData(String value,int length,boolean isRightSide,String delimiter)
	    {
					StringBuffer orginalValue=isRightSide?new StringBuffer(value):new StringBuffer();
					
					for(int i=0;i<length;i++)
						orginalValue.append(delimiter);
					
					if(!isRightSide)
						orginalValue.append(value);
					
					return orginalValue.toString();
				}
			   
			    public static byte[] encrypt(String strToEncrypt)
	        {
	        	System.out.println("Before Encryption::"+strToEncrypt);
			        System.out.println("DataLength::"+strToEncrypt.length());

			        StringBuffer buffer=new StringBuffer();
			        int start=0;
			        int end=0;

			        while(end<strToEncrypt.length())
	        {
			        	start=end;
			        	end=end+16;
			        	if(end>strToEncrypt.length())
			        		strToEncrypt=padDelimiterToData(strToEncrypt,end-strToEncrypt.length(),true," ");
	    
			        	buffer.append(doEncrypt(strToEncrypt.substring(start,end)));
	    
			        }
		        	System.out.println("After Encryption::"+buffer.toString());
	 

			        return hex2byte(buffer.toString());
			    }
			    
			
	 
	    public static String decrypt(byte[] strToDecrypt)
	    {
	        try
	        {
	        	System.out.println("Before Decryption::"+strToDecrypt);

	            Cipher cipher = Cipher.getInstance("AES/ECB/NoPadding");
	            cipher.init(Cipher.DECRYPT_MODE, secretKey);
	            String decryptedData=new String(cipher.doFinal(strToDecrypt));
	            
	        	System.out.println("After Decryption::"+decryptedData);

	            return decryptedData;
	        }
	        catch (Exception e)
	        {
	            e.printStackTrace();
	        }
	        return null;
	    }
	
	    public static final char[] HEX_DIGITS = {
					'0','1','2','3','4','5','6','7','8','9','A','B','C','D','E','F'
		};
	    public static String toHEX (byte[] ba) {
			int length = ba.length;
			char[] buf = new char[length * 3];
			for (int i = 0, j = 0, k; i < length; ) {
				k = ba[i++];
				buf[j++] = HEX_DIGITS[(k >>> 4) & 0x0F];
				buf[j++] = HEX_DIGITS[ k        & 0x0F];
				buf[j++] = ' ';
			}
			return new String(buf).replaceAll(" ", "");
		}
	    public static byte[] hex2byte(String hex) {
			int len = hex.length();
			byte[] buf = new byte[((len + 1) / 2)];

			int i = 0, j = 0;
			if ((len % 2) == 1)
				buf[j++] = (byte) hexDigit(hex.charAt(i++));

			while (i < len) {
				buf[j++] = (byte) ((hexDigit(hex.charAt(i++)) << 4) |
						hexDigit(hex.charAt(i++)));
			}
			return buf;
		}
	    public static int hexDigit(char ch) {
			if (ch >= '0' && ch <= '9')
				return ch - '0';
			if (ch >= 'A' && ch <= 'F')
				return ch - 'A' + 10;
			if (ch >= 'a' && ch <= 'f')
				return ch - 'a' + 10;

			return(0);	// any other char is treated as 0
		}
}

	

