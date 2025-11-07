package com.nobu.hotel.service;

import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class FallbackResponseService {

    // Structure améliorée : Map<Langue, List<KeywordResponse>>
    // KeywordResponse contient les mots-clés (synonymes) et la réponse
    private final Map<String, List<KeywordResponse>> responses;
    
    // Classe interne pour gérer les réponses avec plusieurs mots-clés
    private static class KeywordResponse {
        private final Set<String> keywords; // Tous les synonymes/variations
        private final String response;
        private final int priority; // Priorité (plus élevé = vérifié en premier)
        
        public KeywordResponse(Set<String> keywords, String response, int priority) {
            this.keywords = keywords;
            this.response = response;
            this.priority = priority;
        }
        
        public boolean matches(String normalizedMessage) {
            for (String keyword : keywords) {
                if (normalizedMessage.contains(keyword)) {
                    return true;
                }
            }
            return false;
        }
        
        public String getResponse() { return response; }
        public int getPriority() { return priority; }
    }

    public FallbackResponseService() {
        this.responses = new HashMap<>();
        initializeResponses();
    }

    private void initializeResponses() {
        // Réponses en français avec synonymes et variations
        List<KeywordResponse> fr = new ArrayList<>();
        
        // ========== SPA & RELAXATION ==========
        fr.add(new KeywordResponse(
            Set.of("spa", "soin", "soins", "bien-etre", "bien être", "bienetre", "detente", "détente"),
            "Notre spa offre une expérience de détente exceptionnelle avec des massages, soins du visage et soins du corps. Nous proposons des massages suédois, thaïlandais et aux pierres chaudes. Pour réserver, veuillez contacter la réception ou utiliser notre système de réservation en ligne. Les heures d'ouverture sont de 9h à 21h.",
            10
        ));
        
        fr.add(new KeywordResponse(
            Set.of("massage", "massages", "masseur", "masseuse", "se faire masser"),
            "Nous proposons plusieurs types de massages : suédois (50€/1h), thaïlandais (60€/1h) et aux pierres chaudes (75€/1h30). Pour réserver, contactez la réception au poste 0 ou via le système de réservation.",
            9
        ));
        
        fr.add(new KeywordResponse(
            Set.of("relaxation", "se relaxer", "relax", "zen", "meditation", "méditation"),
            "Notre spa dispose de plusieurs espaces de relaxation : sauna, hammam et jacuzzi. L'accès est gratuit pour tous nos clients. Les horaires sont de 7h à 22h.",
            8
        ));
        
        fr.add(new KeywordResponse(
            Set.of("sauna", "hammam", "jacuzzi", "jacuzi", "bain", "bains"),
            "Notre spa dispose d'un sauna, d'un hammam et d'un jacuzzi. L'accès est gratuit pour tous nos clients. Les horaires sont de 7h à 22h. Réservation recommandée pour le hammam.",
            7
        ));
        
        // ========== RESTAURANT & NOURRITURE ==========
        fr.add(new KeywordResponse(
            Set.of("restaurant", "restaurants", "manger", "bouffer", "repas", "cuisine", "table"),
            "Notre restaurant sert une cuisine fusion japonaise de qualité. Le service du petit-déjeuner est de 7h à 10h30. Le déjeuner de 12h à 14h30 et le dîner de 19h à 22h30. Réservation recommandée pour le dîner.",
            10
        ));
        
        fr.add(new KeywordResponse(
            Set.of("petit dejeuner", "petit-déjeuner", "breakfast", "dejeuner matin", "petit dej"),
            "Le petit-déjeuner est servi de 7h à 10h30 au restaurant. Il est inclus pour les clients résidents. Vous y trouverez des options continentales et japonaises.",
            9
        ));
        
        fr.add(new KeywordResponse(
            Set.of("dejeuner", "déjeuner", "lunch", "midi", "repas midi"),
            "Le déjeuner est servi de 12h à 14h30. Nous proposons un menu à la carte avec des plats japonais et internationaux.",
            9
        ));
        
        fr.add(new KeywordResponse(
            Set.of("diner", "dîner", "dinner", "soir", "repas soir", "souper"),
            "Le dîner est servi de 19h à 22h30. Réservation fortement recommandée. Menu à la carte et menu dégustation disponibles.",
            9
        ));
        
        fr.add(new KeywordResponse(
            Set.of("menu", "menus", "carte", "carte restaurant", "plats", "specialites", "spécialités"),
            "Notre menu propose des spécialités japonaises (sushis, sashimis, tempura) ainsi que des plats internationaux. Vous pouvez consulter le menu complet à la réception ou sur notre application.",
            8
        ));
        
        fr.add(new KeywordResponse(
            Set.of("sushi", "sushis", "sashimi", "sashimis", "tempura", "japonais", "japonaise"),
            "Nous proposons une sélection de sushis, sashimis et tempura frais préparés quotidiennement par nos chefs. Disponibles au restaurant et en room service.",
            7
        ));
        
        fr.add(new KeywordResponse(
            Set.of("room service", "service chambre", "commander chambre", "livraison chambre"),
            "Notre room service est disponible 24/7. Vous pouvez commander depuis votre chambre en appelant le poste 0. Le menu est disponible dans votre chambre.",
            8
        ));
        
        // ========== MÉNAGE & NETTOYAGE ==========
        fr.add(new KeywordResponse(
            Set.of("menage", "ménage", "nettoyage", "nettoyer", "propre", "propreté", "housekeeping"),
            "Notre service de ménage est disponible tous les jours de 9h à 17h. Un service de nettoyage quotidien est assuré pour toutes les chambres. Pour une demande spécifique, contactez la réception.",
            10
        ));
        
        fr.add(new KeywordResponse(
            Set.of("draps", "drap", "literie", "lit", "changer draps", "draps propres"),
            "Nous changeons les draps tous les jours lors du service de ménage. Pour un changement supplémentaire, contactez la réception.",
            8
        ));
        
        fr.add(new KeywordResponse(
            Set.of("serviettes", "serviette", "gant", "gants", "linge", "linge bain"),
            "Les serviettes sont renouvelées quotidiennement. Pour des serviettes supplémentaires, contactez le room service au poste 0.",
            8
        ));
        
        fr.add(new KeywordResponse(
            Set.of("ne pas deranger", "ne pas déranger", "do not disturb", "panneau", "panneau porte"),
            "Si vous souhaitez éviter le passage du personnel de ménage, veuillez mettre le panneau 'Ne pas déranger' sur la porte de votre chambre.",
            7
        ));
        
        // ========== TRANSPORT ==========
        fr.add(new KeywordResponse(
            Set.of("transport", "transports", "deplacement", "déplacement", "se deplacer", "se déplacer"),
            "Nous proposons un service de navette gratuite vers l'aéroport et le centre-ville. Les départs ont lieu toutes les heures de 7h à 22h. Réservation requise 2 heures à l'avance à la réception.",
            10
        ));
        
        fr.add(new KeywordResponse(
            Set.of("aeroport", "aéroport", "airport", "avion", "vol", "depart", "départ"),
            "Notre navette vers l'aéroport est gratuite et part toutes les heures de 7h à 22h. Durée du trajet : environ 20 minutes. Réservation nécessaire 2h avant le départ.",
            9
        ));
        
        fr.add(new KeywordResponse(
            Set.of("taxi", "taxis", "uber", "chauffeur", "voiture", "course"),
            "Nous pouvons appeler un taxi pour vous. Les taxis sont disponibles 24/24h. Le coût moyen vers l'aéroport est de 15-20€. Contactez la réception au poste 0.",
            8
        ));
        
        fr.add(new KeywordResponse(
            Set.of("parking", "parkings", "garage", "voiture", "stationner", "stationnement", "place parking"),
            "Nous disposons d'un parking privé sécurisé pour nos clients. Le parking est gratuit pour les résidents. L'accès se fait par le côté de l'hôtel.",
            9
        ));
        
        fr.add(new KeywordResponse(
            Set.of("navette", "navettes", "shuttle", "bus hotel", "bus hôtel"),
            "Notre navette gratuite dessert l'aéroport et le centre-ville. Départs toutes les heures de 7h à 22h. Réservation 2h à l'avance à la réception.",
            8
        ));
        
        // ========== ACTIVITÉS & LOISIRS ==========
        fr.add(new KeywordResponse(
            Set.of("activites", "activités", "loisirs", "divertissement", "s'amuser", "s amuser"),
            "Nous proposons diverses activités : piscine extérieure, salle de sport ouverte 24/24h, spa, et organisation d'excursions. Consultez la réception pour le programme détaillé.",
            10
        ));
        
        fr.add(new KeywordResponse(
            Set.of("piscine", "piscines", "swimming pool", "bassin", "nager", "bain piscine"),
            "Notre piscine extérieure est ouverte de 7h à 22h. Des serviettes sont disponibles gratuitement. Une piscine intérieure est également accessible 24/24h.",
            9
        ));
        
        fr.add(new KeywordResponse(
            Set.of("gym", "salle sport", "salle de sport", "fitness", "musculation", "cardio", "entrainement", "entraînement"),
            "Notre salle de sport est ouverte 24/24h et équipée de matériel cardio et de musculation. Accès gratuit pour tous les clients. Localisée au rez-de-chaussée.",
            9
        ));
        
        fr.add(new KeywordResponse(
            Set.of("excursion", "excursions", "visite", "visites", "tourisme", "sortie", "sorties"),
            "Nous organisons des excursions et visites guidées. Consultez la réception pour découvrir nos offres et réserver votre activité.",
            8
        ));
        
        // ========== SERVICES GÉNÉRAUX ==========
        fr.add(new KeywordResponse(
            Set.of("wifi", "wi-fi", "internet", "connexion", "reseaux", "réseaux", "wlan"),
            "Le WiFi est gratuit dans tout l'hôtel. Le nom du réseau est 'NobuHotel' et le mot de passe est affiché dans votre chambre. Pas de mot de passe requis après la première connexion.",
            10
        ));
        
        fr.add(new KeywordResponse(
            Set.of("reception", "réception", "accueil", "front desk", "bureau", "bureau reception"),
            "La réception est ouverte 24/24h. Pour toute demande, appelez le poste 0 depuis votre chambre ou présentez-vous directement à la réception.",
            10
        ));
        
        fr.add(new KeywordResponse(
            Set.of("check-out", "checkout", "check out", "depart", "départ", "quitter", "partir"),
            "L'heure du check-out est 11h. Pour un départ tardif, contactez la réception. Un service de bagagerie est disponible si nécessaire.",
            9
        ));
        
        fr.add(new KeywordResponse(
            Set.of("check-in", "checkin", "check in", "arrivee", "arrivée", "arriver", "enregistrement"),
            "L'heure du check-in est à partir de 15h. Un check-in anticipé est possible selon disponibilité. Contactez la réception pour plus d'informations.",
            9
        ));
        
        fr.add(new KeywordResponse(
            Set.of("bagage", "bagages", "valise", "valises", "bagagerie", "consigne", "garder bagages"),
            "Un service de bagagerie est disponible à la réception. Vous pouvez laisser vos bagages avant le check-in ou après le check-out gratuitement.",
            8
        ));
        
        // ========== NOUVEAUX SERVICES ==========
        fr.add(new KeywordResponse(
            Set.of("blanchisserie", "laverie", "laver", "nettoyage vetements", "nettoyage vêtements", "pressing", "repassage"),
            "Nous proposons un service de blanchisserie et pressing. Tarifs et délais disponibles à la réception. Service express disponible sur demande.",
            8
        ));
        
        fr.add(new KeywordResponse(
            Set.of("conciergerie", "concierge", "reservation", "réservation", "reserver", "réserver", "organiser"),
            "Notre conciergerie peut vous aider à réserver des restaurants, des spectacles, organiser des excursions et bien plus. Contactez la réception au poste 0.",
            8
        ));
        
        fr.add(new KeywordResponse(
            Set.of("chambre", "chambres", "room", "suite", "suites", "logement", "hebergement", "hébergement"),
            "Nous proposons différents types de chambres et suites. Pour toute demande concernant votre chambre, contactez la réception au poste 0.",
            7
        ));
        
        fr.add(new KeywordResponse(
            Set.of("minibar", "mini bar", "frigo", "refrigerateur", "réfrigérateur", "boissons", "snacks"),
            "Toutes nos chambres sont équipées d'un minibar. Les consommations sont facturées à votre compte. Pour le réapprovisionner, contactez le room service.",
            7
        ));
        
        fr.add(new KeywordResponse(
            Set.of("securite", "sécurité", "coffre", "coffre-fort", "coffre fort", "safe", "securise", "sécurisé"),
            "Toutes nos chambres sont équipées d'un coffre-fort. Pour toute question de sécurité, contactez la réception 24/24h.",
            7
        ));
        
        fr.add(new KeywordResponse(
            Set.of("annulation", "annuler", "annuler reservation", "annuler réservation", "cancel", "cancellation"),
            "Pour toute demande d'annulation, veuillez contacter la réception. Les conditions d'annulation dépendent de votre type de réservation.",
            8
        ));
        
        fr.add(new KeywordResponse(
            Set.of("facture", "factures", "addition", "paiement", "payer", "regler", "régler", "bill", "invoice"),
            "Votre facture est disponible à la réception. Vous pouvez régler par carte bancaire, espèces ou virement. Pour toute question, contactez la réception.",
            8
        ));
        
        fr.add(new KeywordResponse(
            Set.of("animaux", "animal", "chien", "chiens", "chat", "chats", "pet", "pets"),
            "Les animaux de compagnie sont acceptés sous certaines conditions. Veuillez contacter la réception pour plus d'informations et les tarifs.",
            7
        ));
        
        // ========== SALUTATIONS & AIDE ==========
        fr.add(new KeywordResponse(
            Set.of("salut", "hello", "coucou", "hey"),
            "Bonjour ! Je suis l'assistant virtuel de l'hôtel Nobu. Comment puis-je vous aider aujourd'hui ?",
            5
        ));
        
        fr.add(new KeywordResponse(
            Set.of("bonjour", "bonsoir", "bonne journee", "bonne journée", "bonne soiree", "bonne soirée"),
            "Bonjour ! Je suis ravi de vous accueillir. Que puis-je faire pour vous ?",
            5
        ));
        
        fr.add(new KeywordResponse(
            Set.of("aide", "help", "assistance", "besoin aide", "besoin d'aide", "comment", "que puis", "que peux"),
            "Je peux vous aider avec les informations sur nos services : spa, restaurant, ménage, transport, activités, room service, blanchisserie, conciergerie, et bien plus. Que souhaitez-vous savoir ?",
            5
        ));
        
        fr.add(new KeywordResponse(
            Set.of("merci", "thanks", "thank you", "remerciement", "remerciements"),
            "Je vous en prie ! N'hésitez pas si vous avez d'autres questions. Bon séjour !",
            4
        ));
        
        // Réponses en anglais avec synonymes
        List<KeywordResponse> en = new ArrayList<>();
        
        en.add(new KeywordResponse(
            Set.of("spa", "massage", "relaxation", "wellness", "treatment", "treatments"),
            "Our spa offers an exceptional relaxation experience with massages, facials, and body treatments. We offer Swedish, Thai, and hot stone massages. To book, please contact reception or use our online booking system. Opening hours are 9am to 9pm.",
            10
        ));
        
        en.add(new KeywordResponse(
            Set.of("restaurant", "dining", "eat", "food", "meal", "meals", "cuisine"),
            "Our restaurant serves quality Japanese fusion cuisine. Breakfast service is from 7am to 10:30am. Lunch from 12pm to 2:30pm and dinner from 7pm to 10:30pm. Reservation recommended for dinner.",
            10
        ));
        
        en.add(new KeywordResponse(
            Set.of("housekeeping", "cleaning", "clean", "maid", "room service"),
            "Our housekeeping service is available daily from 9am to 5pm. Daily cleaning service is provided for all rooms. For specific requests, contact reception.",
            10
        ));
        
        en.add(new KeywordResponse(
            Set.of("transport", "transportation", "airport", "shuttle", "taxi", "parking"),
            "We offer a free shuttle service to the airport and city center. Departures are every hour from 7am to 10pm. Reservation required 2 hours in advance at reception.",
            10
        ));
        
        en.add(new KeywordResponse(
            Set.of("hello", "hi", "hey", "good morning", "good afternoon", "good evening"),
            "Hello! I'm the virtual assistant of Nobu Hotel. How can I help you today?",
            5
        ));
        
        en.add(new KeywordResponse(
            Set.of("help", "assistance", "need help", "how", "what can"),
            "I can help you with information about our services: spa, restaurant, housekeeping, transport, activities, room service, laundry, concierge, and much more. What would you like to know?",
            5
        ));
        
        // Trier par priorité (plus élevé en premier)
        fr.sort((a, b) -> Integer.compare(b.getPriority(), a.getPriority()));
        en.sort((a, b) -> Integer.compare(b.getPriority(), a.getPriority()));
        
        responses.put("fr", fr);
        responses.put("en", en);
    }

    public String getResponse(String message, String lang) {
        String language = (lang == null || lang.isBlank()) ? "fr" : lang.trim().toLowerCase();
        if (!responses.containsKey(language)) {
            language = "fr"; // Fallback vers français si langue non supportée
        }
        
        List<KeywordResponse> langResponses = responses.get(language);
        String normalizedMessage = normalizeMessage(message);
        
        // Chercher une correspondance (déjà trié par priorité)
        for (KeywordResponse keywordResponse : langResponses) {
            if (keywordResponse.matches(normalizedMessage)) {
                return keywordResponse.getResponse();
            }
        }
        
        // Si aucune correspondance trouvée, retourner une réponse générique
        if (language.equals("fr")) {
            return "Je comprends votre demande concernant '" + message + "'. Pour plus d'informations détaillées, veuillez contacter notre réception au poste 0 ou vous présenter directement. Nous sommes disponibles 24/24h pour vous aider.";
        } else {
            return "I understand your request about '" + message + "'. For more detailed information, please contact our reception at extension 0 or visit us directly. We are available 24/7 to help you.";
        }
    }

    private String normalizeMessage(String message) {
        if (message == null) return "";
        // Convertir en minuscules, supprimer les accents et les caractères spéciaux
        String normalized = message.toLowerCase()
                .replaceAll("[àáâãäå]", "a")
                .replaceAll("[èéêë]", "e")
                .replaceAll("[ìíîï]", "i")
                .replaceAll("[òóôõö]", "o")
                .replaceAll("[ùúûü]", "u")
                .replaceAll("[ç]", "c")
                .replaceAll("[^a-z0-9\\s]", " ") // Remplacer caractères spéciaux par espaces
                .replaceAll("\\s+", " ") // Remplacer espaces multiples par un seul
                .trim();
        
        // Gérer les pluriels basiques (retirer le 's' final pour certains mots)
        // Note: Cette approche simple peut être améliorée avec une bibliothèque NLP
        return normalized;
    }
}
