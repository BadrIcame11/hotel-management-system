package com.nobu.hotel.service;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.ObjectNode;
import com.nobu.hotel.config.OpenAiProperties;
import org.springframework.stereotype.Component;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.time.Duration;

@Component
public class OpenAiClient {

    private static final String CHAT_COMPLETIONS_URL = "https://api.openai.com/v1/chat/completions";

    private final OpenAiProperties properties;
    private final ObjectMapper mapper;
    private final HttpClient httpClient;

    public OpenAiClient(OpenAiProperties properties) {
        this.properties = properties;
        this.mapper = new ObjectMapper();
        this.httpClient = HttpClient.newBuilder()
                .connectTimeout(Duration.ofMillis(Math.max(3000, properties.getTimeoutMs())))
                .build();
    }

    public String createCompletion(String systemPrompt, String userMessage) throws Exception {
        if (properties.getApiKey() == null || properties.getApiKey().isBlank()) {
            throw new IllegalStateException("Missing OPENAI_API_KEY environment variable");
        }

        // Construire le body JSON avec ObjectMapper pour éviter les problèmes d'échappement
        ObjectNode requestBody = mapper.createObjectNode();
        requestBody.put("model", properties.getModel());
        
        // Créer le array de messages pour l'API Chat Completions
        ArrayNode messages = mapper.createArrayNode();
        
        // Ajouter le message système si fourni
        if (systemPrompt != null && !systemPrompt.isBlank()) {
            ObjectNode systemMsg = mapper.createObjectNode();
            systemMsg.put("role", "system");
            systemMsg.put("content", systemPrompt);
            messages.add(systemMsg);
        }
        
        // Ajouter le message utilisateur
        ObjectNode userMsg = mapper.createObjectNode();
        userMsg.put("role", "user");
        userMsg.put("content", userMessage);
        messages.add(userMsg);
        
        requestBody.set("messages", messages);
        requestBody.put("max_tokens", 256);
        requestBody.put("temperature", 0.7);

        String body = mapper.writeValueAsString(requestBody);

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(CHAT_COMPLETIONS_URL))
                .timeout(Duration.ofMillis(properties.getTimeoutMs()))
                .header("Authorization", "Bearer " + properties.getApiKey())
                .header("Content-Type", "application/json")
                .POST(HttpRequest.BodyPublishers.ofString(body, StandardCharsets.UTF_8))
                .build();

        HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());

        if (response.statusCode() < 200 || response.statusCode() >= 300) {
            // Parser l'erreur pour donner un message plus clair
            String errorMessage = "OpenAI error: HTTP " + response.statusCode();
            try {
                JsonNode errorNode = mapper.readTree(response.body());
                if (errorNode.has("error") && errorNode.get("error").has("message")) {
                    String apiErrorMessage = errorNode.get("error").get("message").asText();
                    if (apiErrorMessage.contains("quota") || apiErrorMessage.contains("insufficient")) {
                        errorMessage = "Quota OpenAI épuisé. Veuillez vérifier votre compte et vos crédits.";
                    } else {
                        errorMessage = apiErrorMessage;
                    }
                }
            } catch (Exception e) {
                // Si le parsing échoue, utiliser le message original
                errorMessage += " - " + response.body();
            }
            throw new RuntimeException(errorMessage);
        }

        JsonNode root = mapper.readTree(response.body());
        // L'API Chat Completions retourne choices[0].message.content
        JsonNode choices = root.get("choices");
        if (choices != null && choices.isArray() && choices.size() > 0) {
            JsonNode msg = choices.get(0).get("message");
            if (msg != null && msg.get("content") != null) {
                return msg.get("content").asText();
            }
        }
        return ""; // empty if nothing parsed
    }
}


