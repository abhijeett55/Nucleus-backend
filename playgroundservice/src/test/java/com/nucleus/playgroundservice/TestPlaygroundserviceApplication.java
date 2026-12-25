package com.nucleus.playgroundservice;

import org.springframework.boot.SpringApplication;

public class TestPlaygroundserviceApplication {

	public static void main(String[] args) {
		SpringApplication.from(PlaygroundserviceApplication::main).with(TestcontainersConfiguration.class).run(args);
	}

}
