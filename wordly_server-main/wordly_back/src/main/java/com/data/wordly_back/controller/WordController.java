// WordController.java
package com.data.wordly_back.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.data.wordly_back.service.Impl.AiServiceImpl;

@RestController
@RequestMapping("/api")
public class WordController {

    private final AiServiceImpl aiService;

    public WordController(AiServiceImpl aiService) {
        this.aiService = aiService;
    }

    @GetMapping("/word_know/{word_exp}")
    public ResponseEntity<String> wordKnow(@PathVariable String word_exp) {
        String explanation = aiService.explainOfWord(word_exp);
        return ResponseEntity.ok(explanation);
    }


   

    @GetMapping("/word_hint/{word}")
    public ResponseEntity<String> wordHint(@PathVariable String word) {
        String hint = aiService.hintOfWord(word);




        return ResponseEntity.ok(hint);
    }

    
@GetMapping("/explain_phrase/{phrase}")
public ResponseEntity<String> explainOfPhrase(@PathVariable String phrase) {
    
    String explain_phrase = aiService.explainOfPhrase(phrase);
    return ResponseEntity.ok(explain_phrase);
}
@GetMapping("/hint_phrase/{phrase}")
public ResponseEntity<String> hintOfPhrase(@PathVariable String phrase) {

    String hint_phrase = aiService.hintOfPhrase(phrase);
    return ResponseEntity.ok(hint_phrase);
}
}