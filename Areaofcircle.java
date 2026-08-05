package day01;
import java.util.Scanner;
public class Areaofcircle {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
        System.out.print("Enter the radius: ");
        double radius = sc.nextDouble();
        double area = 3.14 * radius * radius;
        System.out.println("Area of Circle = " + area);
        sc.close();
    }
}
