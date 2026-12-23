import java.util.Scanner;
 
public class Main {
    private static int lireNombre(Scanner sc, String message) {
        System.out.print(message);
        int x = sc.nextInt();
        sc.nextLine();
        while (!(x >= 1 && x <= 3)) {
            System.out.print("Entre un nombre entre 1 et 3. " + message);
            x = sc.nextInt();
            sc.nextLine();
        }
        return x;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Morpion jeu = new Morpion();
        // Choix du mode de jeu
        int mode = 0;
        while (mode != 1 && mode != 2) {
            System.out.print("Choisissez le mode de jeu (1: joueur contre joueur, 2: joueur contre ordinateur) : ");
            mode = sc.nextInt();
            sc.nextLine();
        }
        // Choix du niveau de l'ordinateur si nécessaire
        int niveau = 0;
        if (mode == 2) {
            while (niveau != 1 && niveau != 2) {
                System.out.print("Choisissez le niveau de l'ordinateur (1: facile, 2: impossible) : ");
                niveau = sc.nextInt();
                sc.nextLine();
            }
        }
        // Lecture des noms des joueurs
        System.out.print("Nom du joueur 1 (X) : ");
        String nom1 = sc.nextLine();
        String nom2 = "Ordinateur";
        if (mode == 1) {
            System.out.print("Nom du joueur 2 (O) : ");
            nom2 = sc.nextLine();
        }
        String nom = nom1;
        char symbole = 'X';
        // Boucle principale du jeu
        while (true) {
            jeu.afficher();
            System.out.println("Au tour de " + nom + " (" + symbole + ")");
            if (mode == 2 && symbole == 'O') {
                // Tour de l'ordinateur
                int[] coup;
                if (niveau == 1) {
                    coup = jeu.coupAleatoire();
                } else {
                    coup = jeu.meilleurCoup(symbole);
                }
                jeu.jouer(coup[0], coup[1], symbole);
            } else {
                // Tour du joueur
                // Lecture des coordonnées de la case à jouer
                int ligne = lireNombre(sc, "Ligne (1-3) : ");
                int colonne = lireNombre(sc, "Colonne (1-3) : ");
                while (!jeu.jouer(ligne - 1, colonne - 1, symbole)) {
                    System.out.println("Case invalide ou deja prise, recommence.");
                    ligne = lireNombre(sc, "Ligne (1-3) : ");
                    colonne = lireNombre(sc, "Colonne (1-3) : ");
                }
            }
            // Vérification de la victoire
            if (jeu.aGagne(symbole)) {
                jeu.afficher();
                System.out.println("Bravo " + nom + ", tu as gagne !");
                break;
            }
            // Vérification de l'égalité
            if (jeu.estPleine()) {
                jeu.afficher();
                System.out.println("Match nul !");
                break;
            }
            // Passage à l'autre joueur
            if (symbole == 'X') {
                symbole = 'O';
                nom = nom2;
            } else {
                symbole = 'X';
                nom = nom1;
            }
        }
    }
}