package ui;
import java.util.Scanner;
/**
 * Thi is my Planeo
 * @author Frank David Reyes Zambrano
*/
public class Planeo{
    Scanner read = new Scanner(System.in);
    /**
     * This is my main
     * @param run Run can execute the elments of code 
    */
    public static void main(String[]args){
        Planeo run = new Planeo();
        run.ui();
    }
    boolean status= false;
    private void ui(){
        while (!status == true){
         System.out.println("-------------------------------------------------");
         System.out.println("1.Registro de curso");   
         System.out.println("2.Asociación de actividades a curso");
         System.out.println("3.Carga de notas:");
         System.out.println("4.Visualización de actividades:");
         System.out.println("5.Consultar el promedio del curso:");
         System.out.println("6.Salir");
         System.out.println("-------------------------------------------------");
         System.out.println("Escribe el numero de la opción que deseas usar");
         int opción = read.nextInt();
         System.out.println("-------------------------------------------------");
         if (opción == 1){

         }
         else if (opción == 2){

         }
         else if (opción == 3){

         }
         else if (opción == 4){

         }
         else if (opción == 5){

         }
         else if (opción == 6){
            status = true;
         }
         else{
         System.out.println("Error numero no incluido en las funcione");
         }
        }
    }
    public void register(){
        String NameCourse = read.nextLine();
        String CodeCourse = read.nextLine();
        String NumberCredits = read.nextLine();
        String Teacher = read.nextLine();

    }

}   