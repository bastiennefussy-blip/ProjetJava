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
        // Lecture des noms des joueurs
        System.out.print("Nom du joueur 1 (X) : ");
        String nom1 = sc.nextLine();
        System.out.print("Nom du joueur 2 (O) : ");
        String nom2 = sc.nextLine();
        String nom = nom1;
        char symbole = 'X';

        while (true) {
            jeu.afficher();
            System.out.println("Au tour de " + nom + " (" + symbole + ")");
            // Lecture des coordonnées de la case à jouer
            int ligne = lireNombre(sc, "Ligne (1-3) : ");
            int colonne = lireNombre(sc, "Colonne (1-3) : ");
            while (!jeu.jouer(ligne - 1, colonne - 1, symbole)) {
                System.out.println("Case invalide ou deja prise, recommence.");
                ligne = lireNombre(sc, "Ligne (1-3) : ");
                colonne = lireNombre(sc, "Colonne (1-3) : ");
            }
            // Passage à l'autre joueur
            if (symbole == 'X') {
                symbole = 'O';
                nom = nom2;
            } else {
                symbole = 'X';
                nom = nom1;
            }
            // Vérification de la victoire
            if (jeu.aGagne(symbole)) {
                jeu.afficher();
                System.out.println("Bravo " + nom + ", tu as gagne !");
                break;
            }
        }
    }
}
