import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Outils d'électricité");
        System.out.println("1 : calculer la tension U");
        System.out.println("2 : calculer le courant I");
        System.out.println("3 : calculer la résistance R");
        System.out.println("4 : calculer la puissance P");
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
  
        if (choix == 2) {
            System.out.print("Tension U (en V) : ");
            double U = sc.nextDouble();
            System.out.print("Résistance R (en ohms) : ");
            double R = sc.nextDouble();
            double I = U / R;
            System.out.println("I = " + I + " A");
        } 
    
        if (choix == 3) {
            System.out.print("Tension U (en V) : ");
            double U = sc.nextDouble();
            System.out.print("Courant I (en A) : ");
            double I = sc.nextDouble();
            double R = U / I;
            System.out.println("R = " + R + " ohms");
        }
    
        if (choix == 4) {
            System.out.print("Tension U (en V) : ");
            double U = sc.nextDouble();
            System.out.print("Courant I (en A) : ");
            double I = sc.nextDouble();
            double P = U * I;
            System.out.println("P = " + P + " W");
        }
    
        if (choix < 1 || choix > 4) {
            System.out.println("Choix invalide");
        }
    }
}
