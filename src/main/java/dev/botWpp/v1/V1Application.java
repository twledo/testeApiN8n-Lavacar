package dev.botWpp.v1;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class V1Application {

	public static void main(String[] args) {SpringApplication.run(V1Application.class, args);
		System.out.println("BotWpp V1 Application Started");
	}
}

// Put the authentication token, do the authentication tests and run the test