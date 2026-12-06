package com.amtspilot.service.dto;

import java.time.Instant;

public record UserDTO(
		Long id,
		String login,
		String passwort,
		String vorname,
		String nachname,
		String email,
		boolean aktiv,
		String aktvitätsKey,
		String resetKey,
		Instant resetDate
		) {

}
