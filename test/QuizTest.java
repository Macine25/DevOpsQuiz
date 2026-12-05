import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;
import java.util.List;

public class QuizTest {

    private Quiz quiz;
    private Question questionTest;

    @BeforeEach
    public void setUp() {
        // On crée une fausse question pour le test
        // La bonne réponse est l'index 0 (donc "A")
        String[] choix = {"Choix A", "Choix B", "Choix C", "Choix D"};
        questionTest = new Question("Question de test ?", choix, 0, "Test");
        
        List<Question> questions = new ArrayList<>();
        questions.add(questionTest);
        
        quiz = new Quiz(questions);
    }

    @Test
    public void testBonneReponse() {
        // On simule le choix 0, ce qui devrait être correct
        boolean resultat = quiz.verifierResponse(0);
        assertTrue(resultat, "La repense a du etre juste");
    }

    @Test
    public void testMauvaiseReponse() {
        // On simule le choix 1, ce qui devrait être faux
        boolean resultat = quiz.verifierResponse(1);
        assertFalse(resultat, "La réponse B aurait dû être fausse");
    }

    @Test
    public void testCalculDuScore() {
        // Au début, le score doit être de 0
        assertEquals(0, quiz.calculerScore());
        
        // On répond correctement
        quiz.verifierResponse(0);
        
        // Le score doit maintenant être de 1
        assertEquals(1, quiz.calculerScore());
    }

@Test
    public void testAppreciation() {
        // Au début, 0 bonne réponse sur 1 question = 0% -> "Il faut réviser..."
        assertEquals("Il faut réviser vos classiques...", quiz.getAppreciation());
        
        // On répond correctement (1/1 = 100%) -> "Excellent !"
        quiz.verifierResponse(0);
        assertEquals("Excellent ! Vous êtes un vrai DevOps !", quiz.getAppreciation());
    }



}
