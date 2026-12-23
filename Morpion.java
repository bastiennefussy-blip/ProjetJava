
import java.util.Random;

public class Morpion {
    private char[][] grille = new char[3][3];
 
    // Constructeur : remplit la grille de cases vides
    public Morpion() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                grille[i][j] = ' ';
            }
        }
    }
 
    public void afficher() {
        System.out.println();
        System.out.println("    1   2   3");
        for (int i = 0; i < 3; i++) {
            System.out.println((i + 1) + "   " + grille[i][0] + " | " + grille[i][1] + " | " + grille[i][2]);
            if (i < 2) {
                System.out.println("   ---+---+---");
            }
        }
        System.out.println();
    }
    // Place un symbole. Renvoie false si le coup est impossible
    public boolean jouer(int ligne, int colonne, char symbole) {
        if (ligne < 0 || ligne > 2 || colonne < 0 || colonne > 2 || grille[ligne][colonne] != ' ') {
            return false;
        }
        grille[ligne][colonne] = symbole;
        return true;
    }
    // Vérifie si un joueur a gagné
    public boolean aGagne(char s) {
        for (int i = 0; i < 3; i++) {
            if (grille[i][0] == s && grille[i][1] == s && grille[i][2] == s) {
                return true;
            }
            if (grille[0][i] == s && grille[1][i] == s && grille[2][i] == s) {
                return true;
            }
        }
        // les deux diagonales
        if (grille[0][0] == s && grille[1][1] == s && grille[2][2] == s) {
            return true;
        }
        if (grille[0][2] == s && grille[1][1] == s && grille[2][0] == s) {
            return true;
        }
        return false;
    }
    // Vérifie si la grille est pleine
    public boolean estPleine() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (grille[i][j] == ' ') return false;
            }
        }
        return true;
    }
    // Fonction pour trouver le meilleur coup
    public int [] meilleurCoup(char symbole) {
        char adversaire =  'X';
        // Vérifie si l'ordinateur peut gagner au prochain coup
        for (int i =0; i < 3; i++){
            for (int j = 0; j < 3; j++){
                if (grille[i][j] == ' '){
                    grille[i][j] = symbole;
                    if (aGagne(symbole)){
                        grille[i][j] = ' ';
                        return new int[]{i, j};
                    }
                    grille[i][j] = ' ';
                }
            }
        }
        //Vérifie si l'adversaire peut gagner au prochain coup et bloque-le
        for (int i = 0; i < 3; i++){
            for (int j = 0; j < 3; j++){
                if (grille[i][j] == ' '){
                    grille[i][j] = adversaire;
                    if (aGagne(adversaire)){
                    grille[i][j] = ' ';
                    return new int[]{i, j};
                }
                grille[i][j] = ' ';
                }
            }
        }
        // Prends le centre si disponible
        if (grille[1][1] == ' '){
            return new int[]{1, 1};
        }
        // Vérifie si l'adversaire a deux coins opposés et prend un côté
        boolean coinsOpposes = (grille[0][0] == adversaire && grille[2][2] == adversaire) || (grille[0][2] == adversaire && grille[2][0] == adversaire);
        if (coinsOpposes && grille[1][1] == symbole) {
            int[][] cotes = {{0, 1}, {1, 0}, {1, 2}, {2, 1}};
            for (int[] cote : cotes) {
                if (grille[cote[0]][cote[1]] == ' ') return cote;
                // Prends le centre si disponible
                if (grille[1][1] == ' '){
                    return new int[]{1, 1};
                }
            }
        }

        // Sinon prends un coin si disponible
        if (grille[0][0] == ' '){
            return new int[]{0, 0};
        }
        if (grille[0][2] == ' '){
            return new int[]{0, 2};
        }
        if (grille[2][0] == ' '){
            return new int[]{2, 0};
        }
        if (grille[2][2] == ' '){
            return new int[]{2, 2};
        }
        return null;
    }
    // Fonction pour un coup aléatoire
    public int[] coupAleatoire() {
        int[] coup = new int[2];
        Random rand = new Random();
        coup[0] = rand.nextInt(3);
        coup[1] = rand.nextInt(3);
        while (grille[coup[0]][coup[1]] != ' ') {
            coup[0] = rand.nextInt(3);
            coup[1] = rand.nextInt(3);
        }
        return coup;
    }
}