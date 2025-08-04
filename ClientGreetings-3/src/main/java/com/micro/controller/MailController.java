package com.micro.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MailController {
	@GetMapping("/mail")
	public String welcome() {
		return "mahesh you got a mail from your server....";
	}
}
