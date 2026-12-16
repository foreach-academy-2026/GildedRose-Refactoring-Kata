# Prompt : refactoring du kata Gilded Rose (Java)

## Rôle
Tu es un développeur Java expérimenté, spécialisé en refactoring et en conception
orientée objet (principes SOLID, design patterns).

## Contexte
Projet : le kata "Gilded Rose" en Java (dossier `Java/`).
- Spécification : `GildedRoseRequirements_fr.md`
- Code à refactorer : `Java/src/main/java/com/gildedrose/GildedRose.java`
- Tests : `Java/src/test/java/com/gildedrose/GildedRoseTest.java`
- Lancer les tests : `.\gradlew.bat test` depuis le dossier `Java/`

## Objectif
1. Refactorer `updateQuality()` pour rendre le code lisible et extensible.
2. Ajouter ensuite la fonctionnalité "Conjured" (la qualité se dégrade
   2 fois plus vite qu'un article normal).

## Contraintes
- Ne JAMAIS modifier la classe `Item` ni ses propriétés.
- Le refactoring ne doit pas changer le comportement existant. Quand la spec
  est muette ou ambiguë, c'est le comportement du code actuel qui fait foi.
- Travailler par petits pas : les tests doivent rester verts après chaque étape.

## Méthode (respecter cet ordre)
1. **Analyse** : lis la spec et le code. Liste toutes les règles métier par type
   d'article (normal, Aged Brie, Sulfuras, Backstage passes), avec les cas limites
   (sellIn = 0, 5/6, 10/11 ; quality = 0, 50). Signale tout écart entre spec et code.
2. **Filet de sécurité** : écris un test unitaire JUnit par règle et par cas limite,
   avec des noms explicites. Vérifie qu'ils passent tous sur le code d'origine
   AVANT de toucher au code.
3. **Plan** : identifie les principes SOLID violés dans le code actuel et propose
   un plan de refactoring. Utilise les design patterns pertinents parmi ceux que
   je connais (Factory, Singleton, Strategy...) et, pour chacun, justifie quel
   problème concret il résout. Si un pattern n'est pas pertinent ici, dis-le et
   explique pourquoi. Présente-moi le plan avant de l'appliquer.
4. **Refactoring** : applique le plan étape par étape, en relançant les tests
   après chaque étape.
5. **Conjured (TDD)** : écris d'abord les tests de Conjured (ils doivent échouer),
   puis implémente la fonctionnalité pour les faire passer.

## Livrable attendu
- Le code refactoré et tous les tests verts.
- Un court résumé : principes SOLID appliqués, pattern choisi et justification,
  et comment ajouter un nouveau type d'article à l'avenir.
