import java.util.Scanner;
 
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Morpion jeu = new Morpion();
 
        System.out.print("Nom du joueur 1 (X) : ");
        String nom1 = sc.nextLine();
        System.out.print("Nom du joueur 2 (O) : ");
        String nom2 = sc.nextLine();
        jeu.afficher();
    }
}
