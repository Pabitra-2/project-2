package com.pabitra.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.pabitra.entity.User;

public interface UserRepository extends JpaRepository<User, Long> {

//     🔍 Find user by username (used for login)
    User findByUsername(String username);
}
