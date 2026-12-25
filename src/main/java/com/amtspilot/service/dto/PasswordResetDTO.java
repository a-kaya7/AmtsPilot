package com.amtspilot.service.dto;

public record PasswordResetDTO(
		String email,
		String newPasswort
		) {

}
