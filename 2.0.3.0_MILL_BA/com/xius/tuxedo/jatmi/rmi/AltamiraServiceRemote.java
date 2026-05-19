package com.xius.tuxedo.jatmi.rmi;
import java.rmi.RemoteException;

import com.xius.tuxedo.jatmi.dto.AltamiraAgentDTO;

public interface AltamiraServiceRemote extends java.rmi.Remote
{
	public AltamiraAgentDTO serviceConnection(AltamiraAgentDTO dto,String reqType)throws RemoteException;
	
	/********phase 3 DEV****/
	public void serviceDisConnect() throws RemoteException;
}