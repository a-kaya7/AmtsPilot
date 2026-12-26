package com.amtspilot.service;



import java.security.SecureRandom;
import java.time.Instant;
import java.util.Base64;
import java.util.Optional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.amtspilot.exception.UserEmailAlreadyUsedException;
import com.amtspilot.model.User;
import com.amtspilot.repository.UserRepository;
import com.amtspilot.service.dto.PasswordResetDTO;
import com.amtspilot.service.dto.UserDTO;

@Service
@Transactional
public class UserService {

	// für LOG
	private static final Logger LOG = LoggerFactory.getLogger(UserService.class);

	// für aktivitätsKey
	private static final SecureRandom SECURE_RANDOM = new SecureRandom();

	// Dependency Injektion

	private final UserRepository userRepository;

	private final PasswordEncoder passwordEncoder;

	public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
		this.userRepository = userRepository;
		this.passwordEncoder = passwordEncoder;

	}

	/**
	 * die Methode registriert die Nutzer.
	 * 
	 * @param userDTO
	 * @return
	 * @throws
	 */
	public User registrieren(UserDTO userDTO) {

		userRepository.findByEmailIgnoreCase(userDTO.email().toLowerCase()).ifPresent(vorhandenerUser -> {

			boolean loeschen = loeschenNichtAktivUser(vorhandenerUser);

			if (loeschen == false) {
				throw new UserEmailAlreadyUsedException();
			}
		});

		User newUser = new User();

		String hashedPasswort = passwordEncoder.encode(userDTO.passwort());

		newUser.setVorname(userDTO.vorname());
		newUser.setNachname(userDTO.nachname());
		newUser.setPasswort(hashedPasswort);
		newUser.setEmail(userDTO.email().toLowerCase());
		newUser.setAktiv(false);
		newUser.setAktivitätsKey(generateActivationKey());
		newUser.setAktivitätsKeyAt(Instant.now());
		userRepository.save(newUser);
		LOG.debug("Registriert:  Information für User: {}", newUser);
		return newUser;

	}

	public User loginUser(String email, String passwort) {
		Optional<User> user = userRepository.findByEmailIgnoreCase(email);

		if (user.isPresent()) {
			if (user.get().isAktiv() == true &&
				user.get().getEmail().equals(email) &&
				passwordEncoder.matches(passwort, user.get().getPasswort())) {
				return user.get();
			}
		}

		return null;

	}
	
	public User passwortResetRequest(String email) {

		Optional<User> user = userRepository.findByEmailIgnoreCase(email);
		if (user.isPresent()) {
			if (user.get().isAktiv() == true) {
				user.get().setResetKey(generateResetKey());
				user.get().setResetKeyAt(Instant.now());
				return user.get();
			}

		}

		return null;

	}
	
	public User passwortReset(PasswordResetDTO resetDTO) {

		Optional<User> user = userRepository.findByEmailIgnoreCase(resetDTO.email());

		if (user.isPresent()) {

			if (user.get().getResetKey() != null && 
					user.get().getResetKey().equals(resetDTO.resetKey()) && 
					user.get().getResetKeyAt() != null) {
				Instant resetKeyTime = user.get().getResetKeyAt().plusSeconds(900);
				if (!Instant.now().isBefore(resetKeyTime)) {
					throw new IllegalArgumentException("Reset-Key ist abgelaufen.");
				}
				if (user.get().isAktiv() == true) {
					String newPasswort = passwordEncoder.encode(resetDTO.newPasswort());
					user.get().setPasswort(newPasswort);
					user.get().setResetKey(null);
					return user.get();

				}

			}
		}
		return null;
	}

	/**
	 * 
	 * @return random code für Aktivität
	 */
	public String generateActivationKey() {
		byte[] bytes = new byte[10];
		SECURE_RANDOM.nextBytes(bytes);
		return Base64.getUrlEncoder().withoutPadding().encodeToString(bytes);
	}
	
	/**
	 * 
	 * @return random code für resetKey
	 */
	public String generateResetKey() {
		byte[] bytes = new byte[10];
		SECURE_RANDOM.nextBytes(bytes);
		return Base64.getUrlEncoder().withoutPadding().encodeToString(bytes);
	}

	/**
	 * 
	 * @param vorhandenerUser
	 * @return
	 */
	public boolean loeschenNichtAktivUser(User vorhandenerUser) {

		if (vorhandenerUser.isAktiv()) {
			return false;
		}
		userRepository.delete(vorhandenerUser);
		return true;
	}

	public boolean aktitätRegistieren(String key) {

		Optional<User> user = userRepository.findByAktivitätsKey(key);

		if (user.isPresent()) {

			if (user.get().getAktivitätsKey() != null && user.get().getAktivitätsKey().equals(key)
					&& user.get().getAktivitätsKeyAt() != null) {
				Instant aktivitätsKeyTime = user.get().getAktivitätsKeyAt().plusSeconds(900);
				if (!Instant.now().isBefore(aktivitätsKeyTime)) {
					throw new IllegalArgumentException("Aktivitätskey ist abgelaufen.");
				}
				user.get().setAktiv(true);
				user.get().setAktivitätsKey(null);
				return true;
			}

		}
		return false;
	}

}
