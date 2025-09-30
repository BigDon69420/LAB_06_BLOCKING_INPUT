import java.util.Scanner;
import java.util.Random;
public class HighOrLow {
    public static void main(String[] args) {
        int guess = 0;
        int random;
        boolean done = false;
        String trash = "";
        Random rand = new Random();
        random = rand.nextInt(10) + 1;
        do {
            System.out.print("Enter a number between 1 and 10: ");
            Scanner scan = new Scanner(System.in);
            guess = scan.nextInt();
            if (guess >= 1 && guess <= 10) {
                done = true;
                if (guess > random) {
                    System.out.println("The number was " + random);
                    System.out.println("You were higher than the number.");
                } else if (guess < random) {
                    System.out.println("You were lower than the number.");
                    System.out.println("The number was " + random);
                } else if (guess == random) {
                    System.out.println("You were right on the money!");
                    System.out.println("The number was " + random);
                }
                done = true;
            }else {
                trash = scan.nextLine();
                System.out.println("Invalid input. " +  trash + " Is not a valid number");
            }
        }while(!done);
    }
}
