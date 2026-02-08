package com.data.wordly_back.service;

import com.data.wordly_back.model.MultiUser;

import java.util.List;

public interface MultiUserService {
    MultiUser saveMultiUser(MultiUser multiUser);
   List <MultiUser> findByLoginGuessing(String loginGuessing);
}
