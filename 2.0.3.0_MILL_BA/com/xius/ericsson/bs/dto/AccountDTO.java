package com.xius.ericsson.bs.dto;

import java.util.ArrayList;
import java.util.List;


public class AccountDTO {
    public List<DedicatedAccountDTO> dedicatedAccountInformation = new ArrayList<>();
    

	@Override
	public String toString() {
		return "AccountDTO [dedicatedAccountInformation=" + dedicatedAccountInformation + "]";
	}
}



