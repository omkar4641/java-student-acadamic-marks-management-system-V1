import java.util.InputMismatchException;
import java.util.Scanner;

public class main {

    public static void main(String[] argv){
        
        FileManager.createFile();
        FileManager.loadStudents();

        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("=========================================================================");
            System.out.println("-------------------|| STUDENT MANAGEMENT SYSTEM ||-----------------------");
            System.out.println("=========================================================================");

            System.out.println();
            System.out.println("---:USER LOGIN:---");
            System.out.println();
            System.out.println("1.Teacher portal");
            System.out.println("2.Student portal");
            System.out.println("3.EXIT");


            while (true) {
                try {
                    System.out.print("Select login portal index:");
                    choice = sc.nextInt();
                    
                    while (choice < 1 || choice > 3) {
                        System.out.println("====|| OOPs!! You made wrong choice ||====");
                        System.out.print("Please make a choice from index 1 to 3:");
                        choice = sc.nextInt();
                    }
                    break;
                } catch (InputMismatchException d) {
                    System.out.println();
                    System.out.println("====|| Wrong index selected ||==== ");
                    System.out.println();
                    System.out.println("---:USER LOGIN:---");
                    System.out.println();
                    System.out.println("1.Teacher portal");
                    System.out.println("2.Student portal");
                    System.out.println("3.EXIT");
                    System.out.println("Enter a Choice index from 1 to 3");
                    sc.nextLine();
                }
            }


            switch (choice) {
                case 1:
                    Teacher.teacher(sc);
                    break;

                case 2:
                    Student.student(sc);
                    break;

                case 3:
                    System.out.println("Thank You!");
                    break;
            }

        } while (choice != 3);
        
        FileManager.saveStudent();

        sc.close();
    }
}