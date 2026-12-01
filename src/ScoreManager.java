import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class ScoreManager {

    private final Path fichier;

    public ScoreManager() {
        this("data/scores.txt");
    }

    public ScoreManager(String chemin) {
        this.fichier = Paths.get(chemin);
    }

    // Enregistre pseudo;score;date. Renvoie false en cas d'erreur (sans planter).
    public boolean sauvegarder(String pseudo, int score) {
        try {
            Path dossier = fichier.toAbsolutePath().getParent();
            if (dossier != null) {
                Files.createDirectories(dossier);
            }
            String date = LocalDateTime.now()
                    .format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm"));
            String ligne = nettoyer(pseudo) + ";" + score + ";" + date
                    + System.lineSeparator();
            Files.write(fichier, ligne.getBytes(StandardCharsets.UTF_8),
                    StandardOpenOption.CREATE, StandardOpenOption.APPEND);
            return true;
        } catch (IOException e) {
            System.err.println("[ERREUR] Sauvegarde du score impossible : " + e.getMessage());
            return false;
        }
    }

    // Retire le separateur ';' et les retours a la ligne du pseudo
    private String nettoyer(String pseudo) {
        if (pseudo == null || pseudo.isBlank()) {
            return "Anonyme";
        }
        return pseudo.replace(";", "").replace("\n", "").replace("\r", "").trim();
    }
}
