package com.proiot.webservice;

import com.fasterxml.jackson.annotation.JsonProperty;

public class HFBomRequest extends HFEndCompleteRequest{
	@JsonProperty("IV_LAN")
	private String IV_LAN; 

    public String getIV_LAN() {
        return IV_LAN;
    }

    public void setIV_LAN(String IV_LAN) {
        this.IV_LAN = IV_LAN;
    }
}
