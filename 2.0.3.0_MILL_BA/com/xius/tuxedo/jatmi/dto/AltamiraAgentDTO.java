package com.xius.tuxedo.jatmi.dto;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.Hashtable;
import java.util.List;

import com.xius.ericsson.bs.dto.DedicatedAccountDTO;
import com.xius.ericsson.bs.dto.GeneralGetDedicatedAccountInformationResponseDTO;

public class AltamiraAgentDTO implements Serializable,Cloneable {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = -2071608091500569231L;
	private Hashtable agentDTO;
	
	public AltamiraAgentDTO() {
		agentDTO = new Hashtable();
	}
	
	public void setValue(String key, String value){
		agentDTO.put(key, value);
	}
	
	public void setListValues(String key, ArrayList value){
		agentDTO.put(key, value);
	}
	
	public String getValue(String key){
		return (agentDTO.containsKey(key))?((String)agentDTO.get(key)):("");
	}
	
	public ArrayList getListValues(String key){
		return (agentDTO.containsKey(key))?((ArrayList)agentDTO.get(key)): null;
	}
		
	public Enumeration getMessageKeys(){
		return agentDTO.keys();
	}
	public String toString() {
		return agentDTO.toString();
	}
	
	public void setDedicatedAccountDTOListValues(String key, List<DedicatedAccountDTO> dedicatedAccountInformation){
		agentDTO.put(key, dedicatedAccountInformation);
	}
	
	public List<DedicatedAccountDTO> getDedicatedAccountDTOListValues(String key) {
	    return (List<DedicatedAccountDTO>) agentDTO.get(key);
	}
	
	public void setGeneralGetDedicatedAccountInformationResponseDTO(String key, GeneralGetDedicatedAccountInformationResponseDTO generalGetDedicatedAccountInformationResponseDTO){
		agentDTO.put(key, generalGetDedicatedAccountInformationResponseDTO);
	}
	
	public GeneralGetDedicatedAccountInformationResponseDTO getGeneralGetDedicatedAccountInformationResponseDTO(String key) {
	    return (GeneralGetDedicatedAccountInformationResponseDTO) agentDTO.get(key);
	}
	
	// Overriding clone() method of Object class
	   public Object clone()throws CloneNotSupportedException{  
		return (AltamiraAgentDTO)super.clone();  
	   }
	
}
