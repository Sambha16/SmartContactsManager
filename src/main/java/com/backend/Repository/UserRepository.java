package com.backend.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;
import org.springframework.data.rest.core.annotation.RestResource;
import org.springframework.stereotype.Repository;

import com.backend.Entity.User;


@RepositoryRestResource()
public interface UserRepository  extends JpaRepository<User, String>{
	
	//@RestResource(exported = false)
	 User findByEmail( String email );
	

}
