package com.daniel.msvc_users.service;

import java.util.List;
import java.util.Optional;



import com.daniel.msvc_users.entity.Users;


public interface UsersService {
    List<Users>findAll();

    Optional<Users> findById(Long id);
}
