package dev.botWpp.v1;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class V1Application {

	public static void main(String[] args) {SpringApplication.run(V1Application.class, args);
		System.out.println("BotWpp V1 Application Started");
	}
}

// 1. Make the ExceptionRequest, to add a limit to the daily car limit, and ask question to owner (https://github.com/copilot/c/0b414e95-7eaa-48d2-92e9-2b19561ecc56)
// 2. Put the authentication token, do the authentication tests and run the test