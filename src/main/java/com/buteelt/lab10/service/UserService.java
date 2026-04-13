package com.buteelt.lab10.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.buteelt.lab10.model.User;
import com.buteelt.lab10.repository.UserRepository;

@Service
public class UserService {
	@Autowired
	private UserRepository userRepository;

	@Autowired
	private BCryptPasswordEncoder passwordEncoder;

	public User registerUser(String username, String password, String role) {
		validateRegistrationInput(username, password);
		if (userRepository.existsByUsername(username.trim())) {
			throw new IllegalArgumentException("Username already exists");
		}

		User user = new User();
		user.setUsername(username.trim());
		user.setPassword(passwordEncoder.encode(password));
		user.setRole(role);
		return userRepository.save(user);
	}

	public User findByUsername(String username) {
		return userRepository.findByUsername(username);
	}

	private void validateRegistrationInput(String username, String password) {
		if (username == null || username.trim().isEmpty()) {
			throw new IllegalArgumentException("Username is required");
		}
		if (password == null || password.length() < 4) {
			throw new IllegalArgumentException("Password must be at least 4 characters long");
		}
	}
}
