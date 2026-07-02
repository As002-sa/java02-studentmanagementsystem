import java.util.Scanner;

public class studentmanagementsystem {

    static Scanner input = new Scanner(System.in);

    static String[] studentNames = new String[5];
    static double[] studentGrades = new double[5];
    static int count = 0;

    public static void addStudent() {

        System.out.print("Enter student name: ");
        studentNames[count] = input.nextLine();

        System.out.print("Enter student grade: ");
        studentGrades[count] = input.nextDouble();
        input.nextLine();

        count++;
    }

    public static void displayStudents() {

        System.out.println("\nStudents List:");

        for (int i = 0; i < count; i++) {

            System.out.println("Name: " + studentNames[i]);
            System.out.println("Grade: " + studentGrades[i]);
            System.out.println("---------------------");

        }
    }

    public static void calculateAverage() {

        try {

            double sum = 0;

            for (int i = 0; i < count; i++) {

                sum += studentGrades[i];

            }

            double average = sum / count;

            System.out.println("Average = " + average);

        } catch (ArithmeticException e) {

            System.out.println("No students found.");

        }

    }

    public static void main(String[] args) {

        addStudent();
        addStudent();
        addStudent();

        displayStudents();

        calculateAverage();

    }

}