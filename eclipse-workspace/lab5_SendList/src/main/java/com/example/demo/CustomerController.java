package com.example.demo;

import java.util.ArrayList;
import java.util.List;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import com.example.model.Customer;

@Controller
public class CustomerController {
	
	private final AnnotationConfigApplicationContext appConfig;
	AnnotationConfigApplicationContext context;
	
	public CustomerController() {
		appConfig = new AnnotationConfigApplicationContext(AppConfig.class);
		
	}
	@RequestMapping("/customersTwo")
	@ResponseBody
	public String getCustomerTwo(Model model) {
		String listStr = "";
		Customer cust = (Customer) appConfig.getBean("customerargs",10L,"John");
		listStr += cust.getId() + ":" + cust.getName();
		
		Customer cust2 = (Customer) appConfig.getBean("customer");
		cust2.setId(20L);
		cust2.setName("Jane");
		return listStr;
		
	}
	
	@RequestMapping("/customers")
	public String getCustomers(Model model) {

		Customer cust;
		
		List<Customer> customers = new ArrayList<>();
		
		cust = (Customer) appConfig.getBean("customerargs",10L,"John");
		customers.add(cust);
		
		cust = (Customer) appConfig.getBean("customerargs",20L,"Jane");
		customers.add(cust);
		
		cust = (Customer) appConfig.getBean("customerargs",30L,"Joe");
		customers.add(cust);
		
		model.addAttribute("customers", cust);
		
		return "customers";
		
	}
	
	
}
