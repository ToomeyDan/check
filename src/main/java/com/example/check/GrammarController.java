package com.example.check;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.util.Map;

@RestController
@RequestMapping("/api/grammar")
public class GrammarController {

    private final WordDocumentService wordService;
    private final OpenAIService openAIService;

    public GrammarController(WordDocumentService wordService,
                             OpenAIService openAIService) {
        this.wordService = wordService;
        this.openAIService = openAIService;
    }

    @PostMapping("/check")
    public ResponseEntity<?> checkDocument(
            @RequestParam("file") MultipartFile file) {

        try {
            String text = wordService.extractText(file);
            String result = openAIService.checkGrammar(text);

            return ResponseEntity.ok(Map.of(
                    "originalLength", text.length(),
                    "analysis", result
            ));

        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(Map.of("error", e.getMessage()));
        }
    }
}
