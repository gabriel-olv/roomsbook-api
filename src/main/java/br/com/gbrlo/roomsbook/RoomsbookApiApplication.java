package br.com.gbrlo.roomsbook;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.ConfigurationPropertiesScan;

@ConfigurationPropertiesScan
@SpringBootApplication
public class RoomsbookApiApplication {

	public static void main(String[] args) {
		SpringApplication.run(RoomsbookApiApplication.class, args);
	}
}
