package adityaAI.example.springAILecture.controller;

import adityaAI.example.springAILecture.service.AIService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/ai")
public class AIController {

    private final AIService aiService;

    public AIController(AIService aiService) {
        this.aiService = aiService;
    }

    @GetMapping
    public ResponseEntity<String> getResponseFromAI(){
        String AIResponse = aiService.getResponseFromAI("Write an essay on DSA in computer Science?");
        return ResponseEntity.ok(AIResponse);
    }

}
