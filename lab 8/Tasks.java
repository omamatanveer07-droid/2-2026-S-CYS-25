import java.io.FileWriter;
import java.util.Scanner;
import java.io.FileWriter;
import java.io.IOException;
import java.io.File;



public class Main {
    //    public static void main(String[]args){
//        int a = 60*100-10%2+1000/100;
//
//    System.out.pritnln(a);
//
//
//    }
// week 7
    static void main(String[] args) throws IOException {
        Scanner sc = new Scanner(System.in);

        FileWriter f = new FileWriter("Student_results.csv");
        f.write("Student name , Student rollnumber ,CNIC \n");
        System.out.println("Enter the number of students");

        int a = sc.nextInt();
        sc.nextLine();

        for (int i = 1; i <= a; i++) {
            System.out.println("Enter student name: ");


            String name = sc.nextLine();

            System.out.println("Enter the Roll number: ");

            String Roll = sc.nextLine();

            System.out.println("Enter the Obatained_marks: ");

            int Obtained_marks = sc.nextInt();

            System.out.println("Enter the total_marks: ");

            int total_marks = sc.nextInt();

            System.out.println("Enter the percentage: ");
            float percentage = (Obtained_marks / total_marks * 100);

            sc.nextLine();
            if (percentage > 90) {

                System.out.println("A+");
            }

            if (percentage > 80) {
                System.out.println("A-");
            }

            if (percentage > 70) {
                System.out.println("B+");
            }

            if (percentage > 60) {
                System.out.println("B-");

            }


            if (percentage > 50) {
                System.out.println("C+");
            }


            if (percentage > 40) {
                System.out.println("C-");
            }

            if (percentage > 30) {
                System.out.println("D+");
            }
            if (percentage > 20) {


                System.out.println("D-");
            }

            if (percentage > 40) {

                System.out.println("Pass");
            }

            if (percentage < 40) {

                System.out.println("Fail");
            }


            f.write(name + "," + Roll + "," + Obtained_marks + "," + total_marks + "," + percentage + ",");

            File f1 = new File("Student_results.csv");
            Scanner input = new Scanner(f1);
            while (input.hasNextLine()) {
                System.out.println("sc.NextLine()");
            }


            f.close();
            sc.close();

            System.out.println("Data Saved");


        }
    }
}


