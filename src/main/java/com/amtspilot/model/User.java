package com.amtspilot.model;


import jakarta.validation.constraints.NotBlank;


import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

import java.time.Instant;

import com.amtspilot.config.Constants;
import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "ap_user")
public class User {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "user_id")
	private Long userId;
	
	@JsonIgnore
	@NotBlank
	@Size(max = 255)
	@Column(name = "hash_passwort", length = 255, nullable = false)
	private String passwort;

	@NotBlank
	@Size(max = 50)
	@Column(name = "vor_name", length = 50)
	private String vorname; 
	
	@NotBlank
	@Size(max = 50)
	@Column(name = "nach_name", length = 50)
	private String nachname;
	
	@NotBlank
	@Pattern(regexp = Constants.LOGIN_REGEX)
	@Size(min = 5, max = 50)
	@Column(name = "email", length = 50, unique = true)
	private String email;
	
	@NotNull
	@Column(nullable = false)
	private boolean aktiv = false;
	
	@JsonIgnore
	@Size(max = 20)
	@Column(name = "aktivitäts_key", length = 20)
	private String aktivitätsKey;
	
	@JsonIgnore
	@Column(name = "aktivitäts_key_at")
	public Instant aktivitätsKeyAt;
	
	@JsonIgnore
	@Size(max = 20)
	@Column(name = "reset_key", length = 20)
	private String resetKey;
	
	@JsonIgnore
	@Column(name = "reset_key_at")
	public Instant resetKeyAt;
	

	public Long getUserId() {
		return userId;
	}

	public void setUserId(Long userId) {
		this.userId = userId;
	}

	public String getPasswort() {
		return passwort;
	}

	public void setPasswort(String passwort) {
		this.passwort = passwort;
	}

	public String getVorname() {
		return vorname;
	}

	public void setVorname(String vorname) {
		this.vorname = vorname;
	}

	public String getNachname() {
		return nachname;
	}

	public void setNachname(String nachname) {
		this.nachname = nachname;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public boolean isAktiv() {
		return aktiv;
	}

	public void setAktiv(boolean aktiv) {
		this.aktiv = aktiv;
	}

	public String getAktivitätsKey() {
		return aktivitätsKey;
	}

	public void setAktivitätsKey(String aktivitätsKey) {
		this.aktivitätsKey = aktivitätsKey;
	}

	public Instant getAktivitätsKeyAt() {
		return aktivitätsKeyAt;
	}

	public void setAktivitätsKeyAt(Instant aktivitätsKeyAt) {
		this.aktivitätsKeyAt = aktivitätsKeyAt;
	}

	public String getResetKey() {
		return resetKey;
	}

	public void setResetKey(String resetKey) {
		this.resetKey = resetKey;
	}
	
	
	public Instant getResetKeyAt() {
		return resetKeyAt;
	}

	public void setResetKeyAt(Instant resetKeyAt) {
		this.resetKeyAt = resetKeyAt;
	}

	@Override
	public boolean equals(Object o) {
		
		if(this == o) {
			return true;
		}
		if(!(o instanceof User other)) {
			return false;
		}
		return userId != null && userId.equals(other.userId);
	}
	
	public int hashCode() {
		return User.class.hashCode();
	}
}
