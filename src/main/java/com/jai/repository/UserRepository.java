package com.jai.repository;


import org.springframework.data.jpa.repository.JpaRepository;

import com.jai.model.User;

public interface UserRepository extends JpaRepository<User, Long> {
	
	public User findByEmail(String email);

}
