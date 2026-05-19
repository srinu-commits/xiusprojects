package com.operator.integrations.telefonica;


import java.io.PrintStream;

import org.apache.log4j.Level;
import org.apache.log4j.xml.DOMConfigurator;
import org.jpos.core.Configuration;
import org.jpos.core.ConfigurationException;
import org.jpos.core.ReConfigurable;
import org.jpos.util.LogEvent;
import org.jpos.util.LogListener;

public class SimpleLogListener
  implements LogListener,ReConfigurable
{
  PrintStream p;
  private Level _level;

  public SimpleLogListener()
  {
    this.p = System.out;
  }
  public SimpleLogListener(PrintStream p) {
    this();
    setPrintStream(p);
  }
  public synchronized void setPrintStream(PrintStream p) {
    this.p = p;
  }
  public synchronized void close() {
    if (this.p != null) {
      this.p.close();
      this.p = null;
    }
  }

  public synchronized LogEvent log(LogEvent ev) { if (this.p != null) {
      ev.dump(this.p, "");
      this.p.flush();
    }
    return ev;
  }
  public void setLevel(int level) {
	    this._level = Level.toLevel(level);
	  }

	  public void setLevel(String level) {
	    this._level = Level.toLevel(level);
	  }
@Override
public void setConfiguration(Configuration cfg) throws ConfigurationException {
	// TODO Auto-generated method stub
	String config = cfg.get("config");
    long watch = cfg.getLong("watch");

    if (watch == 0L) {
      watch = 60000L;
    }
    if ((config != null) && (!(config.trim().equals("")))) {
      DOMConfigurator.configureAndWatch(config, watch);
    }
    setLevel(cfg.get("priority"));
	
}
}