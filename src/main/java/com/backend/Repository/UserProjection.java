package com.backend.Repository;

import org.springframework.data.rest.core.config.Projection;
import org.springframework.stereotype.Component;

import com.backend.Entity.User;


@Projection(name = "userSummery",types = {User.class})
public interface UserProjection {
	
	String getName();
	
	String getEmail();

}
