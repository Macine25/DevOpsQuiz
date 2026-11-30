import java.util.Arrays;
import java.util.List;

public class InputValidator {

    public static final List<String> CATEGORIES =
            Arrays.asList("Linux", "Git", "Jenkins", "Docker", "DevOps");

    // Reponse a une question : A, B, C ou D (minuscules acceptees)
    public static boolean estReponseValide(String saisie) {
        if (saisie == null) {
            return false;
        }
        String s = saisie.trim().toUpperCase();
        return s.equals("A") || s.equals("B") || s.equals("C") || s.equals("D");
    }

    // Choix du menu principal : 1, 2, 3 ou 4
    public static boolean estChoixMenuValide(String saisie) {
        if (saisie == null) {
            return false;
        }
        String s = saisie.trim();
        return s.equals("1") || s.equals("2") || s.equals("3") || s.equals("4");
    }

    // Categorie existante (sans tenir compte des majuscules)
    public static boolean estCategorieValide(String categorie) {
        if (categorie == null) {
            return false;
        }
        for (String c : CATEGORIES) {
            if (c.equalsIgnoreCase(categorie.trim())) {
                return true;
            }
        }
        return false;
    }
}
