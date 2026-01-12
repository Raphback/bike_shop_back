# 🚲 Bike Shop API - Backend E-Commerce

Application backend pour un site e-commerce de vélos et accessoires.
Permet de consulter le catalogue, filtrer les produits et gérer un panier d'achat.
L'API est entièrement sécurisée par authentification JWT.

## 🛠️ Pré-requis

- **Java** : JDK 25
- **Maven** : 3.9+
- **Système** : Windows, Mac ou Linux

---

## 🚀 Installation et Lancement

1.  **Cloner ou télécharger le projet** dans un répertoire local.
2.  **Ouvrir un terminal** dans la racine du projet.
3.  **Lancer l'application** avec la commande suivante :
    ```bash
    mvn spring-boot:run
    ```

L'application démarrera sur le port **8080**.
- API URL : `http://localhost:8080`
- Console H2 : `http://localhost:8080/h2-console`

---

## 🔐 Sécurité & Authentification (IMPORTANT)

Cette API est sécurisée. **Toutes les requêtes** (sauf le login) nécessitent un **Token JWT**.

### 1️⃣ Obtenir un Token (Login)
Pour commencer, vous devez demander un token au serveur.

- **URL** : `POST /api/auth/login`
- **Body** : (Vide pour l'instant)
- **Exemple curl** :
  ```bash
  curl -X POST http://localhost:8080/api/auth/login
  ```
- **Réponse reçue** :
  ```json
  { "token": "eyJhbGciOiJIUzM4NCJ9.eyJzdWI..." }
  ```

### 2️⃣ Utiliser le Token
Copiez le token reçu (sans les guillemets). Vous devez l'ajouter dans les **Headers** de chaque requête.

- **Nom du Header** : `Authentication`
- **Valeur** : Votre token brut

**Exemple d'appel sécurisé :**
```bash
curl -H "Authentication: VOTRE_TOKEN_ICI" http://localhost:8080/api/bikes
```

---

## 📚 Documentation de l'API

### 🚲 Vélos (`/api/bikes`)

| Méthode | Endpoint | Description |
| :--- | :--- | :--- |
| `GET` | `/api/bikes` | Liste de tous les vélos |
| `GET` | `/api/bikes/{id}` | Détails d'un vélo spécifique |
| `GET` | `/api/bikes/filter` | Filtrer par `category`, `minPrice`, `maxPrice` |

### 🎒 Accessoires (`/api/accessories`)

| Méthode | Endpoint | Description |
| :--- | :--- | :--- |
| `GET` | `/api/accessories` | Liste de tous les accessoires |
| `GET` | `/api/accessories/{id}` | Détails d'un accessoire |
| `GET` | `/api/accessories/filter` | Filtrer par `minPrice`, `maxPrice` |

### 🛒 Panier (`/api/carts`)

Le panier est lié à un `userId` (ex: "user123").

| Méthode | Endpoint | Description |
| :--- | :--- | :--- |
| `GET` | `/api/carts/{userId}` | Voir le panier |
| `DELETE`| `/api/carts/{userId}` | Vider complètement le panier |
| **Vélos** | | |
| `POST` | `/api/carts/{userId}/bikes/{id}` | Ajouter un vélo |
| `DELETE`| `/api/carts/{userId}/bikes/{id}` | Retirer un vélo |
| **Accessoires** | | |
| `POST` | `/api/carts/{userId}/accessories/{id}` | Ajouter un accessoire |
| `DELETE`| `/api/carts/{userId}/accessories/{id}` | Retirer un accessoire |

---

## 🗄️ Base de Données (H2 Console)

Pour inspecter les données directement :

1.  Allez sur : [http://localhost:8080/h2-console](http://localhost:8080/h2-console)
2.  **JDBC URL** : `jdbc:h2:mem:bikeshop`
3.  **User Name** : `sa`
4.  **Password** : (laisser vide)
5.  Cliquez sur **Connect**

Vous pourrez voir les tables `BIKES`, `ACCESSORIES`, `CARTS`.

---

## 🧪 Tester rapidement dans le navigateur

Puisque l'API est sécurisée, vous ne pouvez pas juste cliquer sur les liens.
**Astuce** : Ouvrez la console développeur (F12) sur une page blanche et collez ce code (après avoir remplacé le token) :

```javascript
// Remplacez par votre token
const TOKEN = "VOTRE_TOKEN_ICI"; 

fetch('http://localhost:8080/api/bikes', {
    headers: { 'Authentication': TOKEN }
})
.then(r => r.json())
.then(data => console.log(data));
```