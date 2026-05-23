package com.sms.studentManagementSystem.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.sms.studentManagementSystem.model.Users;
import com.sms.studentManagementSystem.repository.UserRepository;

@Configuration
public class DataInitializer {

	@Bean	
	CommandLineRunner loadSampleData(UserRepository userRepository, PasswordEncoder passwordEncoder) {
		
		return args -> {
			
			if(!userRepository.existsByUsername("Admin")) {
				Users user = new Users();
				user.setUsername("Admin");
				user.setPassword(passwordEncoder.encode("admin@123"));
				user.setActive(true);
				userRepository.save(user);
			}
		};
	}
}
