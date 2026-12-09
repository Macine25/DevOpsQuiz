import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class AppLogger {

    private static final DateTimeFormatter FORMAT =
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    public static void info(String message) {
        ecrire("INFO", message);
    }

    public static void erreur(String message) {
        ecrire("ERREUR", message);
    }
    private static void ecrire(String niveau, String message) {
        System.err.println(LocalDateTime.now().format(FORMAT) + " [" + niveau + "] " + message);
    }
}
