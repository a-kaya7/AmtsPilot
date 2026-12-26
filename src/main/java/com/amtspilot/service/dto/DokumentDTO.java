package com.amtspilot.service.dto;

import java.time.Instant;


public record DokumentDTO(
		
		Long documentId,
		String fileName,
		String contentType,
		byte[] fileData,
		Long fileSize,
		Instant datum
		) {

}
