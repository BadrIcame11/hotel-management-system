# 📋 Guide de Tests - Système IA/NLP Hôtel

## 🎯 Objectif
Ce guide vous permet de tester et valider complètement le système IA/NLP implémenté.

## 📁 Fichiers de Test
- **`test-ai-complete.http`** : Fichier contenant tous les tests (à utiliser avec IntelliJ HTTP Client)

## 🚀 Comment Utiliser les Tests

### Méthode 1 : IntelliJ IDEA HTTP Client (Recommandé)

1. **Ouvrir le fichier de test**
   - Ouvrez `test-ai-complete.http` dans IntelliJ IDEA
   - Vous verrez tous les tests organisés par catégories

2. **Exécuter un test**
   - Cliquez sur le bouton ▶️ à côté de chaque requête
   - Ou utilisez `Ctrl+Shift+F10` (Windows) / `Cmd+Shift+R` (Mac)

3. **Voir les résultats**
   - La réponse s'affiche dans le panneau en bas
   - Vérifiez le champ `meta.model` pour voir la source :
     - `"openai"` = Réponse générée par OpenAI
     - `"fallback"` = Réponse prédéfinie

### Méthode 2 : Postman

1. Importez les requêtes depuis le fichier HTTP
2. Ou créez manuellement les requêtes POST vers `http://localhost:8080/api/ai/chat`

## 📊 Catégories de Tests

### 1. ✅ Test de Santé
- **Objectif** : Vérifier que le backend fonctionne
- **Attendu** : Status 200 OK

### 2. 📋 Tests avec Réponses Prédéfinies (Fallback)
- **Objectif** : Tester les réponses locales basées sur mots-clés
- **Questions testées** :
  - Spa, Restaurant, Ménage, Transport, Activités, WiFi, Check-in
- **Attendu** : 
  - `meta.model = "fallback"`
  - Réponse détaillée et pertinente
  - Latence très faible (< 10ms)

### 3. 🌍 Tests en Anglais
- **Objectif** : Vérifier le support multilingue
- **Attendu** : Réponses en anglais

### 4. 🤖 Tests avec Questions Complexes (OpenAI)
- **Objectif** : Tester l'IA pour des questions nécessitant une compréhension contextuelle
- **Questions testées** :
  - Questions personnalisées
  - Questions contextuelles
  - Questions de comparaison
- **Attendu** :
  - `meta.model = "openai"` (si crédits disponibles)
  - `meta.model = "fallback"` (si quota épuisé)
  - Réponse intelligente et contextuelle

### 5. 🔄 Tests de Variations
- **Objectif** : Tester différentes façons de poser la même question
- **Exemple** : "spa", "Je veux me détendre", "massage"

### 6. ⚠️ Tests de Gestion d'Erreurs
- **Objectif** : Vérifier la robustesse du système
- **Tests** :
  - Message vide (devrait être rejeté)
  - Message très long
  - Langue non supportée
  - Sans langue spécifiée

### 7. ⚡ Tests de Performance
- **Objectif** : Mesurer la latence
- **Attendu** :
  - Fallback : < 10ms
  - OpenAI : 500-2000ms (selon réseau)

### 8. ❓ Tests de Questions Sans Mots-Clés
- **Objectif** : Vérifier le comportement pour questions inconnues
- **Attendu** : Réponse générique ou OpenAI

### 9. 👋 Tests de Salutations
- **Objectif** : Tester les interactions de base
- **Questions** : "Bonjour", "Salut", "Aide"

### 10. 🔀 Tests de Questions Mixtes
- **Objectif** : Tester des questions combinant plusieurs sujets
- **Exemple** : "Je veux réserver un massage et dîner au restaurant"

## 📈 Comment Analyser les Résultats

### Vérifier la Source de la Réponse

Dans la réponse JSON, regardez le champ `meta.model` :

```json
{
  "reply": "...",
  "meta": {
    "latencyMs": 1250,
    "model": "openai"  // ou "fallback"
  }
}
```

- **`"openai"`** : L'IA OpenAI a généré la réponse
- **`"fallback"`** : Une réponse prédéfinie a été utilisée

### Vérifier la Latence

- **Fallback** : Devrait être < 10ms (très rapide)
- **OpenAI** : Généralement 500-2000ms (selon réseau et charge)

### Vérifier la Qualité de la Réponse

- **Réponses prédéfinies** : Doivent être précises et détaillées
- **Réponses OpenAI** : Doivent être contextuelles et intelligentes

## 🔍 Vérification dans les Logs

Regardez la console IntelliJ pour voir les logs :

- ✅ `Réponse OpenAI utilisée pour: ...` = OpenAI a fonctionné
- ⚠️ `Erreur OpenAI (...), utilisation des réponses prédéfinies` = Fallback utilisé
- 📋 `Réponse prédéfinie utilisée pour: ...` = Fallback utilisé

## ✅ Checklist de Validation

### Tests de Base
- [ ] Test de santé fonctionne
- [ ] Réponses prédéfinies fonctionnent (spa, restaurant, etc.)
- [ ] Support français fonctionne
- [ ] Support anglais fonctionne

### Tests Avancés
- [ ] Questions complexes utilisent OpenAI (si crédits disponibles)
- [ ] Fallback fonctionne quand OpenAI échoue
- [ ] Gestion d'erreurs fonctionne (messages vides, etc.)
- [ ] Performance acceptable (< 10ms pour fallback)

### Tests de Robustesse
- [ ] Système fonctionne sans crédits OpenAI
- [ ] Système fonctionne avec crédits OpenAI
- [ ] Pas d'erreurs côté utilisateur
- [ ] Toutes les réponses sont pertinentes

## 🐛 Dépannage

### Problème : Toutes les réponses utilisent "fallback"
**Cause** : OpenAI n'a pas de crédits ou clé API manquante
**Solution** : C'est normal ! Le système fonctionne en mode fallback

### Problème : Erreur 500
**Cause** : Backend non démarré ou erreur serveur
**Solution** : Vérifiez que Spring Boot est démarré

### Problème : Réponses vides
**Cause** : Erreur dans le traitement
**Solution** : Vérifiez les logs dans la console IntelliJ

## 📝 Notes Importantes

1. **OpenAI nécessite des crédits** : Les tests OpenAI ne fonctionneront que si vous avez des crédits disponibles
2. **Fallback toujours disponible** : Même sans OpenAI, le système fonctionne avec les réponses prédéfinies
3. **Latence variable** : OpenAI peut prendre 1-2 secondes, c'est normal
4. **Logs utiles** : Consultez toujours la console pour comprendre ce qui se passe

## 🎉 Résultat Attendu

Après tous les tests, vous devriez avoir :
- ✅ Système fonctionnel avec fallback
- ✅ Système fonctionnel avec OpenAI (si crédits disponibles)
- ✅ Support multilingue (FR/EN)
- ✅ Gestion d'erreurs robuste
- ✅ Performance acceptable

---

**Bon test ! 🚀**



