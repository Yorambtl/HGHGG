import java.text.DecimalFormat;
import java.util.Random;
import java.util.Scanner;

public class Menu
{
    public static void main(String[] args)
    {
        int choix;

        Scanner scanner = new Scanner(System.in);
        //DecimalFormat decimalFormat = new DecimalFormat("#.##");
        do
        {
            do
            {
                System.out.println("1 - Exercice n°1");
                System.out.println("2 - Exercice n°2");
                System.out.println("3 - Exercice n°3");
                System.out.println("4 - Exercice n°4");
                System.out.println("0 - Quitter");
                System.out.print("Votre choix : ");
                choix = scanner.nextInt();
            } while (choix > 4);

            switch (choix)
            {
                case 0:
                    System.out.println("Fin du programme");
                    break;
                case 1:
                    double montant = 300;
                    int age;
                    String typeVehicule;
                    int nbAccidents;

                    do {
                        System.out.print("Votre âge : ");
                        age = scanner.nextInt();
                    }while (age < 18);

                    do {
                        System.out.print("Type de véhicule : v = voiture / m = moto / c = camion : ");
                        typeVehicule = scanner.next();
                    }while (!typeVehicule.equals("v") && !typeVehicule.equals("m") && !typeVehicule.equals("c"));

                    do {
                        System.out.print("Nombre d'accidents : ");
                        nbAccidents = scanner.nextInt();
                    }while (nbAccidents < 0);

                    if(age <= 25)
                    {
                        // jeune conducteur
                        montant *= 1.5;
                    }
                    else if(age <= 35)
                    {
                        montant *= 1.2;
                    }

                    if(typeVehicule.equals("v"))
                    {
                        montant += 100;
                    }
                    else if(typeVehicule.equals("m"))
                    {
                        montant += 50;
                    }
                    else if (typeVehicule.equals("c"))
                    {
                        montant += 200;
                    }
                    if (nbAccidents > 3)
                    {
                        montant += (nbAccidents - 3) * 30;
                    }
                    System.out.println("Votre contrat sera de  : " + montant + " euros");
                    // A vous de jouer

                    break;
                case 2:
                    int investissementA = 10000;
                    int investissementB = 15000;
                    double taux = 0.12;
                    int ftA = 0;
                    int ftB = 0;
                    int C0A = 3000;
                    int C0B = 4500;
                    int vanA = 0;
                    int vanB = 0;
                    System.out.println("Projet\tAnnée\tFlux de trésorerie");
                    for (int i = 1 ; i <= 4; i++)
                    {
                        ftA = ((int)(C0A / Math.pow(1 + taux, i)));
                        ftB = ((int)(C0B / Math.pow(1 + taux, i)));
                        System.out.println("A\t\t"+i+"\t\t"+ftA);
                        System.out.println("B\t\t" + i + "\t\t" + ftB);
                        vanA = vanA + ftA;
                        vanB = vanB + ftB;
                        C0A = (int)(C0A * 1.1);
                        C0B = (int)(C0B * 1.08);
                    }
                    vanA = vanA - investissementA;
                    vanB = vanB - investissementB;
                    System.out.println("La VAN de l'investissement A est de : " + vanA);
                    System.out.println("La VAN de l'investissement B est de : " + vanB);
                    // A vous de jouer

                    break;
                case 3:
                    Random random = new Random();
                    int nb1Joueur;
                    int nb2Joueur;
                    int nb1Ordinateur;
                    int nb2Ordinateur;
                    int totalJoueur = 0;
                    int totalOrdinateur = 0;

                    System.out.println("Nom\t\t\tNombre 1\tNombre 2\tTotal");
                    while (totalJoueur < 15 && totalOrdinateur < 15)
                    {
                        nb1Joueur = random.nextInt(1,6);
                        nb2Joueur =  random.nextInt(1,6);
                        nb1Ordinateur = random.nextInt(1,6);
                        nb2Ordinateur = random.nextInt(1,6);

                        if(nb1Joueur == nb2Joueur)
                        {
                            if(nb1Joueur == 6)
                            {
                                totalJoueur += 25;
                            }
                            else if(nb1Joueur == 3)
                            {
                                totalJoueur = 0;
                            }
                            else
                            {
                                totalJoueur += 5;
                            }
                        }
                        if(nb1Ordinateur == nb2Ordinateur)
                        {
                            if(nb1Ordinateur == 6)
                            {
                                totalOrdinateur += 25;
                            }
                            else if(nb1Ordinateur == 3)
                            {
                                totalOrdinateur = 0;
                            }
                            else
                            {
                                totalOrdinateur += 5;
                            }
                        }
                        System.out.println("Joueur\t\t"+nb1Joueur+"\t\t\t"+nb2Joueur+"\t\t\t"+totalJoueur);
                        System.out.println("Ordinateur\t"+nb1Ordinateur+"\t\t\t"+nb2Ordinateur+"\t\t\t"+totalOrdinateur);
                    }
                    if(totalJoueur >= totalOrdinateur)
                    {
                        System.out.println("Le joueur a gagné la partie !");
                    }
                    else
                    {
                        System.out.println("L'ordinateur a gagné la partie !");
                    }
                    // A vous de jouer

                    break;
                case 4:

                    int hauteur;
                    do {
                        System.out.print("Entrez la hauteur du triangle : ");
                        hauteur = scanner.nextInt();
                    }while(hauteur < 1 || hauteur > 9);

                    for (int i = hauteur; i > 0; i--)
                    {
                        // Afficher les espaces pour aligner à droite
                        for (int j = 0; j < hauteur - i; j++) {
                            System.out.print("  ");
                        }

                        // Afficher les numéros
                        for (int j = 0; j < i; j++) {
                            System.out.print(i + " ");
                        }

                        System.out.println(); // Sauter à la ligne suivante
                    }

                    // A vous de jouer

                    break;
            }
        }while (choix != 0);
    }
}
