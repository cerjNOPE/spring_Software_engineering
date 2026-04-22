package spring_Software_engineering;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.persistence.autoconfigure.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication(scanBasePackages = {"Controllers", "Services", "Repos"})
@EntityScan(basePackages = "Entities")
@EnableJpaRepositories(basePackages = "Repos")

public class SpringSoftwareEngineeringApplication {
	public static void main(String[] args) {
		SpringApplication.run(SpringSoftwareEngineeringApplication.class, args);
	}

}
