public class Question {
    private String enonce;
    private String[] choix;
    private int bonneReponse; // Index de 0 à 3 (pour A, B, C, D)
    private String categorie;

    public Question(String enonce, String[] choix, int bonneReponse, String categorie) {
        this.enonce = enonce;
        this.choix = choix;
        this.bonneReponse = bonneReponse;
        this.categorie = categorie;
    }

    public String getEnonce() {
        return enonce;
    }

    public String[] getChoix() {
        return choix;
    }

    public boolean estBonneReponse(int indexChoix) {
        return this.bonneReponse == indexChoix;
    }

    public String getCategorie() {
        return categorie;
    }
}
