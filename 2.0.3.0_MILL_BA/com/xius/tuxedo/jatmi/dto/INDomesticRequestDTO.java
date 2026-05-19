package com.xius.tuxedo.jatmi.dto;

public class INDomesticRequestDTO extends INRequestDTO {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private CancelPinReqDTO cancelPinReqDTO;
	private String applicationType;
	private String replenishmentChannelType;
	private boolean isAsynchronousRecharge;
	private String altamiraUserId;
	private String  mediaType;
	private String  erReference;
	private String  packetOriginCode;

	

	/**
	 * @return the packetOriginCode
	 */
	public String getPacketOriginCode() {
		return packetOriginCode;
	}

	/**
	 * @param packetOriginCode the packetOriginCode to set
	 */
	public void setPacketOriginCode(String packetOriginCode) {
		this.packetOriginCode = packetOriginCode;
	}

	public String getAltamiraUserId() {
		return altamiraUserId;
	}

	public void setAltamiraUserId(String altamiraUserId) {
		this.altamiraUserId = altamiraUserId;
	}

	/**
	 * @return Returns the cancelPinReqDTO.
	 */
	public CancelPinReqDTO getCancelPinReqDTO() {
		return cancelPinReqDTO;
	}

	/**
	 * @param cancelPinReqDTO The cancelPinReqDTO to set.
	 */
	public void setCancelPinReqDTO(CancelPinReqDTO cancelPinReqDTO) {
		this.cancelPinReqDTO = cancelPinReqDTO;
	}
	

	/**
	 * @return Returns the applicationType.
	 */
	public String getApplicationType() {
		return applicationType;
	}

	/**
	 * @param applicationType The applicationType to set.
	 */
	public void setApplicationType(String applicationType) {
		this.applicationType = applicationType;
	}

	/**
	 * @return Returns the rechargeType.
	 */
	public String getReplenishmentChannelType() {
		return replenishmentChannelType;
	}

	/**
	 * @param rechargeType The rechargeType to set.
	 */
	public void setReplenishmentChannelType(String replenishmentChannelType) {
		this.replenishmentChannelType = replenishmentChannelType;
	}
	
	/**
	 * @return Returns the isAsynchronousRecharge.
	 */
	public boolean isAsynchronousRecharge() {
		return isAsynchronousRecharge;
	}

	/**
	 * @param isAsynchronousRecharge The isAsynchronousRecharge to set.
	 */
	public void setAsynchronousRecharge(boolean isAsynchronousRecharge) {
		this.isAsynchronousRecharge = isAsynchronousRecharge;
	}
	
	/**
	 * @return the mediaType
	 */
	public String getMediaType() {
		return mediaType;
	}

	/**
	 * @param mediaType the mediaType to set
	 */
	public void setMediaType(String mediaType) {
		this.mediaType = mediaType;
	}

	/**
	 * @return the erReference
	 */
	public String getErReference() {
		return erReference;
	}

	/**
	 * @param erReference the erReference to set
	 */
	public void setErReference(String erReference) {
		this.erReference = erReference;
	}

	public String toString()
	{
		StringBuffer strBuf = new StringBuffer(256);

		strBuf.append(" IN Domestic Request Values = {");
		strBuf.append("		applicationType="          	+ applicationType);
		strBuf.append(",	replenishmentChannelType="      + replenishmentChannelType);
		strBuf.append(",	cancelPinReqDTO="   		+ cancelPinReqDTO.toString());
		strBuf.append(" }");

		return strBuf.toString();
	}

	
}
