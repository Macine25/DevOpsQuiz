import java.util.Arrays;
import java.util.List;

public class InputValidator {

    public static final List<String> CATEGORIES =
            Arrays.asList("Linux", "Git", "Jenkins", "Docker", "DevOps");

    public static boolean estReponseValide(String saisie) {
        if (saisie == null) {
            return false;
        }
        String s = saisie.trim().toUpperCase();
        return s.equals("A") || s.equals("B") || s.equals("C") || s.equals("D");
    }

    public static boolean estChoixMenuValide(String saisie) {
        if (saisie == null) {
            return false;
        }
        String s = saisie.trim();
        return s.equals("1") || s.equals("2") || s.equals("3") || s.equals("4");
    }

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

    // le ; sert de séparateur dans le fichier des scores
    public static boolean estPseudoValide(String pseudo) {
        if (pseudo == null) {
            return false;
        }
        String s = pseudo.trim();
        return !s.isEmpty() && s.length() <= 20 && !s.contains(";");
    }
}
