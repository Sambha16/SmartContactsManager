package com.backend.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.rest.core.annotation.RepositoryEventHandler;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;
import org.springframework.stereotype.Repository;

import com.backend.Entity.Contacts;

//@Repository
//@RepositoryRestResource(exported = false)
public interface ContactRepository extends JpaRepository<Contacts, String>{
	
	
	public void findBYNumber();
	
		
	

}
