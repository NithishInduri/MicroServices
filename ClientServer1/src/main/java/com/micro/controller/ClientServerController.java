package com.micro.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ClientServerController {
	@GetMapping("/welcome")
	public String welcome() {
		return "welcome to micro servises mahesh....";
	}

}
