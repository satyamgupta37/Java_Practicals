import java.util.Scanner;

public class practical1f {
    public static void main(String[] args) {
        String name,rollNumber;
        double marks1,marks2,marks3,marks4,marks5;

        Scanner sc=new Scanner(System.in);
        System.out.println("Enter name: ");
        name=sc.nextLine();
        System.out.println("Enter roll number: ");
        rollNumber=sc.next();
        System.out.println("Enter marks1: ");
        marks1= sc.nextDouble();
        System.out.println("Enter marks2: ");
        marks2= sc.nextDouble();
        System.out.println("Enter marks3: ");
        marks3= sc.nextDouble();
        System.out.println("Enter marks4: ");
        marks4= sc.nextDouble();
        System.out.println("Enter marks5: ");
        marks5= sc.nextDouble();

        double total=marks1+marks2+marks3+marks4+marks5;
        double percentage= total/5.0;

        System.out.println("Total Marks is:" +total);
        System.out.println("Percentage:" +percentage +"%");
    }
}
