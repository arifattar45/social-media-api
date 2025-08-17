package com.arif.restapi.socialmedia.jpa;

import org.springframework.data.jpa.repository.JpaRepository;

import com.arif.restapi.socialmedia.user.User;

public interface UserRepository extends JpaRepository<User, Integer>{

	
}
