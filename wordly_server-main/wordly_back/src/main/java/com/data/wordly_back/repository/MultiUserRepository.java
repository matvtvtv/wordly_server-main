package com.data.wordly_back.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.data.wordly_back.model.MultiUser;

public interface MultiUserRepository extends JpaRepository<MultiUser, Long> {
    List <MultiUser> findByLoginGuessing(String loginGuessing);
    //MultiUser saveMultiUser(MultiUser multiUser);
}