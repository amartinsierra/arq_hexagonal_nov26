package com.saga.pedidos;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.web.client.RestClient;

@SpringBootApplication
public class Application {

	public static void main(String[] args) {
		SpringApplication.run(Application.class, args);
	}
	@Bean
    public RestClient pagosClient() {
        return RestClient.create("http://localhost:8001");
    }

    @Bean
    public RestClient stockClient() {
        return RestClient.create("http://localhost:8002");
    }
}
