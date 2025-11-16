package com.example.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class BankServices {
	
	@GetMapping("deposite/{acNo}/{name}/{amount}")
	String deposite(@PathVariable("acNo") int acNo , @PathVariable("name")  String name , @PathVariable("amount") int amount) {
		System.out.println("deposited amount " + amount);
		return "deposited amount is ->" + amount;
		
		
	}
	
	@GetMapping("withdrawl/{acNo}/{name}/{amount}/{sign}")
	int withdrawl(@PathVariable("acNo") int acNo ,@PathVariable("name") String name ,@PathVariable("amount") int amount ,@PathVariable("sign") String sign) {
		System.out.println("amount withdrwl done" +amount);
		return amount;
		
	}

}
