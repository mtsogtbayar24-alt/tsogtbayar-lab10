package com.buteelt.lab10.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.buteelt.lab10.model.User;

public interface UserRepository extends JpaRepository<User, Long> {
	User findByUsername(String username);

	boolean existsByUsername(String username);
}
