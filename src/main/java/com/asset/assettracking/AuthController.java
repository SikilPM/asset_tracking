package com.asset.assettracking;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class AuthController {

	@PostMapping("/login")
	public String login()
	{
		return "Login Successful";
		
	}
	
	@PostMapping("/logout")
	public String logout()
	{
		return "Logout Successful";
		
	}
}
