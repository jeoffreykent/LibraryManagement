package com.jlama.librarymanagement.constant;

public enum ResponseStatus {

	SUCCESS(1 ,"Success"),
	FAILURE(2, "Failure");
	
	private final int code;
	private final String value;
	
	ResponseStatus(int code, String value) {
		this.code = code;
		this.value = value;
	}
	
	public int getCode() {
		return code;
	}
	
	public String getValue() {
		return value;
	}
}
