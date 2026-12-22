package com.example.banking.exception;

public class DuplicateEmailException extends RuntimeException{
	
	private static final long serialVersionUID = 1L;

	public DuplicateEmailException(String msg) {
		
		super(msg);
	}

}
