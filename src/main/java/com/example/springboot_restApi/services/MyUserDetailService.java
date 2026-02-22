package com.example.springboot_restApi.services;

import com.example.springboot_restApi.model.User;
import com.example.springboot_restApi.model.UserPrincipal;
import com.example.springboot_restApi.repo.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class MyUserDetailService implements UserDetailsService {

    @Autowired
    private UserRepo repo;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {

        User user = repo.findByUsername(username);
        if(user == null)
        {
            System.out.println("user not found");
            throw new UsernameNotFoundException("user nor found");
        }
        return new UserPrincipal(user);
    }
}
