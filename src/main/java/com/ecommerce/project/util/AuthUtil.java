package com.ecommerce.project.util;

import com.ecommerce.project.model.User;
import com.ecommerce.project.repositories.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Component;

// AuthUtil is a utility/helper class responsible for handling operations related to the currently authenticated (logged-in) user.
@Component
public class AuthUtil {

    @Autowired
    UserRepository userRepository;

    public String getLoggedInUserEmail() {
        // Spring Security provides an Authentication object representing the current authenticated user.
//        SecurityContextHolder
//        ↓
//        SecurityContext
//        ↓
//        Authentication
//        ↓
//        Currently authenticated user
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        User user = userRepository.findByUsername(authentication.getName()).orElseThrow(() -> new UsernameNotFoundException("User Not Found...!"));
        return user.getEmail();
    }

    public Long getLoggedInUserId() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        User user = userRepository.findByUsername(authentication.getName())
                .orElseThrow(() -> new UsernameNotFoundException("User Nor Found...!"));
        return user.getUserId();
    }

    public User getLoggedInUser() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        User user = userRepository.findByUsername(authentication.getName())
                .orElseThrow(() -> new UsernameNotFoundException("User Not Found...!"));
        return user;
    }
 }
