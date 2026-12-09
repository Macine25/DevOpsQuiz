# DevOpsQuiz

Petit quiz en console écrit en Java (Linux, Git, Jenkins, Docker, DevOps).
Le code est compilé, testé puis déployé dans un conteneur Docker par Jenkins
à chaque push. Projet DevOps L3 MIAGE, fait à deux (Adam et Macine).

## Prérequis

Ubuntu ou WSL Ubuntu, avec : OpenJDK 21, Git, Docker. Jenkins pour le pipeline.
Pas de Maven, on utilise seulement javac et java.

```bash
sudo apt install -y openjdk-21-jdk git
javac -version
```

## Compiler et jouer

```bash
mkdir -p build/classes
javac -d build/classes $(find src -name "*.java")
java -cp build/classes Main
```

## Tests

Les tests JUnit utilisent le JAR qui est dans lib/.

```bash
mkdir -p build/test-classes
javac -d build/test-classes -cp build/classes:lib/junit-platform-console-standalone-1.10.2.jar $(find test -name "*.java")
java -jar lib/junit-platform-console-standalone-1.10.2.jar execute --class-path build/classes:build/test-classes --scan-class-path
```

## Docker

Il faut compiler avant, car l'image copie le dossier build/classes.

```bash
docker build -t devopsquiz .
docker run -it --rm -v quiz-data:/app/data devopsquiz
```

Le volume quiz-data garde les scores quand le conteneur est supprimé.
Commandes utiles : `docker ps`, `docker logs devopsquiz`, `docker stop devopsquiz`.

## Pipeline Jenkins

Le Jenkinsfile enchaîne : Checkout, Build (javac), Test (JUnit), Docker build,
Smoke test (on envoie "4" au jeu et on cherche "Au revoir"), Deploy.
Si un test échoue, le pipeline s'arrête et rien n'est déployé.

Pour le créer : New Item > Pipeline > "Pipeline script from SCM" > Git, avec l'URL
du dépôt, la branche develop et le chemin Jenkinsfile.

Jenkins tourne en local, donc GitHub ne peut pas le prévenir avec un webhook.
On utilise Poll SCM (`H/2 * * * *`) : Jenkins regarde le dépôt toutes les 2 minutes.

## Branches

main pour les versions validées, develop pour l'intégration, une branche
feature/... par tâche, avec pull request relue par l'autre. Les versions sont
taguées (v1.0.0, v1.1.0), voir CHANGELOG.md.
