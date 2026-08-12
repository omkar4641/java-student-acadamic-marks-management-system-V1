import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Student {

    int rollNo;
    String name;
    float[] marks;
    float avg;

    public static String[] subjects = {
            "Maths",
            "Physics",
            "Chemistry",
            "DSA",
            "English"
    };

    public Student(int rollNo, String name, float[] marks, float avg) {
        this.rollNo = rollNo;
        this.name = name;
        this.marks = marks;
        this.avg = avg;
    }

    // ==================View Result================//
    public static void viewResult(Scanner sc) {
        int roll;
        int index;

        while (true) {
            try {
                System.out.print("Enter your RollNo:");
                roll = sc.nextInt();
                index = -1;
                for (int i = 0; i < Teacher.manage.size(); i++) {
                    if (Teacher.manage.get(i).rollNo == roll) {
                        index = i;
                    }
                }

                while (index < 0) {
                    index = -1;
                    System.out.println("====|| Oops!! you entered Wrong Roll.No ||====");
                    System.out.print("Enter Valid Roll.No:");
                    roll = sc.nextInt();

                    for (int i = 0; i < Teacher.manage.size(); i++) {
                        if (Teacher.manage.get(i).rollNo == roll) {
                            index = i;
                        }
                    }
                }
                break;
            } catch (InputMismatchException a) {
                System.out.println();
                System.out.println("====|| Records Not Found ||====");
                System.out.println();
                System.out.println("Enter valid RollNo below:");
                sc.nextLine();
            }
        }

        System.out.printf("%-10s%-20s", "Roll No", "Name");

        for (int i = 0; i < subjects.length; i++) {
            System.out.printf("%-12s", subjects[i]);
        }

        System.out.printf("%-10s%n", "Average");

        // Student Record
        System.out.printf("%-10d%-20s", Teacher.manage.get(index).rollNo, Teacher.manage.get(index).name);

        for (int j = 0; j < 5; j++) {
            System.out.printf("%-12.1f", Teacher.manage.get(index).marks[j]);
        }
        
        try {
            System.out.printf("%-10.2f%%n", Teacher.Avg(Teacher.manage.get(index).marks));
            System.out.println();
        } catch (ArithmeticException z) {
            System.out.println("Fail");
        }
    }

    public static void student(Scanner sc) {
        char z;
        do {
            System.out.println("==================================");
            System.out.println("---:Welcome to Student Portal:----");
            System.out.println("==================================");

            System.out.println("1.View Result");
            System.out.println("2.View Attendance");
            System.out.println();
            int a;

            while (true) {
                try {
                    System.out.print("Enter Your Choice:");
                    a = sc.nextInt();
                    while (a < 0 || a > 2) {
                        System.out.println("You enter Wrong choixe:");
                        System.out.print("Please Enter Valid Choice This Time:");
                        a = sc.nextInt();
                    }
                    break;
                } catch (InputMismatchException n) {
                    System.out.println();
                    System.out.println("====|| Invalid Choice ||====");
                    System.out.println();
                    System.out.println("Enter valid Choice below");
                    sc.nextLine();
                }
            }

            switch (a) {
                case 1:
                    viewResult(sc);
                    break;

                case 2:
                    System.out.println("============|| Addendance Feature is comming sooon!! ||============");
                    break;
            }
            System.out.println("Do you want to continue with Student portal(Y/N)");
            z = sc.next().charAt(0);
        } while (z == 'y' || z == 'Y');

    }
}
