package com.ecommerce.project.security.jwt;

import com.ecommerce.project.security.services.UserDetailsServiceImpl;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
public class AuthTokenFilter extends OncePerRequestFilter {
    @Autowired
    private JwtUtils jwtUtils; // Utility class for JWT operations

    @Autowired
    private UserDetailsServiceImpl userDetailsServiceImpl; // Loads user details from the database

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
        try {
            // Get JWT from Authorization header
            String jwt = jwtUtils.getJwtTokenFromCookies(request);
            System.out.println("--- #Token ---" + jwt);

            if (jwt != null && jwtUtils.validateJwtToken(jwt)) {
                // Extract username from token
                String username = jwtUtils.getUsernameFromJwtToken(jwt);
                System.out.println("--- #Username ---" + username);

                // Load user details
                UserDetails userDetails = userDetailsServiceImpl.loadUserByUsername(username);

                // Create authentication object
                UsernamePasswordAuthenticationToken authentication =
                        new UsernamePasswordAuthenticationToken(userDetails, null, userDetails.getAuthorities());

                // Attach request details
                authentication.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));

                // Store authentication in SecurityContext
                SecurityContextHolder.getContext().setAuthentication(authentication);
                System.out.println("--- #Roles ---" + userDetails.getAuthorities());
            }

        } catch (
                Exception e) {
            System.out.println("Cannot set user authentication: " + e);
        }

        // Continue with the next filter
        filterChain.doFilter(request, response);
    }
}
