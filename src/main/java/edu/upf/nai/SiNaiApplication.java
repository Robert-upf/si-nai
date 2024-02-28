package edu.upf.nai;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.builder.SpringApplicationBuilder;

@SpringBootApplication
public class SiNaiApplication {

	public static void main(String[] args) {
		SpringApplication.run(SiNaiApplication.class, args);
	}

	protected SpringApplicationBuilder configure(SpringApplicationBuilder application) {
		return application.sources(SiNaiApplication.class);
	}
}
