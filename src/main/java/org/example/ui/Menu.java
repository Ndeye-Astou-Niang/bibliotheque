package org.example.ui;

import java.util.Scanner;

public class Menu {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        int taille_max=100;
        int i=0;
        int choix1;
        int choixrepA =1;
        int choixrepL =1;
        int choixrepE =1;
        int choixrepTout = 1;
        int choixAuteur,choixEmprunt,choixLivre;
        do {
            System.out.println("1. Partie livre");
            System.out.println("2. Partie Auteur");
            System.out.println("3. Partie Emprunt");
            System.out.println("4. Quitter");
            choix1 = sc.nextInt();
            switch (choix1){
                case 1:
                    do {
                        System.out.println("1. Ajouter Livre");
                        System.out.println("2. Afficher tous les Livres");
                        System.out.println("3. Rechercher Livre");
                        System.out.println("4. Modifier Livre");
                        System.out.println("5. Supprimer Livre");
                        System.out.println("6. Retour");
                        choixLivre = sc.nextInt();
                        switch (choixLivre){
                            case 1:
                                continue;
                            case 2:
                                continue;
                            case 3:
                                continue;
                            case 4:
                                continue;
                            case 5:
                                continue;
                            case 6:
                                System.out.println("Au revoir");
                                break;
                            default:
                                System.out.println("Valeur Invalide");
                        }
                    }while (choixrepL == 1 && choixLivre != 6);
                    break;
                case 2:
                    do {
                        System.out.println("1. Ajouter Auteur");
                        System.out.println("2. Afficher tous les Auteurs");
                        System.out.println("3. Rechercher Auteur");
                        System.out.println("4. Modifier Auteur");
                        System.out.println("5. Supprimer Auteur");
                        System.out.println("6. Retour");
                        choixAuteur = sc.nextInt();
                        switch (choixAuteur){
                            case 1:
                                continue;

                            case 2:
                                continue;

                            case 3:
                                continue;

                            case 4:
                                continue;

                            case 5:
                                continue;

                            case 6:
                                System.out.println("Au revoir");

                            default:
                                System.out.println("Valeur Invalide");
                                break;
                        }
                    }while (choixrepA == 1 && choixAuteur != 6);
                    break;
                case 3:
                    do {
                        System.out.println("1. Ajouter Emprunt");
                        System.out.println("2. Afficher tous les Emprunts");
                        System.out.println("3. Rechercher Emprunt");
                        System.out.println("4. Modifier Emprunt");
                        System.out.println("5. Supprimer Emprunt");
                        System.out.println("6. Retour");
                        choixEmprunt = sc.nextInt();
                        switch (choixEmprunt){
                            case 1:
                                continue;

                            case 2:
                                continue;

                            case 3:
                                continue;

                            case 4:
                                continue;

                            case 5:
                                continue;

                            case 6:
                                System.out.println("Au revoir");
                                break;
                            default:
                                System.out.println("Valeur Invalide");
                        }
                    }while (choixrepE == 1 && choixEmprunt != 6);
                    break;
            }
        }while (choixrepTout == 1 && choix1 != 4);



    }
}
