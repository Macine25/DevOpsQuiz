import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class QuestionBank {
    private List<Question> toutesLesQuestions;

    public QuestionBank() {
        toutesLesQuestions = new ArrayList<>();
        initialiserQuestions();
    }

    private void initialiserQuestions() {
        // --- LINUX (4 questions) ---
        toutesLesQuestions.add(new Question("Quelle commande liste les fichiers ?", new String[]{"ls", "cd", "pwd", "mkdir"}, 0, "Linux"));
        toutesLesQuestions.add(new Question("Quelle commande change de dossier ?", new String[]{"ls", "cd", "mv", "rm"}, 1, "Linux"));
        toutesLesQuestions.add(new Question("Quelle commande affiche le répertoire courant ?", new String[]{"ls", "pwd", "cd", "cat"}, 1, "Linux"));
        toutesLesQuestions.add(new Question("Quelle commande affiche le contenu d'un fichier ?", new String[]{"cat", "ls", "grep", "touch"}, 0, "Linux"));

        // --- GIT / GITHUB (4 questions) ---
        toutesLesQuestions.add(new Question("Quelle commande initialise un dépôt Git ?", new String[]{"git clone", "git init", "git start", "git new"}, 1, "Git"));
        toutesLesQuestions.add(new Question("Quelle commande enregistre les modifications ?", new String[]{"git add", "git commit", "git push", "git pull"}, 1, "Git"));
        toutesLesQuestions.add(new Question("Quelle commande envoie le code sur GitHub ?", new String[]{"git push", "git pull", "git fetch", "git send"}, 0, "Git"));
        toutesLesQuestions.add(new Question("Quelle commande crée une nouvelle branche ?", new String[]{"git checkout -b", "git branch new", "git new-branch", "git create"}, 0, "Git"));

        // --- JENKINS (4 questions) ---
        toutesLesQuestions.add(new Question("Quel est le rôle principal de Jenkins ?", new String[]{"Gérer les bases de données", "Automatiser les builds et tests (CI/CD)", "Créer des conteneurs", "Éditer du code Java"}, 1, "Jenkins"));
        toutesLesQuestions.add(new Question("Que signifie CI dans CI/CD ?", new String[]{"Continuous Integration", "Central Intelligence", "Code Interface", "Container Image"}, 0, "Jenkins"));
        toutesLesQuestions.add(new Question("Quel fichier définit le pipeline dans Jenkins ?", new String[]{"pom.xml", "Jenkinsfile", "Dockerfile", "build.gradle"}, 1, "Jenkins"));
        toutesLesQuestions.add(new Question("Comment déclencher un build automatiquement ?", new String[]{"Poll SCM ou Webhook", "En cliquant sur Build Now", "En redémarrant Jenkins", "En modifiant le Jenkinsfile"}, 0, "Jenkins"));

        // --- DOCKER (4 questions) ---
        toutesLesQuestions.add(new Question("Quelle commande construit une image Docker ?", new String[]{"docker run", "docker build", "docker create", "docker image"}, 1, "Docker"));
        toutesLesQuestions.add(new Question("Quel fichier décrit une image Docker ?", new String[]{"Jenkinsfile", "docker-compose.yml", "Dockerfile", "Makefile"}, 2, "Docker"));
        toutesLesQuestions.add(new Question("Quelle commande lance un conteneur ?", new String[]{"docker start", "docker run", "docker exec", "docker pull"}, 1, "Docker"));
        toutesLesQuestions.add(new Question("À quoi sert un volume Docker ?", new String[]{"À accélérer le réseau", "À conserver les données hors du conteneur", "À compiler le code", "À créer des images"}, 1, "Docker"));

        // --- DEVOPS (4 questions) ---
        toutesLesQuestions.add(new Question("Que signifie DevOps ?", new String[]{"Développement et Opérations", "Développement et Logiciel", "Données et Opérations", "Déploiement et Optimisation"}, 0, "DevOps"));
        toutesLesQuestions.add(new Question("Quel est le but du DevOps ?", new String[]{"Réduire les coûts matériels", "Accélérer la livraison de logiciels de qualité", "Remplacer les développeurs", "Créer des sites web"}, 1, "DevOps"));
        toutesLesQuestions.add(new Question("Quelles sont les 8 étapes du DevOps ?", new String[]{"Plan, Code, Build, Test, Release, Deploy, Operate, Monitor", "Plan, Code, Test, Deploy", "Code, Build, Test, Release", "Plan, Build, Deploy, Monitor"}, 0, "DevOps"));
        toutesLesQuestions.add(new Question("Quel outil est souvent utilisé pour le monitoring ?", new String[]{"Jenkins", "Git", "Prometheus/Grafana", "Docker"}, 2, "DevOps"));
    }

    public List<Question> getQuestionsParCategorie(String categorie, int nombre) {
        List<Question> filtrees = new ArrayList<>();
        for (Question q : toutesLesQuestions) {
            if (q.getCategorie().equalsIgnoreCase(categorie)) {
                filtrees.add(q);
            }
        }
        return tirerAuHasard(filtrees, nombre);
    }

    public List<Question> getQuestionsGenerales(int nombre) {
        return tirerAuHasard(new ArrayList<>(toutesLesQuestions), nombre);
    }

    private List<Question> tirerAuHasard(List<Question> liste, int nombre) {
        Collections.shuffle(liste);
        if (liste.size() <= nombre) {
            return liste;
        }
        return liste.subList(0, nombre);
    }
}
