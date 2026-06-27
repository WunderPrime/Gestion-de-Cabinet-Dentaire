# 🦷 Cabinet Dentaire — Système de Gestion

Application console Java pour la gestion complète d'un cabinet dentaire : patients, rendez-vous, consultations, ordonnances, factures et bien plus.

---

## 📋 Description

**Cabinet Dentaire** est une application de bureau en ligne de commande développée en Java pur (sans framework ni base de données externe). Elle simule le fonctionnement d'un logiciel de gestion médicale avec trois profils utilisateurs distincts — Admin, Médecin et Secrétaire — chacun disposant de ses propres fonctionnalités et restrictions d'accès.

Toutes les données sont gérées en mémoire via des `ArrayList`, ce qui en fait un projet idéal pour illustrer les concepts fondamentaux de la **Programmation Orientée Objet** en Java : héritage, encapsulation, polymorphisme et architecture en couches.

---

## ✨ Fonctionnalités

### 👤 Administration
- Création, modification et activation/désactivation des comptes utilisateurs (médecins, secrétaires, admins)
- Gestion du catalogue des actes médicaux et des médicaments
- Listing complet des utilisateurs du système

### 🩺 Médecin
- Gestion des consultations (création, ajout d'actes, clôture)
- Rédaction d'ordonnances avec prescriptions détaillées
- Émission de certificats médicaux
- Accès au dossier médical complet des patients
- Visualisation de ses rendez-vous

### 📅 Secrétaire
- Gestion des patients (ajout, modification, recherche)
- Prise et gestion des rendez-vous (confirmation, annulation)
- Création et suivi des factures
- Enregistrement des paiements

---

## 🏗️ Architecture

```
src/
├── Main.java
├── modele/              # Entités métier
│   ├── Utilisateur.java
│   ├── Admin.java
│   ├── Secretaire.java
│   ├── Medecin.java
│   ├── Patient.java
│   ├── RendezVous.java
│   ├── Consultation.java
│   ├── Acte.java
│   ├── DossierMedical.java
│   ├── Ordonnance.java
│   ├── Prescription.java
│   ├── Medicament.java
│   ├── Facture.java
│   └── Certificat.java
├── service/             # Logique métier
│   ├── UtilisateurService.java
│   ├── AdminService.java
│   ├── PatientService.java
│   ├── RendezVousService.java
│   ├── ConsultationService.java
│   ├── OrdonnanceService.java
│   ├── CertificatService.java
│   ├── DossierMedicalService.java
│   ├── FactureService.java
│   └── CatalogueService.java
├── ui/                  # Menus console
│   ├── MenuPrincipal.java
│   ├── MenuAdmin.java
│   ├── MenuMedecin.java
│   └── MenuSecretaire.java
└── util/                # Utilitaires
    ├── InputHelper.java
    └── Session.java
```

Le projet suit une architecture **3 couches** (Modèle / Service / UI) :

- **`modele/`** — classes POJO représentant les entités du domaine
- **`service/`** — logique métier et règles de gestion
- **`ui/`** — menus interactifs en console
- **`util/`** — gestion de la session utilisateur et saisie clavier

### Hiérarchie d'héritage

```
Utilisateur
├── Admin
└── Secretaire
    └── Medecin
```

---

## 🚀 Lancement

### Prérequis
- Java 8 ou supérieur
- Un terminal (aucune dépendance externe)

### Compilation

```bash
cd CabinetDentaire/src
javac -d ../out modele/*.java util/*.java service/*.java ui/*.java Main.java
```

### Exécution

```bash
cd ../out
java Main
```

### Avec un IDE

Ouvrir le projet dans **IntelliJ IDEA** ou **Eclipse**, définir `Main.java` comme point d'entrée, puis lancer directement.

---

## 🔐 Accès par rôle

| Rôle | Accès |
|------|-------|
| **Admin** | Gestion des utilisateurs, catalogue actes/médicaments |
| **Médecin** | Consultations, ordonnances, certificats, dossiers médicaux |
| **Secrétaire** | Patients, rendez-vous, factures, paiements |

L'authentification est gérée via une classe `Session` (pattern Singleton) qui conserve l'utilisateur connecté et contrôle les accès tout au long de la session.

---

## 🛠️ Technologies

- **Java** (POO pure, sans framework)
- **Collections Java** (`ArrayList`) pour le stockage en mémoire
- **Architecture en couches** Modèle / Service / UI
- **Design Patterns** : Singleton (`Session`), Héritage et Polymorphisme

---

## 📌 Axes d'amélioration

- [ ] Persistance des données (base de données MySQL / PostgreSQL ou fichiers JSON)
- [ ] Interface graphique (JavaFX ou Swing)
- [ ] Gestion des conflits de rendez-vous (vérification créneau)
- [ ] Génération de rapports PDF (factures, ordonnances)
- [ ] Système de notifications / rappels
