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
}