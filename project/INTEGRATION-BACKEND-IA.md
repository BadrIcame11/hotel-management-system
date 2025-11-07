# 🔗 Intégration Backend IA avec Frontend

## ✅ Ce qui a été fait

### 1. **Service API mis à jour** (`src/services/api.ts`)
- ✅ Ajout de la méthode `chatAI()` pour appeler le backend
- ✅ Gestion des paramètres `message` et `lang`
- ✅ Retourne la réponse avec métadonnées (source, latence)

### 2. **Composant Chat mis à jour** (`src/pages/Guest/Chat.tsx`)
- ✅ Intégration avec le backend via `apiService.chatAI()`
- ✅ Remplacement des réponses locales par les appels au backend
- ✅ Gestion des erreurs avec fallback vers réponses locales
- ✅ Affichage de la source de la réponse (OpenAI / Fallback / Offline)
- ✅ Affichage de la latence
- ✅ Sélecteur de langue (FR/EN)
- ✅ Notifications toast pour informer l'utilisateur

### 3. **Fonctionnalités ajoutées**
- ✅ Appels API asynchrones
- ✅ Gestion d'erreurs robuste
- ✅ Mode hors ligne (fallback local si backend indisponible)
- ✅ Indicateurs visuels de la source de réponse
- ✅ Affichage de la latence

---

## 🚀 Comment tester

### Étape 1 : Démarrer le backend
```bash
# Dans le dossier backend
# Démarrer Spring Boot (port 8080)
```

### Étape 2 : Démarrer le frontend
```bash
# Dans le dossier project
npm install  # Si pas encore fait
npm run dev  # Démarrer le serveur de développement
```

### Étape 3 : Accéder au chat
1. Ouvrir le navigateur : `http://localhost:5173` (ou le port affiché)
2. Se connecter en tant que guest
3. Aller dans la page Chat
4. Tester avec différentes questions

---

## 📊 Fonctionnalités du Chat

### Indicateurs visuels
- **🤖 OpenAI** : Réponse générée par l'IA OpenAI
- **📋 Prédéfini** : Réponse prédéfinie (fallback)
- **⚠️ Hors ligne** : Mode hors ligne (backend indisponible)

### Sélecteur de langue
- 🇫🇷 Français (par défaut)
- 🇬🇧 English

### Notifications
- Toast de succès quand la réponse arrive
- Toast d'erreur si le backend est indisponible
- Indication de la source utilisée

---

## 🔧 Configuration

### URL du Backend
L'URL est configurée dans `src/services/api.ts` :
```typescript
const API_BASE_URL = import.meta.env.VITE_API_URL || 'http://localhost:8080/api';
```

### Pour changer l'URL
1. Créer un fichier `.env` dans le dossier `project`
2. Ajouter :
```
VITE_API_URL=http://localhost:8080/api
```

---

## 🎯 Flux de données

```
Frontend (Chat.tsx)
    ↓
apiService.chatAI(message, lang)
    ↓
POST http://localhost:8080/api/ai/chat
    ↓
Backend (AiController)
    ↓
AiOrchestratorService
    ↓
┌─────────────┬──────────────┐
│  OpenAI     │  Fallback    │
│  (si dispo) │  (sinon)     │
└─────────────┴──────────────┘
    ↓
Réponse JSON
{
  "reply": "...",
  "meta": {
    "latencyMs": 1250,
    "model": "openai" | "fallback"
  }
}
    ↓
Affichage dans le chat
```

---

## 🐛 Dépannage

### Problème : Erreur CORS
**Solution** : Le backend a déjà `@CrossOrigin(origins = "*")`, donc pas de problème CORS

### Problème : Backend non accessible
**Solution** : Le frontend bascule automatiquement en mode hors ligne avec réponses locales

### Problème : Pas de réponse
**Vérifier** :
1. Le backend est démarré sur le port 8080
2. L'URL dans `api.ts` est correcte
3. La console du navigateur pour les erreurs

---

## 📝 Notes importantes

1. **Mode hybride** : Le système essaie OpenAI d'abord, puis fallback
2. **Toujours une réponse** : Même si OpenAI échoue, une réponse est toujours retournée
3. **Performance** : Les réponses prédéfinies sont très rapides (< 10ms)
4. **OpenAI** : Nécessite des crédits pour fonctionner

---

**Date d'intégration** : 2025-11-06
**Status** : ✅ Intégration complète


