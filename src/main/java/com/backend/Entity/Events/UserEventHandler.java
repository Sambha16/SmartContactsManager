package com.backend.Entity.Events;

import java.lang.System.Logger;
import java.util.UUID;

import org.slf4j.*;
import org.springframework.data.rest.core.annotation.HandleBeforeCreate;
import org.springframework.data.rest.core.annotation.HandleBeforeSave;
import org.springframework.data.rest.core.annotation.RepositoryEventHandler;
import org.springframework.stereotype.Component;

import com.backend.Entity.User;

@Component
@RepositoryEventHandler(User.class)
public class UserEventHandler {
	
	private org.slf4j.Logger log = LoggerFactory.getLogger(UserEventHandler.class);
	
	
	
	@HandleBeforeCreate
	public void handleBeforeCreate(User user)
	{
		log.info("creating user object");
		
		user.setUserId(UUID.randomUUID().toString());
	}
	

}
