package com.example.servelet.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.web.server.servlet.context.ServletComponentScan;

@SpringBootApplication
@ServletComponentScan
public class ServeletDemoApplication {

	public static void main(String[] args) {
		SpringApplication.run(ServeletDemoApplication.class, args);
	}

}
