package ui;
import java.time.LocalDate;
import java.util.Scanner;
/**
 * Thi is my Planeo
 * @author Frank David Reyes Zambrano
*/
public class Planeo{
    Scanner read = new Scanner(System.in);
    LocalDate date = LocalDate.now();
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
            this.register();
         }
         else if (opción == 2){
            this.activities();

         }
         else if (opción == 3){
            this.uploadNotes();

         }
         else if (opción == 4){
            this.readActivities();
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
    String CodeCourse;
    String NameCourse ;
    int NumberCredits;
    String TeacherAndClassroom;
    public void register(){
        System.out.println("Enter the course code");
        CodeCourse = read.nextLine();
        CodeCourse = read.nextLine();
        System.out.println("Enter the name of the course");
        NameCourse = read.nextLine();
        System.out.println("Enter the number of course credits");
        NumberCredits = read.nextInt();
        System.out.println("Enter the name of the teacher and the class room");
        TeacherAndClassroom = read.nextLine();
        TeacherAndClassroom = read.nextLine();
        this.ui();

    }

    int numberActivities;
    String[] ActiviesName;
    LocalDate[] Actvitiesdate;
    float[] ActiviesPercent;

    public void activities(){
        if (CodeCourse == null){
            System.err.println("Error first records the course");

        }else{
            System.out.println("How many activities are you going to register? Remember that there is a maximum of 5.");
        numberActivities = read.nextInt();
        while (numberActivities < 1 || numberActivities > 5){
            System.err.println("Error number out of range choose a number between 1 and 5");
            numberActivities = read.nextInt();
        }
    ActiviesName = new String[numberActivities]; 
    Actvitiesdate = new LocalDate[numberActivities];
    ActiviesPercent = new float[numberActivities];

        for (int i = 0; i < numberActivities; i++) {
            System.out.println("Enter the name of the activity");
            ActiviesName[i] = read.nextLine();
            ActiviesName[i] = read.nextLine();
            System.out.println(" ");
            System.out.println("Enter the Day of the activity in Format: YYYY-MM-DD");
            String date = read.nextLine();
            Actvitiesdate[i] = LocalDate.parse(date);
            System.out.println("State the weight of the activity with its respective percentage in format: 0.X");
            ActiviesPercent[i] = read.nextFloat();
        }
        float sumPercent = 0;
        for (int i = 0; i < 10; i++) {
            sumPercent = sumPercent +ActiviesPercent[i];
        }
        while ( sumPercent != 1){
            System.err.println("Error the total percentage does not give 100%");
            for (int i = 0; i < numberActivities; i++) {
                System.out.println("State the weight of the activity with its respective percentage in format: 0.X");
                ActiviesPercent[i] = read.nextFloat();
            }
            for (int i = 0; i < 10; i++) {
            sumPercent = sumPercent +ActiviesPercent[i];
            }
        }
        }
        this.ui();

    }
    float[] NotesActivites;
    public void uploadNotes(){
        if (numberActivities == 0){
            System.err.println("Error first define the number of course activities");

        }
        else{
            NotesActivites = new float[numberActivities]; 
            for(int i = 0; i <numberActivities; i++){
                System.out.println("Enter the grade obtained in the activity " + ActiviesName[i]);
                NotesActivites[i] = read.nextFloat();
                while (NotesActivites[i]< 1 || NotesActivites[i] > 5) {
                    System.err.println("Error note out of range enter a note between 1 and 5");
                    NotesActivites[i] = read.nextFloat();
                }
            }
        }
        this.ui();
    }
    public void readActivities(){
        if (NotesActivites == null){
            System.out.println("Error first load notes");
            this.ui();

        }else{
            System.out.println("Code course: "+CodeCourse+ "  Name course "+ NameCourse);
            System.out.println("Credits course: "+NumberCredits+"  Name teacher and classroom: "+TeacherAndClassroom);
            for (int i = 0; i<numberActivities;i++){
                System.out.println("Activity: "+ActiviesName[i]+" Note: "+NotesActivites[i]+" Date; "+Actvitiesdate+ " Percent "+ ActiviesPercent);
            }
        }
    }
}   