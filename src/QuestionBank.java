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
        // Exemple de questions (à compléter pour en avoir au moins 20)
        toutesLesQuestions.add(new Question(
            "Quelle commande permet de lister les fichiers sous Linux ?",
            new String[]{"ls", "cd", "pwd", "mkdir"},
            0, "Linux"
        ));
        
        toutesLesQuestions.add(new Question(
            "Quelle commande permet de cloner un dépôt Git ?",
            new String[]{"git pull", "git clone", "git init", "git commit"},
            1, "Git"
        ));

        toutesLesQuestions.add(new Question(
            "Quel est le rôle principal de Jenkins ?",
            new String[]{"Gérer les bases de données", "Automatiser les builds et tests (CI/CD)", "Créer des conteneurs", "Éditer du code Java"},
            1, "Jenkins"
        ));
        
        // AJOUTER D'AUTRES QUESTIONS ICI (Docker, DevOps, etc.)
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
        Collections.shuffle(liste); // Mélange la liste
        if (liste.size() <= nombre) {
            return liste;
        }
        return liste.subList(0, nombre); // Prend les N premières questions
    }
}
