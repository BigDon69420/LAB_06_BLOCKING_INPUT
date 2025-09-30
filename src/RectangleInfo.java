import java.util.Scanner;
public class RectangleInfo {
    public static void main(String[] args) {
        double length = 0;
        double width = 0;
        boolean done = false;
        String trash = "";
        do {
            System.out.println("Enter the length of the rectangle: ");
            Scanner input = new Scanner(System.in);
            if (input.hasNextDouble()) {
                length = input.nextDouble();
                done = true;
            }
            else  {
                trash = input.nextLine();
                System.out.println("Invalid input. " +  trash + " Is not a valid number");
            }
        }while (!done);
        do {
            System.out.println("Enter the width of the rectangle: ");
            Scanner input = new Scanner(System.in);
            if (input.hasNextDouble()) {
                width = input.nextDouble();
                done = true;
            }
            else   {
                trash = input.nextLine();
                System.out.println("Invalid input. " +  trash + " Is not a valid number");
            }
        }while (!done);
        double perimeter = (length * 2) + (width * 2);
        double area = length * width;
        double diagonal = Math.sqrt(length * length + width * width);
        System.out.println("The area of the rectangle is: " + area);
        System.out.println("The diagonal of the rectangle is: " + diagonal);
        System.out.println("The perimeter of the rectangle is: " + perimeter);

    }
}
