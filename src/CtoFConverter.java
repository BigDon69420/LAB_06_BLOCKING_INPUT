import java.util.Scanner;
public class CtoFConverter {
    public static void main(String[] args) {
        double celsius;
        double farenheit;
        boolean done = false;
        String trash = "";
        do {
            System.out.println("Enter the temperature in Celsius");
            Scanner input = new Scanner(System.in);
            if (input.hasNextDouble()) {
                celsius = input.nextDouble();
                input.nextLine();
                farenheit = celsius * 1.8 + 32;
                done = true;
                System.out.println("The temperature in Fahrenheit is " + farenheit);
            }
            else  {
                trash = input.nextLine();
                System.out.println("Invalid input. " +  trash + " Is not a valid number");
            }
        }while (!done);
    }
}
