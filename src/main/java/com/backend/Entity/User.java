package com.backend.Entity;

import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.Lob;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "users")
@Data
public class User implements UserDetails{
	
	@Id
	
    private String userId;
	
	
    @Column(name = "user_name",nullable = false)
    @NotBlank(message = "user name is required")
    private String name;
    
    @Column(unique = true, nullable = false)
    private String email;
    
    
    private String password;
    
    @Lob
    private String about;
    
    @Column(length = 1000)
    private String profilePic;
    
    private String phoneNumber;
    
    
    private boolean enabled = false;

    private boolean emailVerified = false;
    
    private boolean phoneVerified = false;
    
    private Providers provider = Providers.SELF;
    
    private String providerUserId;
    
    private String emailToken;
    
    @OneToMany(mappedBy = "user", fetch = FetchType.LAZY,cascade = CascadeType.ALL,orphanRemoval = true)
    private Set<Contacts> contacts = new LinkedHashSet<Contacts>();

	@Override
	public Collection<? extends GrantedAuthority> getAuthorities() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public String getUsername() {
		// TODO Auto-generated method stub
		return this.email;
	}

	


}
