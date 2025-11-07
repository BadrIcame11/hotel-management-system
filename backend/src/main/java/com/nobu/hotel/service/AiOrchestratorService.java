package com.nobu.hotel.service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AiOrchestratorService {

    @Autowired
    private OpenAiClient openAiClient;
    
    @Autowired
    private FallbackResponseService fallbackService;

    public static class ChatResult {
        private final String reply;
        private final String source; // "openai" ou "fallback"
        
        public ChatResult(String reply, String source) {
            this.reply = reply;
            this.source = source;
        }
        
        public String getReply() { return reply; }
        public String getSource() { return source; }
    }

    public ChatResult chat(String message, String lang) {
        String language = (lang == null || lang.isBlank()) ? "fr" : lang.trim();
        
        // Tentative 1 : Essayer OpenAI d'abord
        try {
            String systemPrompt = "Tu es un assistant hôtelier. Réponds de façon concise et polie en " + language + ". " +
                    "Si la question concerne des services de l'hôtel (spa, restauration, ménage, transport), " +
                    "donne la marche à suivre ou propose de réserver, sans inventer de données.";

            String reply = openAiClient.createCompletion(systemPrompt, message);
            if (reply != null && !reply.isBlank()) {
                System.out.println("✅ Réponse OpenAI utilisée pour: " + message.substring(0, Math.min(50, message.length())));
                return new ChatResult(reply.trim(), "openai");
            }
        } catch (IllegalStateException e) {
            // Clé API manquante, utiliser fallback
            System.out.println("⚠️ OpenAI API key manquante, utilisation des réponses prédéfinies");
        } catch (RuntimeException e) {
            // Erreur OpenAI (quota, réseau, etc.), utiliser fallback
            System.out.println("⚠️ Erreur OpenAI (" + e.getMessage() + "), utilisation des réponses prédéfinies");
        } catch (Exception e) {
            // Autre erreur, utiliser fallback
            System.out.println("⚠️ Erreur lors de l'appel OpenAI, utilisation des réponses prédéfinies: " + e.getMessage());
        }
        
        // Tentative 2 : Utiliser les réponses prédéfinies en cas d'échec
        String fallbackReply = fallbackService.getResponse(message, language);
        System.out.println("📋 Réponse prédéfinie utilisée pour: " + message.substring(0, Math.min(50, message.length())));
        return new ChatResult(fallbackReply, "fallback");
    }
}


