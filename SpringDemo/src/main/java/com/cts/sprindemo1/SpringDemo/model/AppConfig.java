package com.cts.sprindemo1.SpringDemo.model;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfig {
	@Bean
	public ClassABC classabc() {
		return new ClassABC();
	}
	@Bean
	public ClassXYZ classxyz() {
		return new ClassXYZ();
	}
}
