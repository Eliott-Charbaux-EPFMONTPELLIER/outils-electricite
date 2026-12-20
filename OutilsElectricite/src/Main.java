import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Outils d'électricité");
        System.out.println("1 : calculer la tension U");
        System.out.print("Votre choix : ");
        int choix = sc.nextInt();

        if (choix == 1) {
            System.out.print("Résistance R (en ohms) : ");
            double R = sc.nextDouble();
            System.out.print("Courant I (en A) : ");
            double I = sc.nextDouble();
            double U = R * I;
            System.out.println("U = " + U + " V");
        }
    }
}
