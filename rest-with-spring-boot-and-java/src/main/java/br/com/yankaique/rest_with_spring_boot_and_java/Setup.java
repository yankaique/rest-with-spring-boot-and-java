package br.com.yankaique.rest_with_spring_boot_and_java;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackages="controllers")
public class Setup {
	public static void main(String[] args) {
		SpringApplication.run(Setup.class, args);
	}

}
