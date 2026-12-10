import java.io.FileDescriptor;
import java.io.FileOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Scanner;

public class Main {

    private static final int NB_QUESTIONS = 10;

    public static void main(String[] args) {
        // UTF-8 pour que les accents s'affichent aussi dans Docker
        System.setOut(new PrintStream(new FileOutputStream(FileDescriptor.out), true, StandardCharsets.UTF_8));
        Scanner sc = new Scanner(System.in, StandardCharsets.UTF_8);
        QuestionBank banque = new QuestionBank();
        ScoreManager scores = new ScoreManager();
        AppLogger.info("Demarrage de DevOpsQuiz");

        while (true) {
            afficherMenu();
            String choix = lireLigne(sc);
            if (choix == null) {
                System.out.println();
                System.out.println("Au revoir !");
                return;
            }
            if (!InputValidator.estChoixMenuValide(choix)) {
                System.out.println("Choix invalide. Entrez 1, 2, 3 ou 4.");
                continue;
            }
            switch (choix.trim()) {
                case "1" -> {
                    if (!jouer(sc, banque, scores)) {
                        System.out.println();
                        System.out.println("Au revoir !");
                        return;
                    }
                }
                case "2" -> afficherRegles();
                case "3" -> afficherScores(scores);
                default -> {
                    System.out.println("Au revoir !");
                    return;
                }
            }
        }
    }

    private static void afficherMenu() {
        System.out.println();
        System.out.println("DEVOPS QUIZ");
        System.out.println("1. Commencer un quiz");
        System.out.println("2. Consulter les règles");
        System.out.println("3. Afficher les meilleurs scores");
        System.out.println("4. Quitter");
        System.out.print("Votre choix : ");
    }

    private static void afficherRegles() {
        System.out.println();
        System.out.println("RÈGLES DU QUIZ");
        System.out.println("- Choisissez une catégorie ou le quiz général.");
        System.out.println("- Vous répondez à " + NB_QUESTIONS + " questions à 4 choix (A, B, C ou D).");
        System.out.println("- Une seule réponse est correcte : 1 point par bonne réponse.");
        System.out.println("- À la fin, votre note, votre pourcentage et un message s'affichent.");
        System.out.println("- Votre score est enregistré avec votre pseudo et la date. Bonne chance a tous !");
    }

    private static void afficherScores(ScoreManager scores) {
        System.out.println();
        System.out.println("MEILLEURS SCORES");
        List<String> meilleurs = scores.meilleursScores(5);
        if (meilleurs.isEmpty()) {
            System.out.println("Aucun score enregistré pour le moment.");
            return;
        }
        for (int i = 0; i < meilleurs.size(); i++) {
            System.out.println((i + 1) + ". " + meilleurs.get(i));
        }
    }

    // renvoie false si l'entrée est terminée
    private static boolean jouer(Scanner sc, QuestionBank banque, ScoreManager scores) {
        List<Question> questions = null;
        while (questions == null) {
            System.out.println();
            System.out.println("Catégories : " + String.join(", ", InputValidator.CATEGORIES) + " ou Général");
            System.out.print("Votre catégorie : ");
            String saisie = lireLigne(sc);
            if (saisie == null) {
                return false;
            }
            String s = saisie.trim();
            if (s.equalsIgnoreCase("general") || s.equalsIgnoreCase("général")) {
                questions = banque.getQuestionsGenerales(NB_QUESTIONS);
            } else if (InputValidator.estCategorieValide(s)) {
                questions = banque.getQuestionsParCategorie(s, NB_QUESTIONS);
            } else {
                System.out.println("Catégorie inconnue.");
            }
        }

        if (questions.isEmpty()) {
            System.out.println("Aucune question disponible pour ce choix.");
            return true;
        }

        Quiz quiz = new Quiz(questions);
        int numero = 1;
        while (quiz.aEncoreDesQuestions()) {
            Question q = quiz.getQuestionCourante();
            System.out.println();
            System.out.println("Question " + numero + "/" + questions.size() + " : " + q.getEnonce());
            String[] choix = q.getChoix();
            for (int i = 0; i < choix.length; i++) {
                System.out.println("  " + (char) ('A' + i) + ". " + choix[i]);
            }
            int index = demanderReponse(sc);
            if (index < 0) {
                return false;
            }
            if (quiz.verifierResponse(index)) {
                System.out.println("Bonne réponse !");
            } else {
                System.out.println("Mauvaise réponse.");
            }
            quiz.questionSuivante();
            numero++;
        }

        int score = quiz.calculerScore();
        System.out.println();
        System.out.println("=== Fin du quiz ===");
        System.out.println("Note : " + score + "/" + questions.size());
        System.out.printf("Pourcentage : %.0f%%%n", quiz.getPourcentage());
        System.out.println(quiz.getAppreciation());

        String pseudo = null;
        while (pseudo == null) {
            System.out.print("Votre pseudo : ");
            String saisie = lireLigne(sc);
            if (saisie == null) {
                return false;
            }
            if (InputValidator.estPseudoValide(saisie)) {
                pseudo = saisie.trim();
            } else {
                System.out.println("Pseudo invalide (1 à 20 caractères, sans ';').");
            }
        }
        AppLogger.info("Fin de partie : pseudo=" + pseudo + ", score=" + score + "/" + questions.size());
        if (scores.sauvegarder(pseudo, score)) {
            System.out.println("Score enregistré.");
        } else {
            System.out.println("Le score n'a pas pu être enregistré.");
        }
        return true;
    }

    // index 0 à 3 (A à D), ou -1 si l'entrée est terminée
    private static int demanderReponse(Scanner sc) {
        while (true) {
            System.out.print("Votre réponse (A, B, C ou D) : ");
            String saisie = lireLigne(sc);
            if (saisie == null) {
                return -1;
            }
            if (InputValidator.estReponseValide(saisie)) {
                return saisie.trim().toUpperCase().charAt(0) - 'A';
            }
            System.out.println("Saisie invalide. Tapez A, B, C ou D.");
        }
    }

    private static String lireLigne(Scanner sc) {
        return sc.hasNextLine() ? sc.nextLine() : null;
    }
}
