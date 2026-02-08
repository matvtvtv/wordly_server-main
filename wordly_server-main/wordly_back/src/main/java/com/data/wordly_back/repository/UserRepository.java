package com.data.wordly_back.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.data.wordly_back.model.User;

public interface UserRepository extends JpaRepository<User, Long> {
    List<User> findTop10ByOrderByLevelDesc();

    User deleteByLogin(String login);
    User findByLogin(String login);
    User findByLoginAndPassword (String login, String password);
}
