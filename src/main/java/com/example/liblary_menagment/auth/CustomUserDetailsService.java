package com.example.liblary_menagment.auth;

import com.example.liblary_menagment.entity.User;
import com.example.liblary_menagment.exception.exceptions.UserNotFoundException;
import com.example.liblary_menagment.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@RequiredArgsConstructor
@Service
public class CustomUserDetailsService implements org.springframework.security.core.userdetails.UserDetailsService {
    private final UserRepository userRepository;


    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        User user = userRepository.findByUsername(username).orElseThrow(() -> new UserNotFoundException("user not found"));  //user not found

        return new CustomUserDetails(user);
    }
}
