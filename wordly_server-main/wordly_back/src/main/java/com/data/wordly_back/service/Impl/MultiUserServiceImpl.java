package com.data.wordly_back.service.Impl;

import java.util.List;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

import com.data.wordly_back.model.MultiUser;
import com.data.wordly_back.repository.MultiUserRepository;
import com.data.wordly_back.service.MultiUserService;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
@Primary
public class MultiUserServiceImpl implements MultiUserService {
    private final MultiUserRepository repository;

    @Override
    public MultiUser saveMultiUser(MultiUser multiUser) {

        return repository.save(multiUser);
    }

    @Override
    public List<MultiUser> findByLoginGuessing (String loginGuessing) {
        return repository.findByLoginGuessing( loginGuessing);
    }

}
