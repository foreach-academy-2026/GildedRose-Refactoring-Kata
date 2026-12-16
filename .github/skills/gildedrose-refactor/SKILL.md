---
name: gildedrose-refactor
description: Guide le refactoring incrémental du kata Gilded Rose en Java (tests, préservation du comportement, ajout de Conjured, respect de SOLID). Utiliser pour toute modification du code ou des tests dans le dossier Java.
---

# Refactoring du kata Gilded Rose (Java)

## Périmètre

- Travailler uniquement dans `Java/` ; ne jamais modifier `Java-Spock/` ni les autres dossiers du dépôt.
- Lire `GildedRoseRequirements_fr.md` et les tests existants avant de modifier le code.
- Ne jamais modifier `Java/src/main/java/com/gildedrose/Item.java` ni ses propriétés ; conserver le champ `items` de `GildedRose`.

## Commandes et contraintes

- Depuis `Java/`, exécuter les tests avec `./mvnw.cmd test` (Windows/Git Bash).
- Ne pas utiliser `./gradlew` : le wrapper Gradle 8.11 n'est pas compatible avec Java 25 sur ce poste.
- Le `pom.xml` cible Java 8 : ne pas utiliser de syntaxe ni d'API Java 9+ (`var`, switch expression, `List.of`, text blocks, etc.).

## Procédure

1. Exécuter `./mvnw.cmd test` avant toute modification et noter le nombre de tests et leur résultat.
2. Tout changement de comportement (ex. Conjured) commence par des tests qui échouent, ensuite implémentés jusqu'au vert.
3. Refactorer par petits changements qui préservent le comportement, sans réécrire l'application depuis zéro.
4. Relancer `./mvnw.cmd test` après chaque changement et signaler clairement le résultat (nombre de tests, échecs).
5. Valider chaque étape par un commit ciblé dont le message décrit le changement.
6. Viser SOLID, en particulier SRP et OCP : isoler la règle de mise à jour de chaque type d'article et permettre l'ajout de Conjured sans modifier les règles existantes, sans sur-ingénierie.
7. Ne pas inventer de comportement non spécifié ; en cas de doute, poser la question.
8. Résumer les fichiers modifiés, les tests ajoutés et les validations effectuées.

## Règle Conjured

- Un article est Conjured si son nom commence par `Conjured`.
- Un Conjured voit sa qualité baisser de 2 par jour avant échéance, puis de 4 par jour une fois la date de péremption passée (`sellIn < 0` après décrément).
- Sa qualité ne descend jamais sous 0 et `sellIn` diminue de 1 comme pour un article normal.