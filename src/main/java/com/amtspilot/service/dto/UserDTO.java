package com.amtspilot.service.dto;

import java.time.Instant;

public record UserDTO(
		Long userId,
		String vorname,
		String nachname,
		String passwort,
		String email,
		boolean aktiv,
		String aktvitätsKey,
		Instant aktivitätsKeyAt,
		String resetKey,
		Instant resetDate
		) {

}
