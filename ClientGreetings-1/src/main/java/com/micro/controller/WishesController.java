package com.micro.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class WishesController {
	@GetMapping("/wish")
	public String welcome() {
		return "wishes from server....";
	}
}
