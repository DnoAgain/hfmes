package com.proiot.qc.domain;

import com.proiot.frame.domain.BaseObject;

public class TestSummary  extends BaseObject{
	private int breakinResult=-1;
	private int charactersResult=-1;
	private int withstandvoltageResult=-1;
	private int finalSwitchonoffResult=-1;
	private int finalResistanceResult=-1;
	private int finalLineResult=-1;
	private int finalWithstandVoltageResult=-1;
	public int getBreakinResult() {
		return breakinResult;
	}
	public int getCharactersResult() {
		return charactersResult;
	}
	public int getWithstandvoltageResult() {
		return withstandvoltageResult;
	}
	public int getFinalSwitchonoffResult() {
		return finalSwitchonoffResult;
	}
	public int getFinalResistanceResult() {
		return finalResistanceResult;
	}
	public int getFinalLineResult() {
		return finalLineResult;
	}
	public int getFinalWithstandVoltageResult() {
		return finalWithstandVoltageResult;
	}
	public void setBreakinResult(int breakinResult) {
		this.breakinResult = breakinResult;
	}
	public void setCharactersResult(int charactersResult) {
		this.charactersResult = charactersResult;
	}
	public void setWithstandvoltageResult(int withstandvoltageResult) {
		this.withstandvoltageResult = withstandvoltageResult;
	}
	public void setFinalSwitchonoffResult(int finalSwitchonoffResult) {
		this.finalSwitchonoffResult = finalSwitchonoffResult;
	}
	public void setFinalResistanceResult(int finalResistanceResult) {
		this.finalResistanceResult = finalResistanceResult;
	}
	public void setFinalLineResult(int finalLineResult) {
		this.finalLineResult = finalLineResult;
	}
	public void setFinalWithstandVoltageResult(int finalWithstandVoltageResult) {
		this.finalWithstandVoltageResult = finalWithstandVoltageResult;
	}
	@Override
	public String toString() {
		StringBuffer bf = new StringBuffer();
		bf.append("breakinResult="+this.getBreakinResult());
		return bf.toString();
	}

}
