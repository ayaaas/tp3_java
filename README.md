# Rapport Technique – Application Spring Boot : Gestion des Produits + Sécurité (TP3)

## Introduction
Cette application illustre une implémentation simple mais complète d’un système de gestion des produits avec :

- Interface web basée sur **Thymeleaf** + **Bootstrap**
- Persistance avec **Spring Data JPA**
- Base embarquée **H2 Database**
- Sécurisation avec **Spring Security** (3 utilisateurs : `user1`, `user2`, `admin`)
- Gestion des rôles via `@PreAuthorize`
- Accès à la console H2 totalement autorisé
- Navigation dynamique et affichage conditionnel avec les balises Spring Security dans Thymeleaf

Ce rapport explique la logique du code, la configuration de la sécurité, les entités, les contrôleurs et l’interface.



## Structure Générale du Projet

```text
src/
 ├── main/java/com.javacode.tp3_java
 │      ├── entities/
 │      │      └── Product.java
 │      ├── repository/
 │      │      └── ProductRepository.java
 │      ├── web/
 │      │      └── ProductController.java
 │      ├── sec/
 │      │      └── SecurityConfig.java
 │      └── Tp3JavaApplication.java
 └── main/resources/
        ├── templates/ (Thymeleaf)
        └── application.properties
```
Entité:
L’entité Product représente un produit et inclut des contraintes de validation
@Entity → Hibernate va créer une table PRODUCT

@GeneratedValue → id auto-généré

@NotEmpty, @Size, @Min → validation avant insertion


ProductRepository:
Hérite de JpaRepository

Donne accès automatiquement à save(), findAll(), deleteById()...



ProductController:

Ce contrôleur gère toutes les pages et opérations sur les produits.

Sécurisation par rôle

On utilise @PreAuthorize("hasRole('USER')") ou hasRole('ADMIN').


SecurityConfig:
Ce module configure entièrement la sécurité de l'application Spring Security. Il définit comment les utilisateurs sont authentifiés, comment les mots de passe sont protégés, et quelles pages sont accessibles selon les droits.
InMemoryUserDetailsManager
Ce composant définit une liste d’utilisateurs directement en mémoire (donc sans base de données).
Remarques

Les mots de passe sont encodés avec BCrypt grâce au PasswordEncoder défini plus haut.

Ces utilisateurs disparaissent à chaque redémarrage, car ils ne sont pas stockés dans une base.

Cette solution est très pratique pour un projet pédagogique, un test ou une démonstration.
✔ Accès totalement libre à la console H2

.requestMatchers("/h2-console/**").permitAll()

La console H2 ne demande aucune authentification, car elle doit pouvoir s’ouvrir sans blocage.
Si elle n’était pas autorisée, Spring empêcherait l’affichage par sécurité.

✔ Accès libre aux ressources publiques (Bootstrap, webjars, etc.)

.requestMatchers("/public/**", "/webjars/**").permitAll()

Ces dossiers contiennent des ressources statiques : CSS, JS, images.
Ils doivent être accessibles même si l’utilisateur n’est pas connecté.

✔ Toutes les autres pages nécessitent une authentification

.anyRequest().authenticated()

Cela signifie que toute URL non listée comme “publique” est protégée.
L’utilisateur doit donc être connecté pour accéder au reste du site.

✔ Page de connexion personnalisée

.formLogin(fl -> fl.loginPage("/login").permitAll())

L’application utilise une page /login créée par toi-même.

Tout le monde peut y accéder sans être authentifié.

✔ Désactivation de la protection CSRF

.csrf(csrf -> csrf.disable())

Spring Security bloque par défaut les actions POST pour éviter certaines attaques.
Cependant, la console H2 ne fonctionne pas avec cette protection, donc elle est désactivée dans ce projet.

✔ Autorisation d’afficher la console H2 dans une iframe

.headers(headers -> headers.frameOptions(frame -> frame.disable()))

Spring interdit normalement d'afficher l'application dans une iframe, mais la console H2 en nécessite une.
Cette règle permet donc à H2 de s’afficher correctement.

✔ Page personnalisée en cas d’accès refusé

.exceptionHandling(eh -> eh.accessDeniedPage("/notAuthorized"))

Quand un utilisateur authentifié tente d’accéder à une page qui demande un rôle supérieur :

Il est redirigé vers /notAuthorized

Au lieu de voir un message brut 403 Forbidden
Interface Thymeleaf:
layout1.html (layout principal avec navbar + dropdown rôle)

Tu peux ajouter ici ton screenshot.

✔ login.html (formulaire d’authentification)
<img width="1148" height="572" alt="Capture d’écran 2025-11-26 095500" src="https://github.com/user-attachments/assets/89babc40-e135-4023-8452-88c2b32bb6ac" />

✔ products.html (liste des produits, accès limité aux rôles)
<img width="1146" height="636" alt="Capture d’écran 2025-11-26 095321" src="https://github.com/user-attachments/assets/29ea746c-568d-409e-8797-96882f9e9b23" />
<img width="1140" height="662" alt="Capture d’écran 2025-11-26 095412" src="https://github.com/user-attachments/assets/6fdedbe4-9acb-41b1-9935-018437c8042e" />

Conclusion

Ce projet démontre :

la création d’une application Spring complète

la gestion des rôles via Spring Security

la sécurisation des pages avec @PreAuthorize

l’utilisation d’un système d’authentification InMemory

l’intégration d’une interface propre avec Thymeleaf + Bootstrap

une configuration correcte qui permet l’accès à la base H2

Tu peux maintenant utiliser ce rapport comme un README professionnel, idéal pour GitHub ou pour présenter ton travail à ton professeur.
<img width="1143" height="561" alt="Capture d’écran 2025-11-26 095252" src="https://github.com/user-attachments/assets/94eb149c-4c86-482c-a482-255eb0199bd7" />
