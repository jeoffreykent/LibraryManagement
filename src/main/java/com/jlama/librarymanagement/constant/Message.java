package com.jlama.librarymanagement.constant;

public enum Message {

	CREATE_BOOK_SUCCESS("Book created successfully."),
	
	BORROW_BOOK_SUCCESS("Book borrowed successfully."),
	
	UPDATE_BORROWER_SUCCESS("Borrower updated successfully.")
	
	;
	
	private final String value;
	
	Message(String value) {
		this.value = value;
	}
	
	public String getValue() {
		return value;
	}
}
