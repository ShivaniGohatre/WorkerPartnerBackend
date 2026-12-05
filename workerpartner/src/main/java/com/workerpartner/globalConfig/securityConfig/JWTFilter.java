package com.workerpartner.globalConfig.securityConfig;

import java.io.IOException;
import java.util.List;

import org.springframework.boot.autoconfigure.web.WebProperties.Resources.Chain;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;
import org.springframework.web.filter.OncePerRequestFilter;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtException;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;


@Component
public class JWTFilter extends OncePerRequestFilter {

	private final JWTService jwtservice;
	
	JWTFilter(JWTService jwtservice)
	{
	 this.jwtservice=jwtservice;
	}
	
	@Override
	protected void doFilterInternal(HttpServletRequest req, HttpServletResponse res, FilterChain chain)
	        throws ServletException, IOException {

	    String header = req.getHeader("Authorization");
	    if (header != null && header.startsWith("Bearer ")) {
	        try {
	            Claims claims = jwtservice.parseClaims(header.substring(7));
	            var auth = new UsernamePasswordAuthenticationToken(
	                    Long.valueOf(claims.getSubject()), null,
	                    List.of(new SimpleGrantedAuthority("ROLE_" + claims.get("role"))));
	            SecurityContextHolder.getContext().setAuthentication(auth);
	        } catch (JwtException | IllegalArgumentException e) {   // [CHANGED] expired, bad signature, malformed
	            SecurityContextHolder.clearContext();               // treat the request as "not logged in"
	        }
	    }
	    
	    chain.doFilter(req, res);
       
		
	}

	
}
