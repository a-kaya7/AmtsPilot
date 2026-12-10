package com.amtspilot.service;

import java.nio.charset.StandardCharsets;
import java.util.Locale;

import org.slf4j.Logger;

import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.MailException;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import org.springframework.web.util.UriComponentsBuilder;
import org.thymeleaf.context.Context;
import org.thymeleaf.spring6.SpringTemplateEngine;

import com.amtspilot.model.User;

import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;

@Service
public class MailService {

	@Value("${app.mail.from}")
	private String mailFrom;

	@Value("${app.mail.base-url}")
	private String mailBaseUrl;

	private final Logger LOG = LoggerFactory.getLogger(MailService.class);

	private final JavaMailSender javaMailSender;

	private final SpringTemplateEngine templateEngine;

	public MailService(JavaMailSender javaMailSender, SpringTemplateEngine templateEngine) {
		this.javaMailSender = javaMailSender;
		this.templateEngine = templateEngine;
	}

	private void sendeEmailSync(String to, String subject, String content) {

		try {
			MimeMessage mimeMessage = javaMailSender.createMimeMessage();

			MimeMessageHelper message = new MimeMessageHelper(mimeMessage, false, StandardCharsets.UTF_8.name());

			message.setFrom(mailFrom);
			message.setTo(to);
			message.setSubject(subject);
			message.setText(content, true);
			javaMailSender.send(mimeMessage);
			LOG.warn("Aktivierungs-E-Mail wurde an den Server übergeben");

		} catch (MessagingException | MailException e) {
			LOG.warn("Aktivitäts-E-Mail konnte nicht gesendet werden", e);
		}

	}

	@Async
	public void sendeAktitätsMail(User user) {
		if (user.getAktivitätsKey() == null && user.getAktivitätsKey().isBlank()) {
			LOG.warn("");
			return;
		}

		String activationUrl = UriComponentsBuilder
				.fromUriString(mailBaseUrl)
				.path("/api/user/aktivieren")
				.queryParam("key", user.getAktivitätsKey())
				.build()
				.encode()
				.toString();

		Context context = new Context(Locale.GERMAN);
		context.setVariable("userName", user.getVorname());
		context.setVariable("activationUrl", activationUrl);

		String content = templateEngine.process("mail/activationEmail", context);
		sendeEmailSync(user.getEmail(), "Konto Aktivieren", content);

	}

}
