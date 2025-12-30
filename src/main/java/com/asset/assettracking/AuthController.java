package com.asset.assettracking;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class AuthController {

//	@PostMapping("/login")
//	public String login()
//	{
//		return "Login Successful";
//		
//	}
//	
//	@PostMapping("/logout")
//	public String logout()
//	{
//		return "Logout Successful";
//		
//	}
	
	@Autowired private UserRepository repo;
    @Autowired private JwtService jwt;

    @PostMapping("/login")
    public String login(@RequestBody User user) {
        User dbUser = repo.findByUsername(user.getUsername()).orElse(null);

        if(dbUser != null && dbUser.getPassword().equals(user.getPassword())) {
            return jwt.generateToken(user.getUsername());
        }
        return "Invalid Login!";
    }
    
    @PostMapping("/register")
    public String register(@RequestBody User newUser) {
    	repo.save(newUser);
        return "User Registered Successfully!";
    }

    @PostMapping("/logout")
    public String logout(){
        return "Logged out (client should delete token)";
    }
}
