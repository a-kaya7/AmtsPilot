package com.amtspilot.service.dto;

import java.time.Instant;

public record UserDTO(
		Long id,
		String vorname,
		String nachname,
		String passwort,
		String email,
		boolean aktiv,
		String aktvitätsKey,
		String resetKey,
		Instant resetDate
		) {

}
