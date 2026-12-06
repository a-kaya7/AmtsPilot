package com.amtspilot.config;

import java.security.GeneralSecurityException;
import java.security.SecureRandom;
import java.util.Base64;

import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;

public class PasswordEncoder {
	
	private static final SecureRandom RANDOM = new SecureRandom();
	
	 private static final int ITERATIONS = 500_000;

	
	 public static String encode(String passwort) throws GeneralSecurityException {
		 
		 byte[] salt = new byte[16];
	        RANDOM.nextBytes(salt);

	        PBEKeySpec spec = new PBEKeySpec(
	            passwort.toCharArray(), salt, ITERATIONS, 256
	        ); 
	        
	        try {
	            byte[] hash = SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256")
	                .generateSecret(spec)
	                .getEncoded();

	            Base64.Encoder base64 = Base64.getEncoder();
	            return ITERATIONS + ":" + base64.encodeToString(salt)
	                + ":" + base64.encodeToString(hash);
	        } finally {
	            spec.clearPassword();
	        }

	 }
	
}
