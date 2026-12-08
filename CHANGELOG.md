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
