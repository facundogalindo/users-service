package utn.frc.bda.usersservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;


@EnableDiscoveryClient
@SpringBootApplication(scanBasePackages = "utn.frc.bda.usersservice")
@EnableJpaRepositories(basePackages = "utn.frc.bda.usersservice.repository")
@EntityScan(basePackages = "utn.frc.bda.usersservice.model")
public class UsersServiceApplication {
	public static void main(String[] args) {
		SpringApplication.run(UsersServiceApplication.class, args);
	}
}