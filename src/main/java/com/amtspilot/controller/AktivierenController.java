package com.amtspilot.controller;

import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.amtspilot.service.UserService;

@RestController
@RequestMapping("/api/user")
public class AktivierenController {
	
	private final UserService userService;
	
	public AktivierenController(UserService userService) {
		this.userService = userService;
	}
	
	@GetMapping("/aktivieren")
	public ResponseEntity<String> aktivieren(@RequestParam("key") String key){
		if(!userService.aktitätRegistieren(key)) {
			return ResponseEntity.badRequest().body("Der Aktivierungslink ist ungültig oder wurde bereits verwendet");
		}
		return ResponseEntity.ok("Ihr Konto wurde aktiviert.");
	}

}
