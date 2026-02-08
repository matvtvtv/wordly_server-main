package com.data.wordly_back.service.Impl;


import java.util.List;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

import com.data.wordly_back.model.User;
import com.data.wordly_back.repository.UserRepository;
import com.data.wordly_back.service.UserService;

import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;
@Data
@Setter
@Getter
@Service
@AllArgsConstructor
@Primary
public class UserServiceImpl implements UserService {
private final UserRepository repository;

    @Override
    public List<User> findAllUser() {
        return repository.findAll();
    }


    @Override
    @Transactional
    public User updateUser(User user) {

        User existing = repository.findByLogin(user.getLogin());

        if (existing == null) {

            throw new EntityNotFoundException("User not found with login: " + user.getLogin());
        }


        user.setUserId(existing.getUserId());


        return repository.save(user);
    }

    @Override
    public User findByLogin(String login) {
        return repository.findByLogin(login);
    }

    @Override
    public User findByLoginAndPassword(String login, String password) {
        return repository.findByLoginAndPassword(login, password);
    }

   @Override
public User registrationByLoginAndPassword(String login, String password) {
    System.out.println("cont reg");

    // Проверяем, существует ли пользователь с таким логином
    if (repository.findByLogin(login) == null) {

        // Создаем нового пользователя с начальными значениями
        User newUser = new User(
                login,
                password,
                1,      // level
                0,      // gamesWinWordly
                0,      // maxSeriesWinsWordly
                0,      // currentSeriesWinsWordly

                0,      // bestChainEndless
                0,      // bestChainSpeed
                0,      // bestChainTime

                0,      // cryptogramEasyWins
                0,      // cryptogramMiddleWins
                0,      // cryptogramHardWins

                1000,   // money
                null    // wordDay
        );

        repository.save(newUser);

        return repository.findByLoginAndPassword(login, password);
    } else {
        // Логин занят → вернуть null или код ошибки
        return null;
    }
}


    @Override
    public List<User> findTop10ByOrderByLevelDesc() {
        return repository.findTop10ByOrderByLevelDesc();
    }

    @Override
    @Transactional
    public User deleteUser(String login) {
        return repository.deleteByLogin(login);
    }
}

