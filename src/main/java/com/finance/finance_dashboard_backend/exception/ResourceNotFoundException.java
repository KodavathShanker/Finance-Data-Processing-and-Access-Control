package com.finance.finance_dashboard_backend.exception;



public class ResourceNotFoundException extends RuntimeException {
	private static final  long serialVersionUID = 1L;
	public ResourceNotFoundException(String message) {
        super(message);
    }
}
