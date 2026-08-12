import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Teacher {

    public static String[] subjects = {
            "Maths",
            "Physics",
            "Chemistry",
            "DSA",
            "English"
    };

    // Temporary Database
    public static ArrayList<Student> manage = new ArrayList<>();

    // ===================== Enter Student =====================

    public static void enterMarks(Scanner sc) throws InputMismatchException {    //throws keyword helps to understand which kind of exception our method() can throws

        int roll;
        String name;
        float[] marks = new float[5];

        while (true) {
            try {
                System.out.print("Enter Roll number:");
                roll = sc.nextInt();

                boolean rollExists = false;

                // Roll Number Validation
                for (int i = 0; i < manage.size(); i++) {
                    if (manage.get(i).rollNo == roll) {
                        rollExists = true;
                    }
                }

                while (rollExists) {

                    System.out.println("====|| Roll.no Already exists ||====");
                    System.out.print("Please Enter New Student(Valid) Roll.no:");

                    roll = sc.nextInt();

                    rollExists = false;

                    for (int i = 0; i < manage.size(); i++) {
                        if (manage.get(i).rollNo == roll) {
                            rollExists = true;
                        }
                    }
                }

                if (rollExists == false) {
                    break; // IMP for breaking while(true) loop.
                }
            } catch (InputMismatchException e) {
                System.out.println();
                System.out.println("====|| Invalid RollNo ||====");
                System.out.println();
                System.out.println("Enter valid RollNo below:");
                sc.nextLine();
            }
        }

        sc.nextLine();

        System.out.print("Enter name of Student:");
        name = sc.nextLine();

        System.out.println();

        for (int i = 0; i < 5; i++) {
            while (true) {
                try {
                    System.out.print("Enter marks of " + subjects[i] + ":");
                    marks[i] = sc.nextFloat();

                    while (marks[i] < 0 || marks[i] > 100) {

                        System.out.println("====|| Marks cannot be below 0 or above 100 ||====");
                        System.out.print("Please enter valid marks:");

                        marks[i] = sc.nextFloat();
                    }
                    break;
                } catch (InputMismatchException e) {
                    System.out.println();
                    System.out.println("====|| Marks can't be alphabetical Characters ||====");
                    System.out.println();
                    System.out.println("Enter Valid marks Below");
                    sc.nextLine();
                }
            }
        }
        float avg = Avg(marks);
        Student s = new Student(roll, name, marks, avg);

        manage.add(s);

        System.out.println("\nStudent Added Successfully.");
    }

    // ===================== Update Marks =====================

    public static void updateStudentMarks(Scanner sc) {
        int roll;
        int index;

        while (true) {
            try {
                System.out.print("Enter Roll number of student to update marks:");
                roll = sc.nextInt();

                index = -1;

                for (int i = 0; i < manage.size(); i++) {
                    if (manage.get(i).rollNo == roll) {
                        index = i;
                        break;
                    }
                }

                while (index < 0) {
                    index = -1;
                    System.out.println("====|| Student doesn't exist ||====");
                    System.out.print("Enter valid Roll Number:");
                    roll = sc.nextInt();

                    for (int i = 0; i < manage.size(); i++) {
                        if (manage.get(i).rollNo == roll) {
                            index = i;
                            break;
                        }
                    }
                }
                break;
            } catch (InputMismatchException w) {
                System.out.println();
                System.out.println("====||RollNo can't be alphanumeric Character ||====");
                System.out.println();
                sc.nextLine();
            }
        }

        // Menu of subject code//
        System.out.println("========================");
        System.out.println("Subjects with Codes");
        System.out.println("========================");
        int subcode;

        for (int i = 0; i < subjects.length; i++) {
            System.out.println(subjects[i] + " : " + (i + 1));
        }

        while (true) {
            try {
                System.out.print("Enter Subject Code:");

                subcode = sc.nextInt() - 1;

                while (subcode < 0 || subcode >= subjects.length) {
                    System.out.println("Invalid Subject Code");
                    System.out.print("Enter Valid Subject Code:");
                    subcode = sc.nextInt() - 1;
                }
                break;
            } catch (Exception v) {
                System.out.println();
                System.out.println("====|| Oops!! You Entered Wrong Subject Code ||====");
                System.out.println();
                System.out.println("Enter Valid Subject Code Below");
                sc.nextLine();
            }
        }

        System.out.println("Current Marks : " + manage.get(index).marks[subcode]);
        float newMarks;
        while (true) {
            try {
                System.out.print("Enter New Marks:");
                newMarks = sc.nextFloat();

                while (newMarks < 0 || newMarks > 100) {
                    System.out.println("====|| Marks cannot be below 0 or above 100 ||====");
                    System.out.print("Enter Valid Marks:");
                    newMarks = sc.nextFloat();
                }
                break;
            } catch (InputMismatchException w) {
                System.out.println();
                System.out.println("====|| Marks can't be special or alphabetic Characters ||====");
                System.out.println();
                System.out.println("Enter Marks from 0 to 100 Below");
                sc.nextLine();
            }
        }

        manage.get(index).marks[subcode] = newMarks;

        System.out.println("Marks Updated Successfully.");
    }

    // ===================== Display Students =====================

    public static void displayAllStudents() {

        System.out
                .println("===========================================================================================");
        System.out
                .println("--------------------------------- All Students Details ------------------------------------");
        System.out
                .println("===========================================================================================");

        System.out.printf("%-10s%-20s", "RollNo", "Name");

        for (int i = 0; i < subjects.length; i++) {
            System.out.printf("%-12s", subjects[i]);
        }
        System.out.print("Average");
        System.out.println();

        System.out.println();

        for (int i = 0; i < manage.size(); i++) {
            Student s = manage.get(i);

            System.out.printf("%-10d%-20s", s.rollNo, s.name);
            for (int j = 0; j < s.marks.length; j++) {

                System.out.printf("%-12.1f", s.marks[j]);
            }
            System.out.print(Avg(s.marks) + "%");
            System.out.println();
        }
    }

    // ======================average of marks===================//
    public static float Avg(float[] marks) {
        float sum = 0;
        float average = 0;

        for (int j = 0; j < 5; j++) {
            sum += marks[j];
        }
        return average = sum / 5;
    }

    // ====================Topper=====================//
    public static void topper() {
        float Top = 0;
        int index = -1;

        try {
            for (int i = 0; i < manage.size(); i++) {
                Student s = manage.get(i);
                if (s.avg > Top) {
                    Top = s.avg;
                    index = i;
                }
            }
            System.out.println("===========================================");
            System.out.println("Topper of the class:" + manage.get(index).name);
            System.out.println("Roll Number:" + manage.get(index).rollNo);
            System.out.println("Average marks: " + Top);
            System.out.println("===========================================");
        } catch (IndexOutOfBoundsException a) {
            System.out.println();
            System.out.println("==== !! All students Failed !! ====");
            System.out.println();
        }

    }

    // ===================== Teacher Menu =====================

    public static void teacher(Scanner sc) {

        char choice;

        do {

            System.out.println("==================================");
            System.out.println("---:Welcome to Teachers Portal:---");
            System.out.println("==================================");

            System.out.println("1.Enter Student");
            System.out.println("2.Update Marks");
            System.out.println("3.Display Students");
            System.out.println("4.Display Topper");
            System.out.println("5.Back");
            int op;
            while (true) {
                try {
                    System.out.print("Enter Choice:");
                    op = sc.nextInt();

                    while (op < 1 || op > 5) {

                        System.out.println("Invalid Choice");

                        System.out.print("Enter Choice from 1 to 5 Again:");

                        op = sc.nextInt();
                    }
                    break;

                } catch (InputMismatchException a) {
                    System.out.println();
                    System.out.println("====|| Wrong Choice ||====");
                    System.out.println();
                    System.out.println("Enter valid choice ranging from (1 to 5)");
                    sc.nextLine();
                }
            }

            switch (op) {

                case 1:
                    enterMarks(sc);
                    break;

                case 2:
                    updateStudentMarks(sc);
                    break;

                case 3:
                    displayAllStudents();
                    break;

                case 4:
                    topper();
                    break;

                case 5:
                    return;
            }
            System.out.print("\nContinue Teacher Portal (Y/N): ");
            choice = sc.next().charAt(0);
        } while (choice == 'y' || choice == 'Y');
    }
}