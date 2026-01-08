package com.example.micro_1;

//import io.camunda.client.CamundaClient;
//import io.camunda.client.CredentialsProvider;
//import io.camunda.client.annotation.Deployment;
//import io.camunda.client.impl.oauth.OAuthCredentialsProviderBuilder;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.net.URI;

@SpringBootApplication
//@Deployment(resources = "classpath:demoProcess.bpmn")
public class Micro1Application {
	private static final String AUTHORIZATION_SERVER_URL = "http://localhost:18080/auth/realms/camunda-platform/protocol/openid-connect/token";
	private static final String GRPC_ADDRESS = "http://localhost:26500";
	private static final String REST_ADDRESS = "http://localhost:8081";
	private static final String AUDIENCE = "orchestration-api";
	private static final String CLIENT_ID = "orchestration";
	private static final String CLIENT_SECRET = "secret";

	public static void main(String[] args) {
		SpringApplication.run(Micro1Application.class, args);
	}
}
