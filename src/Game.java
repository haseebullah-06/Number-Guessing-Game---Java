import java.util.*;

public class Game {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        Random R = new Random();
        int n;

        int originalNumber = R.nextInt(1000) + 1;
        int attempts = 0;

        System.out.println("|---------- Guess the number (1-1000) ----------|");

        do {
            System.out.print("Guess the number (Press 0 to exit) : ");
            n = input.nextInt();

            if (n == 0) {
                System.out.println("Game exited.");
                break;
            }

            attempts++;

            if (n < originalNumber) {
                System.out.println("The number is greater than " + n);
            } 
            else if (n > originalNumber) {
                System.out.println("The number is less than " + n);
            } 
            else {
                System.out.println("Correct Answer.... The number is " + n);
                System.out.println("-----------------------------------------------");
                break;
            }

            
            if (attempts == 10) {
                System.out.println("Game Over! You lost.");
                System.out.println("The original number was: " + originalNumber);
                break;
            }

            System.out.println();

        } while (n != 0);

        input.close();
    }
}
