package com.example.demo;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Scope;

import com.example.model.Customer;

@Configuration
@ComponentScan(basePackages={"com.example.model"})
public class AppConfig {
	@Bean("customerargs")
	@Scope("prototype")
	public Customer customer(Long id,String name) {
		return new Customer(id,name);
	}
	
	@Bean("customer")
	@Scope("prototype")
	public Customer customer() {
		return new Customer();
	}


}
