package com.proiot.process.domain;

public class BreakerShortInfo extends ProductShortInfo {
	  private float ratedVoltage;
	  public float getRatedVoltage() {
		return ratedVoltage;
	}
	public void setRatedVoltage(float ratedVoltage) {
		this.ratedVoltage = ratedVoltage;
	}
	private int ratedCurrent;
	  public int getRatedCurrent() {
		return ratedCurrent;
	}
	public void setRatedCurrent(int ratedCurrent) {
		this.ratedCurrent = ratedCurrent;
	}
	public float getRatedShortcutCurrent() {
		return ratedShortcutCurrent;
	}
	public void setRatedShortcutCurrent(float ratedShortcutCurrent) {
		this.ratedShortcutCurrent = ratedShortcutCurrent;
	}
	private float ratedShortcutCurrent;
	  

}
