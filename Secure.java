/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

package secure;

import java.util.Scanner;

public class Secure {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        GestionUtilisateur gestion = new GestionUtilisateur();
        Authentification authentification = new Authentification(gestion);

        int choix;

        do {
            System.out.println("\n===== SECURE LOGIN =====");
            System.out.println("1. Creer un compte");
            System.out.println("2. Se connecter");
            System.out.println("3. Se deconnecter");
            System.out.println("4. Quitter");
            System.out.print("Votre choix : ");

            choix = scanner.nextInt();
            scanner.nextLine();

            switch (choix) {

                case 1:
                    System.out.print("Identifiant : ");
                    String identifiant = scanner.nextLine();

                    System.out.print("Mot de passe : ");
                    String motDePasse = scanner.nextLine();

                    if (gestion.inscrire(identifiant, motDePasse)) {
                        System.out.println("Compte cree avec succes !");
                    } else {
                        System.out.println("Cet identifiant existe deja.");
                    }
                    break;

                case 2:
                    System.out.print("Identifiant : ");
                    String idConnexion = scanner.nextLine();

                    System.out.print("Mot de passe : ");
                    String mdpConnexion = scanner.nextLine();

                    if (authentification.connecter(idConnexion, mdpConnexion)) {
                        System.out.println("Connexion reussie !");
                    } else {
                        System.out.println("Identifiant ou mot de passe incorrect.");
                    }
                    break;

                case 3:
                    authentification.deconnecter();
                    System.out.println("Deconnexion effectuee.");
                    break;

                case 4:
                    System.out.println("Fermeture de Secure Login.");
                    break;

                default:
                    System.out.println("Choix invalide.");
            }

        } while (choix != 4);

        scanner.close();
    }
}

