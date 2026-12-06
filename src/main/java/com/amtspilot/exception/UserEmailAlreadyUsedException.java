package com.amtspilot.exception;

import java.io.Serial;

public class UserEmailAlreadyUsedException extends RuntimeException {

	/**
	 * 
	 */
	@Serial
	private static final long serialVersionUID = 1L;

	public UserEmailAlreadyUsedException() {
		super("Diese Email ist schon vorhanden!");
	}

}
