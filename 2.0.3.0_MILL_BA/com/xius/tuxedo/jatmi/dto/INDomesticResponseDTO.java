package com.xius.tuxedo.jatmi.dto;

public class INDomesticResponseDTO extends INResponseDTO {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private CancelPinRspDTO cancelPinRspDTO;
	private String connectionID;

	/**
	 * @return Returns the cancelPinRspDTO.
	 */
	public CancelPinRspDTO getCancelPinRspDTO() {
		return cancelPinRspDTO;
	}

	/**
	 * @param cancelPinRspDTO The cancelPinRspDTO to set.
	 */
	public void setCancelPinRspDTO(CancelPinRspDTO cancelPinRspDTO) {
		this.cancelPinRspDTO = cancelPinRspDTO;
	}
	/**
	 * @return Returns the connectionID.
	 */
	public String getConnectionID() {
		return connectionID;
	}

	/**
	 * @param connectionID The connectionID to set.
	 */
	public void setConnectionID(String connectionID) {
		this.connectionID = connectionID;
	}


	public String toString()
	{
		StringBuffer strBuf = new StringBuffer(256);

		strBuf.append(" INDomestic Response Values = {");
		strBuf.append("		connectionID="          	+ connectionID);
		strBuf.append(",	cancelPinRspDTO="   		+ cancelPinRspDTO.toString());
		strBuf.append(" }");

		return strBuf.toString();
	}


}
