package com.java.sms.exception;

public class CustomeException extends Exception {

	private String sms;

	/**
	 * @return the sms
	 */
	public String getSms() {
		return sms;
	}

	/**
	 * @param sms the sms to set
	 */
	public void setSms(String sms) {
		this.sms = sms;
	}

	public CustomeException(String sms) {
		super();
		this.sms = sms;
	}
	
}
