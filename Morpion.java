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
}