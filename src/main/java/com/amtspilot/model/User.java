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
	private Long id;
	
	@NotBlank
	@Pattern(regexp = Constants.LOGIN_REGEX)
	@Size(min = 1, max = 50)
	@Column(length = 50, unique = true, nullable = false)
	private String login;
	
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
	@Size(max = 20)
	@Column(name = "reset_key", length = 20)
	private String resetKey;
	
	@Column(name = "reset_Date")
	private Instant resetDate = null;
	
	

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getLogin() {
		return login;
	}

	public void setLogin(String login) {
		this.login = login;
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

	public String getResetKey() {
		return resetKey;
	}

	public void setResetKey(String resetKey) {
		this.resetKey = resetKey;
	}

	public Instant getResetDate() {
		return resetDate;
	}

	public void setResetDate(Instant resetDate) {
		this.resetDate = resetDate;
	}

	@Override
	public boolean equals(Object o) {
		
		if(this == o) {
			return true;
		}
		if(!(o instanceof User)) {
			return false;
		}
		return id != null && id.equals(((User)o).id);
	}
	
	public int hashCode() {
		return getClass().hashCode();
	}
}
