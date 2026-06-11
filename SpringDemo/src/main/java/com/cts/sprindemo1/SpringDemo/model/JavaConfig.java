package com.cts.sprindemo1.SpringDemo.model;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class JavaConfig {
	@Bean
	public HelloWorld helloworld() {
		return new HelloWorld();
		
	}
}
