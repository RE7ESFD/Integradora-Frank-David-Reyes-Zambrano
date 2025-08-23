package ui;

import java.time.LocalDate;
import java.util.Scanner;

/**
 * Thi is my Planeo
 *
 * @author Frank David Reyes Zambrano
 */
public class Planeo {

    Scanner read = new Scanner(System.in);

    /**
     * This is my main
     *
     * @param run Run can execute the elments of code
     */
    public static void main(String[] args) {
        Planeo run = new Planeo();
        run.ui();
    }

    /**
     * UI is the interface in which functions are chosen
     *
     * @param status Status is the variable in which the state of the while loop
     * of the ui method is stored
     * @param option It is the variable in which the user's choice is stored
     * With switch we select the case and we move through all the methods
     */
    boolean status = false;

    private void ui() {
        while (!status) {
            System.out.println("-------------------------------------------------");
            System.out.println("1.Course registration");
            System.out.println("2. Association of activities to a course");
            System.out.println("3. Uploading notes");
            System.out.println("4. Viewing activities");
            System.out.println("5. Check the course average");
            System.out.println("6.Exit");
            System.out.println("-------------------------------------------------");
            System.out.println("Enter the number of the option you want to use.");
            int option = read.nextInt();
            System.out.println("-------------------------------------------------");
            switch (option) {
                case 1:
                    this.register();
                case 2:
                    this.activities();
                case 3:
                    this.upload_Notes();
                case 4:
                    this.read_Activities();
                case 5:
                    this.average();
                case 6:
                    status = true;
                    break;
                default:
                    System.out.println("Error number not included in the functions");
            }
        }
    }
    /**
     
     * */
    String codeCourse;
    String nameCourse;
    int numberCredits;
    String teacherAndClassroom;

    public void register() {
        System.out.println("Enter the course code");
        codeCourse = read.nextLine();
        codeCourse = read.nextLine();
        System.out.println("Enter the name of the course");
        nameCourse = read.nextLine();
        System.out.println("Enter the number of course credits");
        numberCredits = read.nextInt();
        System.out.println("Enter the name of the teacher and the class room");
        teacherAndClassroom = read.nextLine();
        teacherAndClassroom = read.nextLine();
        this.ui();

    }

    int numberActivities;
    String[] activiesName;
    LocalDate[] actvitiesdate;
    float[] activiesPercent;

    public void activities() {
        if (codeCourse == null) {
            System.err.println("Error first records the course");

        } else {
            System.out.println("How many activities are you going to register? Remember that there is a maximum of 5.");
            numberActivities = read.nextInt();
            while (numberActivities < 1 || numberActivities > 5) {
                System.err.println("Error number out of range choose a number between 1 and 5");
                numberActivities = read.nextInt();
            }
            activiesName = new String[numberActivities];
            actvitiesdate = new LocalDate[numberActivities];
            activiesPercent = new float[numberActivities];

            for (int i = 0; i < numberActivities; i++) {
                System.out.println("Enter the name of the activity");
                activiesName[i] = read.nextLine();
                activiesName[i] = read.nextLine();
                System.out.println(" ");
                System.out.println("Enter the Day of the activity in Format: YYYY-MM-DD");
                String dateac = read.nextLine();
                actvitiesdate[i] = LocalDate.parse(dateac);
                System.out.println("State the weight of the activity with its respective percentage in format: 0.X");
                activiesPercent[i] = read.nextFloat();
            }
            float sumPercent = 0;
            for (int i = 0; i < numberActivities; i++) {
                sumPercent = sumPercent + activiesPercent[i];
            }
            while (sumPercent != 1) {
                System.err.println("Error the total percentage does not give 100%");
                for (int i = 0; i < numberActivities; i++) {
                    System.out.println("State the weight of the activity with its respective percentage in format: 0.X");
                    activiesPercent[i] = read.nextFloat();
                }
                for (int i = 0; i < 10; i++) {
                    sumPercent = sumPercent + activiesPercent[i];
                }
            }
        }
        this.ui();

    }
    float[] notesActivites;

    public void upload_Notes() {
        if (numberActivities == 0) {
            System.err.println("Error first define the number of course activities");

        } else {
            notesActivites = new float[numberActivities];
            for (int i = 0; i < numberActivities; i++) {
                System.out.println("Enter the grade obtained in the activity " + activiesName[i]);
                notesActivites[i] = read.nextFloat();
                while (notesActivites[i] < 1 || notesActivites[i] > 5) {
                    System.err.println("Error note out of range enter a note between 1 and 5");
                    notesActivites[i] = read.nextFloat();
                }
            }
        }
        this.ui();
    }

    public void read_Activities() {
        if (notesActivites == null) {
            System.out.println("Error first load notes");
            this.ui();

        } else {
            System.out.println("Code course: " + codeCourse + "  Name course " + nameCourse);
            System.out.println("Credits course: " + numberCredits + "  Name teacher and classroom: " + teacherAndClassroom);
            for (int i = 0; i < numberActivities; i++) {
                System.out.println("Activity: " + activiesName[i] + " Date; " + actvitiesdate[i] + " Percent " + activiesPercent[i]);
            }
        }
        this.ui();
    }

    public void average() {
        if (notesActivites == null) {
            System.out.println("Error first load notes");
            this.ui();

        } else {
            float defNote = 0;
            System.out.println("Code course: " + codeCourse + "  Name course " + nameCourse);
            System.out.println("Credits course: " + numberCredits + "  Name teacher and classroom: " + teacherAndClassroom);
            for (int i = 0; i < numberActivities; i++) {
                System.out.println("Activity: " + activiesName[i] + " Note: " + notesActivites[i] + " Date; " + actvitiesdate[i] + " Percent " + activiesPercent[i]);
                defNote = defNote + (notesActivites[i] * activiesPercent[i]);

            }
            System.out.println("Weighted course grade: " + defNote);
        }
        this.ui();
    }
}
