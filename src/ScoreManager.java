import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class ScoreManager {

    private record Entree(String pseudo, int score, String date) { }

    private final Path fichier;

    public ScoreManager() {
        this("data/scores.txt");
    }

    public ScoreManager(String chemin) {
        this.fichier = Paths.get(chemin);
    }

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

    public List<String> meilleursScores(int n) {
        List<Entree> entrees = new ArrayList<>();
        if (!Files.exists(fichier)) {
            return new ArrayList<>();
        }
        try {
            for (String ligne : Files.readAllLines(fichier, StandardCharsets.UTF_8)) {
                String[] p = ligne.split(";");
                if (p.length != 3) {
                    continue;
                }
                try {
                    entrees.add(new Entree(p[0], Integer.parseInt(p[1].trim()), p[2]));
                } catch (NumberFormatException e) {
                    // ligne abîmée, on l'ignore
                }
            }
        } catch (IOException e) {
            System.err.println("[ERREUR] Lecture des scores impossible : " + e.getMessage());
            return new ArrayList<>();
        }
        entrees.sort(Comparator.comparingInt(Entree::score).reversed());
        List<String> resultat = new ArrayList<>();
        for (int i = 0; i < Math.min(n, entrees.size()); i++) {
            Entree e = entrees.get(i);
            resultat.add(e.pseudo() + " - " + e.score() + "/10 - " + e.date());
        }
        return resultat;
    }

    private String nettoyer(String pseudo) {
        if (pseudo == null || pseudo.isBlank()) {
            return "Anonyme";
        }
        return pseudo.replace(";", "").replace("\n", "").replace("\r", "").trim();
    }
}
