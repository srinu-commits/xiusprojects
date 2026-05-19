package com.operator.integrations.telefonica;

import java.io.IOException;
import java.net.ServerSocket;
import org.jpos.core.Configuration;
import org.jpos.core.ConfigurationException;
import org.jpos.iso.BaseChannel;
import org.jpos.iso.ISOException;
import org.jpos.iso.ISOMsg;
import org.jpos.iso.ISOPackager;
import org.jpos.iso.ISOUtil;

/*
 * This channel is same as NACCchannel 
 * only difference is this channels used to pad '3' value at the end of every ISOMsg response
 * before writing to the client socket 
 * and also increasing msg length to one. 
 * For mexico client only.
 */

public class ETXNACChannel extends BaseChannel
{
  boolean tpduSwap = true;

  public ETXNACChannel()
  {
  }

  public ETXNACChannel(String host, int port, ISOPackager p, byte[] TPDU)
  {
    super(host, port, p);
    this.header = TPDU;
  }

  public ETXNACChannel(ISOPackager p, byte[] TPDU)
    throws IOException
  {
    super(p);
    this.header = TPDU;
  }

  public ETXNACChannel(ISOPackager p, byte[] TPDU, ServerSocket serverSocket)
    throws IOException
  {
    super(p, serverSocket);
    this.header = TPDU; }

  protected void sendMessageLength(int len) throws IOException {
	  	  System.out.println("sendMessageLength"+len);
	  	//added for mexico req::
        len++;  
    this.serverOut.write(len >> 8);
    this.serverOut.write(len); 
    }


protected void sendMessageTrailler(ISOMsg m, int len) throws IOException {
            System.out.println("SendMessageTrailler");

//added for mexico req::
this.serverOut.write(ISOUtil.ETX);
  }

  protected int getMessageLength() throws IOException, ISOException {

		System.out.println("MessageLength()");
		byte[] b = new byte[2];
		this.serverIn.readFully(b, 0, 2);
		System.out.println("MessageLength() : " + (new String(b)));
		int rt = (int) (((((int) b[0]) & 0xFF) << 8) | (((int) b[1]) & 0xFF));

		System.out.println("ETXNACChannel:Return Message length: " + rt);

		System.out
				.println("ETXNACChannel:Return Message length: (after adjustment)"
						+ rt);

		return rt;
  }

  protected void sendMessageHeader(ISOMsg m, int len) throws IOException
 {
		byte[] h = m.getHeader();
		System.out.println("sendMessageHeader 1 " + tpduSwap);

		if (h != null) {
			System.out.println("send header in String " + (new String(h)));

			System.out.println("sendMessageHeader h 2 " + h.length);
			if ((this.tpduSwap) && (h.length == 5)) {

				System.out.println("sendMessageHeader h 3 " + h.length);
				byte[] tmp = new byte[2];
				System.arraycopy(h, 1, tmp, 0, 2);
				System.arraycopy(h, 3, h, 1, 2);
				System.arraycopy(tmp, 0, h, 3, 2);
				System.out.println("after send header in String "
						+ (new String(h)));
			}
		} else
			h = this.header;
		if (h != null) {
			System.out.println(" RES Header in hex decimal : "
					+ ISOUtil.hexString(h));
			System.out.println("before sending to client in String "
					+ (new String(h)));
			this.serverOut.write(h);
		}
	}

  public void setHeader(String header)
  {
	  System.out.println("setHeader"+header);
    super.setHeader(ISOUtil.str2bcd(header, false));
  }

  public void setConfiguration(Configuration cfg) throws ConfigurationException
  {
	  System.out.println("setConfiguration");
    super.setConfiguration(cfg);
    this.tpduSwap = cfg.getBoolean("tpdu-swap", true);
  }
}