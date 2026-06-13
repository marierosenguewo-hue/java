   import java.util.Scanner;
   import java.util.ArrayList;
   public class Application {
        public static void main(String[] args) {
       /*      System.out.println("on fait du java à polytech Dijon !");
             Coordinate myCoordinate = new Coordinate(3,5);
        System.out.println(myCoordinate);
        Point monPoint = new Point(4,3);
        Vector monVecteur = new Vector(2,0);
        System.out.println(monPoint);
        monPoint.move(monVecteur);
        System.out.println(monPoint);
        System.out.println(monVecteur); */
        /*Scanner keyboard = new Scanner(System.in);
        System.out.println("quelle est nom votre nom");
        String nom=keyboard.nextLine();
        System.out.println("bonjour "+nom);
        System.out.println("quel est votre age?");
        int age=keyboard.nextInt();
        System.out.println(age);*/
       /* 
       ScannerTools myScannerTols = new ScannerTools();
        System.out.println("quel est votre age?");

        int age1 = myScannerTols.nextInt(); */
        ArrayList<Point> tableau_Point = new ArrayList<Point>();
        Scanner keyboard = new Scanner(System.in);
        System.out.println("combien de point souhaitez-vous saisir?");
        int nbr=keyboard.nextInt();
        System.out.println(nbr);
        for (int i=0; i<nbr; i++ )
        {
          System.out.println("entrez l'abscisse du point");
        int x =keyboard.nextInt();
        System.out.println("entrez l'ordonné du point");
        int y =keyboard.nextInt();
        Point monPoint = new Point(x,y);
        tableau_Point.add(monPoint);

        }
        for (int i=0; i<nbr; i++)
        {
          System.out.println(tableau_Point.get(i));
        }
        }

    }