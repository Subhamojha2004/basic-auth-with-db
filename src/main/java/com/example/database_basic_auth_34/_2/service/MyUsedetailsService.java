package com.example.database_basic_auth_34._2.service;

import com.example.database_basic_auth_34._2.repository.MyUserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class MyUsedetailsService implements UserDetailsService {
    @Autowired
    private MyUserRepo repo;



    @Override

    //this is only meant to set the data to the UserDetails object and return it to the spring as spring can only read it in that way, but fetchign data from db to be done by user rep interface
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {

        // 1st way by implementing MyUser form Userdetails Overdiing Granted authority seting role
        return repo.findByUsername(username).orElseThrow(()-> new UsernameNotFoundException("user not found"));
        //all set here  tell the spring to use this via daoAuth provider by giving own implementation of authenticaton manager

        //second way was manual extraction

        /* MyUserEntity entity = repo.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("User not found"));

        // extract values
        String uname = entity.getUsername();
        String pass = entity.getPassword();     // already encoded in DB
        String role = entity.getRole();         // example: "ADMIN"

        // build spring security User using withUsername()
        return User.withUsername(uname)
                .password(pass)
                .roles(role)
                .build();
                */
    }
}
