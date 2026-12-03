import java.util.List;

public class Quiz {
    private List<Question> questions;
    private int score;
    private int indexQuestionCourante;

    public Quiz(List<Question> questions) {
        this.questions = questions;
        this.score = 0;
        this.indexQuestionCourante = 0;
    }

    public boolean aEncoreDesQuestions() {
        return indexQuestionCourante < questions.size();
    }

    public Question getQuestionCourante() {
        return questions.get(indexQuestionCourante);
    }

    public void questionSuivante() {
        indexQuestionCourante++;
    }

    // Vérifie la réponse (index de 0 à 3)
    public boolean verifierResponse(int indexChoix) {
        if (!aEncoreDesQuestions()) return false;
        
        boolean correct = getQuestionCourante().estBonneReponse(indexChoix);
        if (correct) {
            score++;
        }
        return correct;
    }

    // Calcule le score sur 10
    public int calculerScore() {
        return score;
    }
    
    public double getPourcentage() {
        if (questions.isEmpty()) return 0;
        return ((double) score / questions.size()) * 100;
    }
}
