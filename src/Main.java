import java.util.Scanner;
public class Main
{
    public static void main(String[] args)
    {
        Scanner input = new Scanner(System.in);

        int choix = 0;
        do
        {
            do
            {
                System.out.println("1 : Exercice 1");
                System.out.println("2 : Exercice 2");
                System.out.println("3 : Exercice 3");
                System.out.println("0 : Quitter le programme");
                System.out.print("Votre choix : ");
                choix = input.nextInt();
            }while(choix < 0 || choix > 3);

            switch(choix)
            {
                case 1 :

    for(int i = 1; i <= 10; i++)
    {
        int nbEtoiles = (int)(Math.random() * 10) + 1;
        System.out.print("Lancer " + i + " : ");
        for(int j = 0; j < nbEtoiles; j++)
        {
            System.out.print("*");
        }
        System.out.println();
    }
                    break;
                case 2 :

    int n;
    do
    {
        System.out.print("Entrez un entier naturel n : ");
        n = scanner.nextInt();
    }while(n < 0);
    
    int U = 1;
    System.out.println("U0 = " + U);
    
    for(int i = 1; i < n; i++)
    {
        U = U + (1 / U);
        System.out.println("U" + i + " = " + U);
    }
    

                    break;
                case 3 :

                    // A vous de jouer

                    break;
                case 0 :
                    System.out.println("FIN DU PROGRAMME");
                    break;
            }
        }while(choix!=0);
    }
}