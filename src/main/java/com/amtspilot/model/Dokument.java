package com.amtspilot.model;

import java.time.Instant;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "ap_document")
public class Dokument {
	
	
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "document_id")
	private Long documentId;
	
	@NotBlank
	@Size(max = 50)
	@Column(name = "file_name", length = 50)
	private String fileName;
	
	@NotBlank
	@Size(max = 50)
	@Column(name = "content_Type", length = 50)
	private String contentType;
	
	@NotNull
    @Column(name = "file_data", nullable = false)
    private byte[] fileData;

    @Positive
    @Column(name = "file_size", nullable = false)
    private Long fileSize;
    	
	@Column(name = "hochlade_datum", nullable = false, updatable = false)
	private Instant hochladeDatum;

	
	

	public Long getDocumentId() {
		return documentId;
	}

	public void setDocumentId(Long documentId) {
		this.documentId = documentId;
	}

	public User getUser() {
		return user;
	}

	public void setUser(User user) {
		this.user = user;
	}

	public String getFileName() {
		return fileName;
	}

	public void setFileName(String fileName) {
		this.fileName = fileName;
	}

	public String getContentType() {
		return contentType;
	}

	public void setContentType(String contentType) {
		this.contentType = contentType;
	}

	public byte[] getFileData() {
		return fileData;
	}

	public void setFileData(byte[] fileData) {
		this.fileData = fileData;
	}

	public Long getFileSize() {
		return fileSize;
	}

	public void setFileSize(Long fileSize) {
		this.fileSize = fileSize;
	}

	public Instant getHochladeDatum() {
		return hochladeDatum;
	}

	public void setHochladeDatum(Instant hochladeDatum) {
		this.hochladeDatum = hochladeDatum;
	}

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "user_id", nullable = false)
	private User user;
	
	@Override
	public boolean equals(Object o) {
		
		if(this == o) {
			return true;
		}
		if(!(o instanceof Dokument other)) {
			return false;
		}
		return documentId != null && documentId.equals(other.documentId);
	}
	
	@Override
	public int hashCode() {
		return Dokument.class.hashCode();
	}

}
