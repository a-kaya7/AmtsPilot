package com.amtspilot.controller;

import java.util.Optional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.amtspilot.exception.UserEmailAlreadyUsedException;
import com.amtspilot.model.User;
import com.amtspilot.repository.UserRepository;
import com.amtspilot.service.MailService;
import com.amtspilot.service.UserService;
import com.amtspilot.service.dto.LoginDTO;
import com.amtspilot.service.dto.PasswordResetDTO;
import com.amtspilot.service.dto.PasswordResetRequestDTO;
import com.amtspilot.service.dto.UserDTO;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/user")
public class UserController {

	private static final Logger LOG = LoggerFactory.getLogger(UserController.class);

	private final UserService userService;

	private final UserRepository userRepository;

	private final MailService mailService;

	public UserController(UserService userService, UserRepository userRepository, MailService mailService) {
		this.userService = userService;
		this.userRepository = userRepository;
		this.mailService = mailService;
	}

	@PostMapping("/registrieren")
	public ResponseEntity<String> registrieren(@Valid @RequestBody UserDTO userDTO) {
		LOG.debug("User registrieren! ", userDTO);

		if (userDTO.userId() != null) {
			throw new IllegalArgumentException("User ist vorhanden");
		}

		else if (userRepository.findByEmailIgnoreCase(userDTO.email()).isPresent()) {
			throw new UserEmailAlreadyUsedException();
		}
		User newUser = userService.registrieren(userDTO);
		mailService.sendeAktitätsMail(newUser);
		return new ResponseEntity<>("Benutzer wurde registriert.", HttpStatus.CREATED);
	}

	@PostMapping("/login")
	public ResponseEntity<String> login(@RequestBody LoginDTO loginDTO) {

		if (loginDTO.email() == null || loginDTO.passwort() == null
				|| loginDTO.email().isBlank() || loginDTO.passwort().isBlank()) {
			return ResponseEntity.badRequest().body("E-Mail oder Passwort darf nicht leer sein!");
		}
		User loginUser = userService.loginUser(loginDTO.email().toLowerCase(), loginDTO.passwort());

		if (loginUser == null) {
			return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("E-Mail oder Passwort ist falsch!");
		}
		return ResponseEntity.ok("Login erfolgreich!");
	}
	
	@PostMapping("/requestpasswortreset")
	public ResponseEntity<String> passwortReset(@RequestBody PasswordResetRequestDTO resetDTO){
		if(resetDTO.email() == null || resetDTO.email().isBlank()) {
			return ResponseEntity.badRequest().body("E-Mail darf nicht leer sein!");
		}
		
		userService.passwortResetRequest(resetDTO.email().toLowerCase());
		Optional<User> user = userRepository.findByEmailIgnoreCase(resetDTO.email());
		mailService.sendePasswortResetMail(user.get().getResetKey());
		
		return ResponseEntity.ok("Passwort-Änderung wurde angefragt!");
		
	}
	
	@PostMapping("/passwortreset")
	public ResponseEntity<String> passwortReset(@RequestBody PasswordResetDTO passwortDTO){
		
		if(passwortDTO.newPasswort() == null || passwortDTO.newPasswort().isBlank()) {
			return ResponseEntity.badRequest().body("Passwort darf nicht leer sein!");
		}
		if(passwortDTO.resetKey() == null || passwortDTO.resetKey().isBlank()) {
			return ResponseEntity.badRequest().body("Reset-Key ist ungültig.");
		}
		User updatedUser = userService.passwortReset(passwortDTO);
		if(updatedUser == null) {
			return ResponseEntity.badRequest().body("Passwort konnte nicht zurückgesetzt werden.");
		}
		return ResponseEntity.ok("Passwort wurde erfolgreich geändert.");
		
	}
	
	@GetMapping("/aktivieren")
	public ResponseEntity<String> aktivieren(@RequestParam("key") String key){
		if(!userService.aktitätRegistieren(key)) {
			return ResponseEntity.badRequest().body("Der Aktivierungslink ist ungültig oder wurde bereits verwendet");
		}
		return ResponseEntity.ok("Ihr Konto wurde aktiviert.");
	}

}
