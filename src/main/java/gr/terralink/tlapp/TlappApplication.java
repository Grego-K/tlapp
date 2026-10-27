package gr.terralink.tlapp;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@SpringBootApplication
@EnableJpaAuditing
public class TlappApplication {

	public static void main(String[] args) {
		SpringApplication.run(TlappApplication.class, args);
	}

}
