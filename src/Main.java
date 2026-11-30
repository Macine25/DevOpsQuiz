import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        System.out.println("DEVOPS QUIZ (version de test)");
        Scanner sc = new Scanner(System.in);
        System.out.print("Votre choix : ");
        if (sc.hasNextLine() && sc.nextLine().trim().equals("4")) {
            System.out.println("Au revoir !");
        }
    }
}
