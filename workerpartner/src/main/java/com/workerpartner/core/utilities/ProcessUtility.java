package com.workerpartner.core.utilities;

import java.util.stream.Stream;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;

public class ProcessUtility {

	
	public static boolean isEmployee(Authentication auth)
	{
        var	authorities = auth.getAuthorities();	
	    return authorities.stream().anyMatch(a ->a.getAuthority().equals("ROLE_EMPLOYEE"));
	    
	    
	}
}
