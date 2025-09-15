package com.backend.Entity;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Lob;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Contacts {
	
	    @Id
	    private String id;
	    
	    private String name;
	    
	    private String email;
	    
	    private String phoneNumber;
	    
	    private String address;
	    
	    private String picture;
	    
	    @Lob
	    private String description;
	    
	    private boolean favorite = false;
	    
	    private String websiteLink;
	    
	    private String linkedInLink;
	    
	    private String cloudinaryImagePublicId;
	    
	    @ManyToOne
	    private User user;

}
