package com.proiot.plc.domain;

import com.proiot.bas.domain.ProductlineWorkstation;

public class RFIDMovement {
	ProductlineWorkstation fromwk;
	ProductlineWorkstation towk;
	public ProductlineWorkstation getFromwk() {
		return fromwk;
	}
	public void setFromwk(ProductlineWorkstation fromwk) {
		this.fromwk = fromwk;
	}
	public ProductlineWorkstation getTowk() {
		return towk;
	}
	public void setTowk(ProductlineWorkstation towk) {
		this.towk = towk;
	}
}
