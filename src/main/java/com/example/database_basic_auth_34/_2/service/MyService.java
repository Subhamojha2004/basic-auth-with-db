package com.example.database_basic_auth_34._2.service;

import com.example.database_basic_auth_34._2.entity.MyUser;
import com.example.database_basic_auth_34._2.repository.MyUserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class MyService {
    @Autowired
    MyUserRepo repo;

    public MyUser registerUser(MyUser user)
    {
        return repo.save(user);
    }
}
