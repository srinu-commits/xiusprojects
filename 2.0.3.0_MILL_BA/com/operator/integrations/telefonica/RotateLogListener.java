package com.operator.integrations.telefonica;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.PrintStream;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Timer;
import java.util.TimerTask;
import org.apache.log4j.Logger;
import org.jpos.core.Configurable;
import org.jpos.core.Configuration;
import org.jpos.core.ConfigurationException;
import org.jpos.util.DefaultTimer;
import org.jpos.util.Destroyable;
import org.jpos.util.LogEvent;

public class RotateLogListener extends SimpleLogListener
  implements Configurable, Destroyable
{
	Logger logger=Logger.getLogger(RotateLogListener.class);
	
  FileOutputStream f;
  String logName;
  String baseFileName;
  int maxCopies;
  long sleepTime;
  long maxSize;
  Rotate rotate;
  public static final int CHECK_INTERVAL = 100;
  public static final long DEFAULT_MAXSIZE = 10000000L;
  DateFormat dateFmt = new SimpleDateFormat("-yyyy-MM-dd-HH-mm-ss");
  String isTimerEnabled="N";
  static String lastDate;


  public RotateLogListener()
  {
  }

  public void setConfiguration(Configuration cfg)
    throws ConfigurationException
  {
	  try
	    {
    this.maxCopies = Integer.parseInt(cfg.get("copies"));
    this.sleepTime = Long.parseLong((new Long(cfg.get("window").length()==0?"86400":cfg.get("window")) * 1000)+"");
    this.maxSize = getMaxFileSize(cfg.get("maxsize"));
    this.isTimerEnabled=cfg.get("timer");//Y or N 
    this.logName = cfg.get("file");
    this.baseFileName=cfg.get("file");
    
    logger.info(" RotateLogListener Configuration..");
    logger.info("maxCopies "+this.maxCopies );
    logger.info("sleepTime.."+this.sleepTime);
    logger.info("logName..."+this.logName);
    logger.info("maxSize.."+ this.maxSize);
    logger.info("IsTimerEnabled.."+this.isTimerEnabled);
  
    File tempParent=new File(new File(this.logName).getParent());
    if(!tempParent.exists())
    	tempParent.mkdirs();
    RotateLogListener.lastDate=getDateWithFormat();
    logger.info("RotateLogListener.lastDate1.."+RotateLogListener.lastDate);

    
      openLogFile();
     
    } catch (Exception e) {
      throw new ConfigurationException(e);
    }
    if("Y".equalsIgnoreCase(isTimerEnabled))
    { 
    	Timer timer = DefaultTimer.getTimer();
    	if (this.sleepTime != 0L)
    		timer.schedule(this.rotate = new Rotate(), this.sleepTime, this.sleepTime); 
    }
  }

  public synchronized LogEvent log(LogEvent ev) {
  
	  if("N".equalsIgnoreCase(isTimerEnabled))//if timer is disabled
		  checkSize();
    return super.log(ev); 
    }

  protected synchronized void openLogFile() throws IOException {
    if (this.f != null)
      this.f.close();
   
    
    this.f = new FileOutputStream(this.logName, true);
    setPrintStream(new PrintStream(this.f));
  }
  protected synchronized void closeLogFile() throws IOException {
    if (this.f != null)
      this.f.close();
    this.f = null;
  }

  public synchronized void logRotate() throws IOException
  {
    super.close();
    setPrintStream(null);
    closeLogFile();
 
    File oldFile=new File(this.logName);
    logger.info("RotateLogListener.lastDate4.."+RotateLogListener.lastDate);

    File newFile=new File(this.baseFileName + RotateLogListener.lastDate);
    oldFile.renameTo(newFile);
    openLogFile();
  }
  private String getDateWithFormat()
  {
	  return dateFmt.format(new Date());
  }
  protected synchronized void logDebug(String msg) {
    if (this.p != null) {
      this.p.println("<log realm=\"rotate-log-listener\" at=\"" + new Date().toString() + "\">");
      this.p.println("   " + msg);
      this.p.println("</log>");
    }
  }

  protected void checkSize() {
	  File logFile = new File(this.logName);

    if (logFile.length() > this.maxSize)
      try {
        logDebug("maxSize (" + this.maxSize + ") threshold reached");
       
        logRotate();
        RotateLogListener.lastDate=getDateWithFormat();
        logger.info("RotateLogListener.lastDate2.."+RotateLogListener.lastDate);

      } catch (IOException e) {
        e.printStackTrace(System.err);
      }
  }

  public void destroy()
  {
    if (this.rotate != null)
      this.rotate.cancel();
    try {
      closeLogFile();
    }
    catch (IOException e)
    {
    }
  }
  
  private long getMaxFileSize(String size)
  {
	  long maxFileSize=10000000L;//defalut 10MB
	  
	  try
	  {
	  if(size==null||size.trim().length()==0)
		  return maxFileSize;
	  else
		  maxFileSize=(new Long(size))*1024*1024;//converting into mb
	  }catch(Exception e){};
	  
	  return maxFileSize;
  }
  
  
  public class Rotate extends TimerTask
  {
    public Rotate()
    {
    }

    public void run()
    {
      try
      {
        RotateLogListener.this.logDebug("time exceeded - log rotated");
        RotateLogListener.this.logRotate();
        RotateLogListener.lastDate=getDateWithFormat();
        logger.info("RotateLogListener.lastDate3.."+RotateLogListener.lastDate);

      } catch (IOException e) {
        e.printStackTrace(System.err);
      }
    }
  }
}