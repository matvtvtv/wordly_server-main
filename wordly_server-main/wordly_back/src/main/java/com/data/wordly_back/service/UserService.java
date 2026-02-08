package com.data.wordly_back.service;


import com.data.wordly_back.model.User;

import java.util.List;

public interface UserService {
     List<User> findAllUser();
     List<User> findTop10ByOrderByLevelDesc();

     User updateUser(User user);
     User findByLogin(String login);
     User findByLoginAndPassword (String login, String password);
     User registrationByLoginAndPassword (String login, String password);
     User deleteUser(String login);

}
