package com.arif.restapi.socialmedia.jpa;

import org.springframework.data.jpa.repository.JpaRepository;

import com.arif.restapi.socialmedia.user.Post;

public interface PostRepository extends JpaRepository<Post, Integer>{

	
}
