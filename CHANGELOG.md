# Changelog

Toutes les modifications notables de ce projet seront documentées dans ce fichier.

## [1.0.0] - 2026-12-05
### Ajouté
- Application console DevOpsQuiz (classes Question, QuestionBank, Quiz).
- Configuration du pipeline Jenkins (Build et Test).
- Tests JUnit pour la logique du quiz (bonne réponse, mauvaise réponse, calcul du score).
- Conteneurisation avec Docker (Dockerfile, volume pour les scores).
- Étapes Docker Build, Smoke Test et Deploy dans le Jenkinsfile.

## [1.1.0] - 2026-12-05
### Ajouté
- Ajout d'une méthode d'appréciation du score dans la classe Quiz.
- Ajout du test JUnit correspondant.
## [1.2.0] - 2026-12-09
### Ajouté
- Menu principal complet (jouer, règles, meilleurs scores, quitter) dans Main.
- Choix d'une catégorie ou du quiz général, 10 questions par partie.
- Validation des saisies (InputValidator) : le jeu ne plante plus sur une saisie incorrecte.
- Sauvegarde et affichage des scores (ScoreManager), dans data/scores.txt.
- 20 questions dans la QuestionBank.
- Logs avec date et niveau (AppLogger) : démarrage, fin de partie et erreurs, visibles avec docker logs.
- Tests JUnit pour InputValidator (saisie invalide, catégorie valide, pseudo).
- README avec les commandes de compilation, de test, Docker et Jenkins.
