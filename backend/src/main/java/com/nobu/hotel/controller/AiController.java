package com.nobu.hotel.controller;

import com.nobu.hotel.dto.ChatRequest;
import com.nobu.hotel.dto.ChatResponse;
import com.nobu.hotel.service.AiOrchestratorService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/ai")
@CrossOrigin(origins = "*")
public class AiController {

    @Autowired
    private AiOrchestratorService orchestrator;

    @PostMapping("/chat")
    public ResponseEntity<ChatResponse> chat(@Valid @RequestBody ChatRequest request) {
        long start = System.currentTimeMillis();
        // Le mode hybride gère automatiquement les erreurs OpenAI et utilise les réponses prédéfinies
        // Donc on peut toujours retourner une réponse réussie
        AiOrchestratorService.ChatResult result = orchestrator.chat(request.getMessage(), request.getLang());
        long latency = System.currentTimeMillis() - start;
        
        // Utiliser la source réelle (openai ou fallback)
        String source = result.getSource();
        
        return ResponseEntity.ok(new ChatResponse(result.getReply(), latency, source));
    }
}


