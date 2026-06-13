import java.util.Scanner;
public class ScannerTools {
   private Scanner scanner= new Scanner(System.in);
   ScannerTools()
   {

   }
int nextInt()
{
   boolean x =true;
   int age = 0;
   while (x )
   {
      try { 
         age = scanner.nextInt();
         x =false;
      } 
      catch (Exception e)
       { System.out.println("saisissez un nombre");
         // TODO: handle exception
      }
   }
return age;
}
/*double nextDouble()
{

}*/
    
}
