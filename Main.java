import java.util.Scanner;
 
public class Main {
    private static int lireNombre(Scanner sc, String message) {
        System.out.print(message);
        while (!sc.hasNextInt()) {
            sc.next();
            System.out.print("Entre un nombre. " + message);
        }
        return sc.nextInt();
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Morpion jeu = new Morpion();
 
        System.out.print("Nom du joueur 1 (X) : ");
        String nom1 = sc.nextLine();
        System.out.print("Nom du joueur 2 (O) : ");
        String nom2 = sc.nextLine();
        String nom = nom1;
        char symbole = 'X';
        while (true) {
            jeu.afficher();
            System.out.println("Au tour de " + nom + " (" + symbole + ")");
 
            int ligne = lireNombre(sc, "Ligne (1-3) : ");
            int colonne = lireNombre(sc, "Colonne (1-3) : ");
            if (!jeu.jouer(ligne - 1, colonne - 1, symbole)) {
                System.out.println("Case invalide ou déjà prise, recommence.");
            }
        }
    }
}
