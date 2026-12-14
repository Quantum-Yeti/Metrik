package me.theoria.metrik;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.jdbc.autoconfigure.DataSourceAutoConfiguration;

@SpringBootApplication(exclude = DataSourceAutoConfiguration.class)
public class MetrikApplication {

	public static void main(String[] args) {
		SpringApplication.run(MetrikApplication.class, args);
	}

}
