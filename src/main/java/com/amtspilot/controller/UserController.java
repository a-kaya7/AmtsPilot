package com.amtspilot.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.amtspilot.exception.UserEmailAlreadyUsedException;
import com.amtspilot.model.User;
import com.amtspilot.repository.UserRepository;
import com.amtspilot.service.MailService;
import com.amtspilot.service.UserService;
import com.amtspilot.service.dto.LoginDTO;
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

		if (userDTO.id() != null) {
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

		if (loginDTO.email() == null || loginDTO.passwort() == null) {
			return ResponseEntity.badRequest().body("Login-Name oder Passwort darf nicht leer sein!");
		}
		User loginUser = userService.loginUser(loginDTO.email().toLowerCase(), loginDTO.passwort());

		if (loginUser == null) {
			return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Login-Name oder Passwort ist falsch!");
		}
		return ResponseEntity.ok("Login erfolgreich!");
	}

}
