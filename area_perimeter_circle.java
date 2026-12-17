import java.util.Scanner;

public class area_perimeter_circle {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a radius: ");
        double radius=sc.nextDouble();

        final double pi=3.14159;
        double area=pi*radius*radius;
        double perimeter=2*pi*radius;
        System.out.println("The area of the circle is: " +area);
        System.out.println("The perimeter of the circle is: " +perimeter);
    }
}
