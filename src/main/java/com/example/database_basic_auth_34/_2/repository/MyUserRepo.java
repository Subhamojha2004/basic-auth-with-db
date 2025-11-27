package com.example.database_basic_auth_34._2.repository;

import com.example.database_basic_auth_34._2.entity.MyUser;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
@Repository
public interface MyUserRepo extends CrudRepository<MyUser,Long> {
    // this class will fetch the data of the user from the db, save also
    //give this to userDetailsService
    // then retrival from the db should be only be using username onlyy

    Optional<MyUser> findByUsername(String username);
}
