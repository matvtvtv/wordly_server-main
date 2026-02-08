package com.data.wordly_back.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.data.wordly_back.model.MultiUser;
import com.data.wordly_back.service.MultiUserService;

import lombok.AllArgsConstructor;

@AllArgsConstructor
@RestController
@RequestMapping("/api/v1/multi_users")
public class MultiUserController {
    private final MultiUserService service;

    @PutMapping("/new_guess_word")
    public ResponseEntity<?> saveMultiUser(@RequestBody MultiUser newWord) {
        MultiUser new_word=service.saveMultiUser(newWord);
        return ResponseEntity.ok(new_word);
    }

    @GetMapping("/guess_word/{loginGuessing}")
    public ResponseEntity<?> findByLoginGuessing(@PathVariable String loginGuessing) {
        List <MultiUser> found = service.findByLoginGuessing(loginGuessing);
        if (found == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("User not found with login: " + loginGuessing);
        }
        return ResponseEntity.ok(found);
    }

}
