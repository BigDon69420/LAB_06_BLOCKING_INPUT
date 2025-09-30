import java.util.Scanner;
public class FuelCosts {
    public static void main(String[] args) {
        double efficiency = 0;
        double gallons = 0;
        double cost = 0;
        double hundredMiles;
        double fullTank;
        boolean done = false;
        String trash = "";
        do {
            System.out.println("Enter the fuel efficiency in miles per gallon:");
            Scanner input = new Scanner(System.in);
            if (input.hasNextDouble()) {
                efficiency = input.nextDouble();
                done = true;
            }
            else  {
                trash = input.nextLine();
                System.out.println("Invalid input. " +  trash + " Is not a valid number");
            }
        }while (!done);
        do {
            System.out.println("Enter the fuel tank size in gallons:");
            Scanner input = new Scanner(System.in);
            if (input.hasNextDouble()) {
                gallons = input.nextDouble();
                done = true;
            }
            else  {
                trash = input.nextLine();
                System.out.println("Invalid input. " +  trash + " Is not a valid number");
            }
        }while (!done);
        do {
            System.out.println("Enter the cost of fuel for one gallon:");
            Scanner input = new Scanner(System.in);
            if (input.hasNextDouble()) {
                cost = input.nextDouble();
                done = true;
            }
            else  {
                trash = input.nextLine();
                System.out.println("Invalid input. " +  trash + " Is not a valid number");
            }
        }while (!done);
        fullTank = efficiency * gallons;
        hundredMiles = (100 / efficiency) * cost;
        System.out.println("The cost to drive 100 miles is " + hundredMiles);
        System.out.println("The amount of miles you can drive on a full tank is " + fullTank);
    }
}
