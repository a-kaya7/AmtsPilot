package com.amtspilot.exception;

import java.io.Serial;

public class UserNameAlreadyUsedException extends RuntimeException {

	@Serial
	private static final long serialVersionUID = 1L;

	public UserNameAlreadyUsedException() {
		super("Login-Name ist schon vorhanden");
	}
}
