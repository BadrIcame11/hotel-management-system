# 📤 Guide : Pousser le projet vers GitHub

## ✅ Étape 1 : Vérifier que Git est installé

Ouvrir PowerShell ou CMD et taper :
```bash
git --version
```

Si Git n'est pas installé : https://git-scm.com/download/win

---

## ✅ Étape 2 : Organiser le projet (Option A - Un seul repo)

### Créer un dossier parent

```bash
# Ouvrir PowerShell dans C:\Users\badri\Desktop
cd C:\Users\badri\Desktop

# Créer le dossier parent
mkdir hotel-management-system

# Déplacer les dossiers
move backend hotel-management-system\
move project hotel-management-system\frontend
```

**Résultat** :
```
C:\Users\badri\Desktop\hotel-management-system\
├── backend/
└── frontend/
```

---

## ✅ Étape 3 : Créer les fichiers .gitignore

J'ai déjà créé :
- ✅ `backend/.gitignore`
- ✅ `frontend/.gitignore`

Il faut aussi créer un `.gitignore` à la racine du projet parent :

```bash
cd hotel-management-system
```

Puis créer un fichier `.gitignore` à la racine avec ce contenu :

```gitignore
# Backend
backend/target/
backend/.idea/

# Frontend  
frontend/node_modules/
frontend/dist/
frontend/build/

# IDE
.idea/
*.iml
.vscode/

# OS
.DS_Store
Thumbs.db

# Environment
.env
*.log
```

---

## ✅ Étape 4 : Initialiser Git

```bash
# Aller dans le dossier parent
cd C:\Users\badri\Desktop\hotel-management-system

# Initialiser Git
git init

# Vérifier le statut
git status
```

---

## ✅ Étape 5 : Ajouter tous les fichiers

```bash
# Ajouter tous les fichiers (sauf ceux dans .gitignore)
git add .

# Vérifier ce qui va être commité
git status
```

Vous devriez voir :
- ✅ Les fichiers `.java`
- ✅ Les fichiers `.tsx`, `.ts`
- ✅ `pom.xml`, `package.json`
- ✅ `README.md`
- ❌ PAS de `node_modules/`
- ❌ PAS de `target/`
- ❌ PAS de `.idea/`

---

## ✅ Étape 6 : Faire le premier commit

```bash
git commit -m "Initial commit - Hotel Management System with IA/NLP integration"
```

---

## ✅ Étape 7 : Créer le repository sur GitHub

1. **Aller sur GitHub** : https://github.com
2. **Cliquer sur "New"** (bouton vert) ou le "+" en haut à droite
3. **Remplir le formulaire** :
   - Repository name : `hotel-management-system`
   - Description : `Hotel Management System - Backend Spring Boot + Frontend React with IA/NLP`
   - Public ou Private (au choix)
   - **NE PAS** cocher "Initialize with README" (on a déjà un README)
   - **NE PAS** cocher ".gitignore" (on en a déjà)
4. **Cliquer sur "Create repository"**

---

## ✅ Étape 8 : Connecter le projet local à GitHub

GitHub va vous montrer des instructions. Utilisez celles pour "push an existing repository" :

```bash
# Dans le dossier hotel-management-system
git branch -M main

# Ajouter le remote GitHub (remplacez USERNAME par votre username GitHub)
git remote add origin https://github.com/USERNAME/hotel-management-system.git

# Vérifier que le remote est ajouté
git remote -v
```

---

## ✅ Étape 9 : Pousser vers GitHub

```bash
# Pousser le code vers GitHub
git push -u origin main
```

Si GitHub vous demande vos identifiants :
- Username : votre username GitHub
- Password : créez un **Personal Access Token** (pas votre mot de passe)

**Créer un Personal Access Token** :
1. GitHub → Settings → Developer settings → Personal access tokens → Tokens (classic)
2. Generate new token
3. Donner un nom et sélectionner les permissions : `repo`
4. Copier le token et l'utiliser comme mot de passe

---

## ✅ Étape 10 : Vérifier sur GitHub

Aller sur : `https://github.com/VOTRE_USERNAME/hotel-management-system`

Vous devriez voir :
- ✅ Tous les fichiers du projet
- ✅ Le README.md affiché
- ✅ La structure backend/ et frontend/

---

## 📋 Instructions pour votre équipe

Pour cloner le projet, votre équipe doit faire :

```bash
# Cloner le repository
git clone https://github.com/VOTRE_USERNAME/hotel-management-system.git

cd hotel-management-system

# Backend
cd backend
# Configurer MySQL dans application.yml
mvn spring-boot:run

# Frontend (dans un autre terminal)
cd frontend
npm install
npm run dev
```

---

## 🔍 Vérifications avant le push

Avant de pousser, vérifiez que vous **N'AVEZ PAS** :
- ❌ Des mots de passe en clair dans le code
- ❌ Des clés API dans les fichiers
- ❌ Des fichiers `node_modules/` ou `target/`
- ❌ Des fichiers `.env` avec des secrets

Pour vérifier ce qui sera commité :
```bash
git status
```

---

## 🆘 En cas de problème

### Erreur : "remote origin already exists"
```bash
git remote remove origin
git remote add origin https://github.com/USERNAME/hotel-management-system.git
```

### Erreur : "authentication failed"
- Utiliser un Personal Access Token au lieu du mot de passe
- Ou configurer SSH : https://docs.github.com/en/authentication/connecting-to-github-with-ssh

### Erreur : "refusing to merge unrelated histories"
```bash
git pull origin main --allow-unrelated-histories
```

---

## ✅ Checklist finale

- [ ] Git installé
- [ ] Projet organisé (dossier parent créé)
- [ ] `.gitignore` créé dans backend, frontend et racine
- [ ] `README.md` créé
- [ ] Git initialisé (`git init`)
- [ ] Fichiers ajoutés (`git add .`)
- [ ] Premier commit fait (`git commit`)
- [ ] Repository GitHub créé
- [ ] Remote ajouté (`git remote add origin`)
- [ ] Code poussé (`git push`)
- [ ] Projet visible sur GitHub

---

**Une fois terminé, votre équipe pourra cloner le projet ! 🎉**

