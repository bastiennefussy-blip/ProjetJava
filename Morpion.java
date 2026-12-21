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
}