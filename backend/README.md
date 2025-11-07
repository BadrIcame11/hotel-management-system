# 🏨 Hotel Management System

Système de gestion d'hôtel avec backend Spring Boot et frontend React TypeScript, intégrant un assistant IA/NLP pour le service client.

## 📋 Structure du Projet

```
hotel-management-system/
├── backend/          # Backend Spring Boot (Java)
└── frontend/         # Frontend React TypeScript
```

## 🛠️ Technologies

### Backend
- **Spring Boot 3.2.0** - Framework Java
- **MySQL** - Base de données
- **Spring Security + JWT** - Authentification
- **OpenAI API** - Assistant IA/NLP (mode hybride)
- **Maven** - Gestion de dépendances

### Frontend
- **React 18** - Bibliothèque UI
- **TypeScript** - Langage typé
- **Vite** - Build tool
- **Tailwind CSS** - Styling
- **Ant Design** - Composants UI
- **React Router** - Navigation

## 🚀 Installation

### Prérequis
- Java 17+
- Node.js 18+
- MySQL 8+
- Maven 3.6+

### Backend

1. **Cloner le projet** (si depuis GitHub)
```bash
git clone https://github.com/VOTRE_USERNAME/hotel-management-system.git
cd hotel-management-system/backend
```

2. **Configurer MySQL**
   - Démarrer MySQL
   - Créer la base de données `hotel_management` (se crée automatiquement)
   - Vérifier les paramètres dans `src/main/resources/application.yml` :
     ```yaml
     spring:
       datasource:
         url: jdbc:mysql://localhost:3306/hotel_management
         username: root
         password: votre_mot_de_passe
     ```

3. **Configurer OpenAI (optionnel)**
   - Créer une variable d'environnement : `OPENAI_API_KEY=votre_cle_ici`
   - Ou configurer dans IntelliJ : Run → Edit Configurations → Environment variables

4. **Démarrer le backend**
```bash
mvn spring-boot:run
```

Le backend sera accessible sur : `http://localhost:8080`

### Frontend

1. **Aller dans le dossier frontend**
```bash
cd ../frontend
```

2. **Installer les dépendances**
```bash
npm install
```

3. **Configurer l'URL du backend** (si nécessaire)
   - Créer un fichier `.env` :
   ```
   VITE_API_URL=http://localhost:8080/api
   ```

4. **Démarrer le frontend**
```bash
npm run dev
```

Le frontend sera accessible sur : `http://localhost:5173` (ou le port affiché)

## 👤 Comptes par défaut

### Admin
- **Username** : `admin`
- **Password** : `admin123`
- **Role** : ADMIN

### Réceptionniste
- **Username** : `receptionist`
- **Password** : `reception123`
- **Role** : RECEPTIONIST

## 🎯 Fonctionnalités

### Backend
- ✅ Authentification JWT (Guest & Admin)
- ✅ Gestion des réservations
- ✅ Gestion des commandes
- ✅ Gestion des services
- ✅ Gestion des activités
- ✅ Assistant IA/NLP avec mode hybride (OpenAI + Réponses prédéfinies)
- ✅ API REST complète

### Frontend
- ✅ Interface utilisateur moderne
- ✅ Dashboard Guest & Admin
- ✅ Chat IA intégré
- ✅ Gestion des réservations
- ✅ Gestion des commandes
- ✅ Interface responsive

## 🤖 Assistant IA/NLP

Le système intègre un assistant IA avec deux modes :

1. **OpenAI** : Réponses intelligentes générées par IA (nécessite des crédits)
2. **Fallback** : Réponses prédéfinies basées sur des mots-clés (gratuit)

Le système bascule automatiquement vers le fallback si OpenAI n'est pas disponible.

## 📡 API Endpoints

### Authentification
- `POST /api/guests/authenticate` - Connexion guest
- `POST /api/admins/authenticate` - Connexion admin

### IA/Chat
- `POST /api/ai/chat` - Chat avec l'assistant IA

### Autres endpoints
- Voir la documentation complète dans les controllers

## 🔧 Configuration

### Variables d'environnement

**Backend** :
- `OPENAI_API_KEY` - Clé API OpenAI (optionnel)

**Frontend** :
- `VITE_API_URL` - URL du backend (défaut: `http://localhost:8080/api`)

## 📝 Développement

### Backend
```bash
cd backend
mvn clean install
mvn spring-boot:run
```

### Frontend
```bash
cd frontend
npm install
npm run dev
```

## 🧪 Tests

### Backend
- Utiliser les fichiers `.http` dans le dossier backend
- Tester avec Postman ou l'outil HTTP Client d'IntelliJ

### Frontend
- Tester dans le navigateur après démarrage

## 📚 Documentation

- `GUIDE-TESTS-IA.md` - Guide de tests pour l'IA/NLP
- `AMELIORATIONS-REPONSES-PREDEFINIES.md` - Documentation des réponses prédéfinies
- `INTEGRATION-BACKEND-IA.md` - Documentation de l'intégration frontend/backend

## 🤝 Contribution

1. Fork le projet
2. Créer une branche (`git checkout -b feature/AmazingFeature`)
3. Commit les changements (`git commit -m 'Add some AmazingFeature'`)
4. Push vers la branche (`git push origin feature/AmazingFeature`)
5. Ouvrir une Pull Request

## 📄 License

Ce projet est propriétaire.

## 👥 Équipe

- Développement Backend & Frontend
- Intégration IA/NLP

## 📞 Support

Pour toute question, ouvrir une issue sur GitHub.

---

**Version** : 1.0.0
**Dernière mise à jour** : 2025-11-06

