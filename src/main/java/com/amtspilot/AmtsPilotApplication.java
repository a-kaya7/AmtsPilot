package com.amtspilot;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableAsync;

@SpringBootApplication
@EnableAsync
public class AmtsPilotApplication {

	public static void main(String[] args) {
		SpringApplication.run(AmtsPilotApplication.class, args);
	}

}
