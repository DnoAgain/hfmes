package com.proiot.process.domain;

public class PollTraceDetail extends PartsTraceDetail {
    private char phrase;
    private short pollMinTemp;

	public short getPollMinTemp() {
		return pollMinTemp;
	}

	public void setPollMinTemp(short pollMinTemp) {
		this.pollMinTemp = pollMinTemp;
	}

	public char getPhrase() {
		return phrase;
	}

	public void setPhrase(char phrase) {
		this.phrase = phrase;
	}
	
	
}
