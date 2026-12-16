---
name: refactoring-gilded-rose
description: Guide le refactoring du kata Gilded Rose et de code similaire (Java, JavaScript) : tests d'abord, petits pas, SOLID, POO, design patterns, convention (-) Avant / (+) Après.
---

# Refactoring (kata Gilded Rose et code similaire) : méthode, SOLID, POO et design patterns

Ce skill aide à refactoriser du code existant, en priorité le kata Gilded Rose (JavaScript avec Jest), et aussi tout code similaire en Java (JUnit/Maven) ou autre langage, en s'appuyant sur le cours de la session (POO, SOLID) et sur des design patterns courants. La méthode est la même partout : seule la syntaxe change.

## Posture

- Répondre en français, avec des phrases courtes et des étapes concrètes.
- Personne débutante : expliquer le pourquoi de chaque changement en une phrase.
- Travailler uniquement dans le dossier du projet courant. Ne jamais lancer de commandes git sans demande explicite.
- Identifier d'abord le langage et l'outil de test du projet, puis adapter les exemples.

## 1. Méthode en 5 temps (toujours dans cet ordre)

1. Comprendre : lire l'énoncé et le code, repérer les règles métier.
2. Tests de caractérisation d'abord : écrire des tests qui décrivent ce que le code fait AUJOURD'HUI (cas normaux, cas limites : valeurs 0, bornes, plafond, exceptions). Un test = Arrange / Act / Assert, avec un nom qui décrit le comportement. Choisir pour chaque test l'objet qui correspond vraiment à la règle testée (un cas "jamais négatif" se teste avec un objet qui perd de la valeur, un cas "plafond" avec un objet qui en gagne).
3. Refactorer par petits pas : un seul changement à la fois, puis lancer les tests. Vert = on continue. Rouge = on annule le dernier pas.
4. Ajouter la nouveauté : écrire d'abord le test qui échoue, puis faire passer.
5. Vérifier et commit par petites étapes, avec un message clair.

Règles d'or :
- Un test juste qui échoue : on corrige le code, pas le test.
- Un test faux (mauvais objet, mauvaise valeur) : relire la règle de l'énoncé et corriger le test.
- Ne pas modifier les tests fournis par l'énoncé quand il l'interdit.
- Un refactoring ne change aucun comportement : si un test change, ce n'est plus du refactoring.
- Enregistrer le fichier (Cmd+S) avant de relancer les tests.

## 2. Convention de commentaires (-) Avant / (+) Après

Garder l'ancien code en commentaire et marquer le nouveau :

    /*
    (-) Avant modification
    ... ancien code ...
    */

    // (+) Après modification : explication en une phrase
    ... nouveau code ...

## 3. Repérer les odeurs de code

- Classe qui fait plusieurs métiers (données + fichier + email) : SRP, extraire une classe par responsabilité.
- Longue suite de if / else if / switch sur un type ou un texte : OCP, Strategy (une classe ou une fonction par cas).
- Sous-classe qui lance une exception ou ignore une méthode du parent : LSP, extraire une interface (ex. Flyable).
- Interface avec des méthodes inutiles pour certaines classes : ISP, découper en petites interfaces.
- new ClasseConcrete() dans une classe métier : DIP, injecter une abstraction par le constructeur.
- Même condition répétée : extraire une fonction ou une constante.
- Nombres ou textes "magiques" : constante (static final en Java, const en JS) ou enum.
- if imbriqués sur plusieurs niveaux : fonctions courtes, une fonction par cas.
- Méthode très longue : extraire des méthodes bien nommées.
- Hiérarchie d'héritage profonde : préférer la composition.

## 4. SOLID (résumé du cours)

SOLID = 5 principes pour un code propre, maintenable et évolutif. Ils ne sont pas une religion : parfois, briser les règles est la meilleure architecture.

- S, Single Responsibility (SRP) : une classe = une seule raison de changer. Avant : Invoice garde les données, s'écrit dans un fichier et s'envoie par email. Après : Invoice (données), InvoiceFileStorage (fichier), EmailService (envoi).
- O, Open/Closed (OCP) : ouvert à l'extension, fermé à la modification. Avant : un switch sur "PREMIUM" / "VIP". Après : interface DiscountPolicy et une classe par cas (Strategy).
- L, Liskov Substitution (LSP) : une classe enfant doit pouvoir remplacer son parent sans bug (même signature, mêmes types de retour, mêmes exceptions). Avant : Ostrich extends Bird avec un fly() qui lance une exception. Après : interface Flyable que seuls les oiseaux qui volent implémentent.
- I, Interface Segregation (ISP) : mieux vaut 3 petites interfaces qu'une grosse. Avant : MultiFunctionDevice (print, scan, fax). Après : Printable, Scannable, Faxable.
- D, Dependency Inversion (DIP) : dépendre d'abstractions, pas de classes concrètes. Avant : new EmailSender() dans le service. Après : le service reçoit un MessageSender dans son constructeur (injection de dépendance), ce qui permet de tester avec un faux.

Quand ignorer SOLID : prototypes et POC, micro-projets, contraintes techniques (performance, framework imposé).

## 5. Rappels POO (cours Java)

- Classe = modèle (nom avec majuscule), objet = instance (new). Attribut = variable d'instance, méthode = comportement (camelCase). Constructeur initialise l'objet.
- Modificateurs Java : private, protected, public, par défaut (package).
- 4 piliers : encapsulation (attributs private, getters/setters, validation), héritage (relation "est-un", une seule classe parente en Java), abstraction (abstract ou interface), polymorphisme (redéfinition @Override ou interface).
- Ne pas confondre surcharge (même nom, paramètres différents dans la même classe) et redéfinition (la sous-classe remplace la méthode du parent).
- Composition vs héritage : héritage = "est-un", couplage fort. Composition = "a-un" (une Voiture a un Moteur), couplage faible. Privilégier la composition.
- Interface = contrat sans implémentation (default possible). Classe abstraite = code commun partagé.
- Concepts avancés : génériques (T, E, K, V), collections List / Set / Map, enum (constantes en majuscules, évite les magic numbers), exceptions (throw, try/catch, exceptions métier), final (classe non héritable, méthode non redéfinissable, constante).

## 6. Design patterns utiles en refactoring

Ces patterns ne sont pas dans les fichiers de cours fournis. Les relier au cours du formateur s'il en parle.

- Strategy : algorithmes interchangeables derrière une interface (ou une fonction par cas en JavaScript). Remplace un switch sur un type. Applique OCP.
- Factory : centraliser la création d'objets selon un paramètre, pour ne pas disperser des new ni des switch.
- Observer : un objet notifie plusieurs abonnés quand son état change, sans les connaître.
- Decorator : ajouter un comportement à un objet en l'enveloppant, sans modifier sa classe.
- Template Method : une classe abstraite fixe les étapes d'un algorithme, les sous-classes remplissent certaines étapes.
- Adapter : faire coopérer une classe existante avec une interface attendue.
- DTO : petit objet qui ne contient que des données, pour exposer une API sans révéler le modèle interne.
- Repository : isoler l'accès aux données derrière une interface (SRP + DIP).
- Dependency Injection : fournir les dépendances de l'extérieur (constructeur). C'est la mise en pratique du DIP.
- Singleton : à éviter par défaut (état global, tests difficiles).

Choisir un pattern seulement si un problème réel le justifie. Trop d'abstraction rend le code difficile à comprendre.

## 7. Exemple type : Gilded Rose (JavaScript, Jest)

Ancien code : de nombreux if imbriqués selon le nom de l'objet. Refactoring : constantes (AGED_BRIE, BACKSTAGE, SULFURAS, MAX_QUALITY, MIN_QUALITY), petites fonctions increaseQuality / decreaseQuality, une fonction par type (updateNormalItem, updateAgedBrie, updateBackstage) et un switch qui choisit la bonne. Les 10 tests de caractérisation restent verts. Ensuite, la nouveauté Conjured (perd 2 de qualité par jour, 4 une fois périmé) s'ajoute avec une nouvelle fonction et un nouveau case, sans toucher aux autres. Commandes : npm install, npm test.

## 8. Checklist avant de rendre un refactoring

- Tous les tests passent, aucun test fourni n'a été modifié.
- Chaque classe a une seule responsabilité ; plus de switch sur un type quand un polymorphisme est possible.
- Pas de new concret dans la logique métier (injection).
- Noms clairs (classes en majuscule, méthodes en camelCase, constantes en majuscules).
- Commits petits avec des messages clairs.
- On peut expliquer en une phrase chaque modification et le principe qu'elle applique.