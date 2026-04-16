# Lab22-Programation-Mobile - NumberBook

## 📱 Description
Application Android réalisée dans le cadre du Lab 22 de développement mobile.  
**NumberBook** permet de gérer des contacts en les synchronisant avec un serveur distant via une API REST.

## ✨ Fonctionnalités
- **Charger les contacts** : Lecture des contacts depuis le téléphone (ContentResolver)
- **Synchroniser** : Envoi des contacts vers un serveur MySQL via API REST
- **Rechercher** : Recherche de contacts sur le serveur par nom ou numéro
- **Ajouter manuellement** : Création de nouveaux contacts depuis l'application
- **Affichage moderne** : RecyclerView avec CardView et Avatar personnalisé

## 🛠️ Technologies utilisées
- **Langage** : Java
- **Communication HTTP** : Retrofit 2
- **Conversion JSON** : Gson
- **Base de données distante** : MySQL + PHP (API REST)
- **Base locale** : ContentResolver (contacts téléphone)
- **UI** : RecyclerView, CardView, Material Design
- **Permissions** : READ_CONTACTS (runtime)

## 📸 Captures d'écran

### Structure des packages
<img width="451" height="800" alt="packages" src="https://github.com/user-attachments/assets/98a752ff-83fb-40b2-a3ea-6aa4a2c34398" />


### AndroidManifest.xml (permissions)
<img width="869" height="724" alt="AndrMan" src="https://github.com/user-attachments/assets/d4bf0a2a-53ea-41a2-b288-ee788dc7c75e" />


### build.gradle (dépendances)
<img width="881" height="782" alt="gradle" src="https://github.com/user-attachments/assets/e8de56fb-6dc8-4d7d-8330-92199f058f78" />


### Contact.java (modèle)
<img width="876" height="813" alt="Cont1" src="https://github.com/user-attachments/assets/a8b27f8d-587e-41f0-af76-1a1c4b86556d" />
<img width="877" height="808" alt="Cont2" src="https://github.com/user-attachments/assets/2f897f12-4b01-4900-81a4-3aebd48c6421" />
<img width="818" height="256" alt="Cont3" src="https://github.com/user-attachments/assets/b247229e-23f5-4c39-b4d4-98feb8dd0a3a" />

### ContactApi.java (interface Retrofit)
<img width="881" height="676" alt="ContApi" src="https://github.com/user-attachments/assets/d9b03c33-3746-4012-99e2-ec06600dde56" />

### RetrofitClient.java (configuration)
<img width="877" height="772" alt="RetroFit" src="https://github.com/user-attachments/assets/6dff431b-089b-41df-a6a5-dbe210c39f55" />


### ContactAdapter.java (RecyclerView)
<img width="892" height="809" alt="ContAdap1" src="https://github.com/user-attachments/assets/cda6417e-97f7-4907-a521-3ff5422018a9" />
<img width="883" height="813" alt="ContAdap2" src="https://github.com/user-attachments/assets/fa1b99d7-b182-4c2d-a27e-d2ae47500f05" />
<img width="884" height="811" alt="ContAdap3" src="https://github.com/user-attachments/assets/f1c98c1a-f99a-4a25-bc8b-7864187d9096" />
<img width="811" height="383" alt="ContAdap4" src="https://github.com/user-attachments/assets/7fb8c425-5315-428b-b7f9-bce5645893ee" />

### MainActivity.java 
<img width="898" height="800" alt="Main1" src="https://github.com/user-attachments/assets/42e6512b-4ac7-4cf4-9753-f2b64273264f" />
<img width="903" height="802" alt="Main2" src="https://github.com/user-attachments/assets/60d3337d-d83c-4e17-a544-78386d73e782" />
<img width="903" height="795" alt="Main3" src="https://github.com/user-attachments/assets/c064ccdc-4c32-45de-99dd-b50c26b1cb77" />
<img width="1176" height="795" alt="Main4" src="https://github.com/user-attachments/assets/4fdce6e3-a899-49c8-9bb9-bc6beedbb24e" />
<img width="1181" height="805" alt="Main5" src="https://github.com/user-attachments/assets/938cd63f-d20b-418d-a778-d8d39caaadbc" />
<img width="1193" height="794" alt="Main6" src="https://github.com/user-attachments/assets/fd7dab46-8fe0-4fd3-af3f-1c7679162e14" />
<img width="1105" height="802" alt="Main7" src="https://github.com/user-attachments/assets/64303019-c048-40e2-aa1c-162b2a04c1e9" />
<img width="1022" height="797" alt="Main8" src="https://github.com/user-attachments/assets/c367ce9e-0be9-437f-a392-bb50a15b93b4" />
<img width="1042" height="533" alt="Main9" src="https://github.com/user-attachments/assets/34c82354-bf20-4082-9679-2a4da45e8623" />

### activity_main.xml (layout)
<img width="1197" height="821" alt="activ_layout" src="https://github.com/user-attachments/assets/54615803-9413-42af-8b35-ad3a29412bf9" />


### item_contact.xml (layout item)
<img width="1206" height="808" alt="item_lay" src="https://github.com/user-attachments/assets/aa8bd118-f0fd-45ad-9ccd-1a337dbb6c92" />


### Base de données MySQL (phpMyAdmin)
<img width="1081" height="269" alt="SQL" src="https://github.com/user-attachments/assets/e558f8f4-fb8f-432a-a817-e1aa53871022" />


### API PHP (insertContact.php)
<img width="952" height="849" alt="insertCont1" src="https://github.com/user-attachments/assets/0b8f05af-f8f0-4ba0-b300-b6499e601857" />
<img width="844" height="370" alt="insertCont2" src="https://github.com/user-attachments/assets/476e9946-8de5-48ee-8225-5d26dff7e5d6" />

### API PHP (searchContact.php)
<img width="817" height="539" alt="searchCont" src="https://github.com/user-attachments/assets/6c529e99-ab78-48ac-87b8-f087dc0c142b" />


## 🎥 Démonstration vidéo


https://github.com/user-attachments/assets/9bf95e0a-679b-4b03-bbb4-d76194b9c6cc



## 🧠 Concepts clés abordés

| Concept | Rôle |
|---------|------|
| **ContentResolver** | Accès aux contacts du téléphone |
| **READ_CONTACTS** | Permission pour lire les contacts (runtime) |
| **Retrofit** | Bibliothèque pour appels API REST |
| **GsonConverterFactory** | Conversion JSON ↔ Objets Java |
| **RecyclerView** | Affichage performant de listes |
| **CardView** | Design moderne des items |
| **Singleton** | Pattern pour RetrofitClient |
| **Callback** | Gestion asynchrone des requêtes réseau |
| **PDO** | Connexion sécurisée MySQL en PHP |

## 🔧 Méthodes importantes

### Android (Java)
| Méthode | Rôle |
|---------|------|
| `getContentResolver().query()` | Lecture des contacts système |
| `ContextCompat.checkSelfPermission()` | Vérification permission |
| `registerForActivityResult()` | Demande permission moderne |
| `Retrofit.Builder().baseUrl()` | Configuration Retrofit |
| `Call.enqueue()` | Requête asynchrone |

### API PHP
| Endpoint | Méthode | Rôle |
|----------|---------|------|
| `insertContact.php` | POST | Insérer un contact |
| `getAllContacts.php` | GET | Récupérer tous les contacts |
| `searchContact.php` | GET | Rechercher par mot-clé |

## 📊 Tests effectués

| Test | Résultat attendu | Statut |
|------|------------------|--------|
| Lecture contacts téléphone | Liste affichée | ✅ |
| Synchronisation vers serveur | Contacts en base MySQL | ✅ |
| Recherche par nom | Résultats filtrés | ✅ |
| Recherche par numéro | Résultats filtrés | ✅ |
| Ajout manuel contact | Nouveau contact ajouté | ✅ |



## 👤 Auteur
**abdotranscript25** El Hachimi Abdelhamid - Lab20 Programation Mobile

## 📅 Date de réalisation
Avril 2026
