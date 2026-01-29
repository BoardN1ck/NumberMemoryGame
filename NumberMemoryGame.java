import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

public class NumberMemoryGame {

    public static void main(String[] args) throws InterruptedException {

        Scanner scanner = new Scanner(System.in);
        Random random = new Random();
        ArrayList<Integer> numbers = new ArrayList<>();

        // intro and rules
        System.out.println("Welcome to the Memory Game!");
        Thread.sleep(1000);
        System.out.println("You will be shown 10 random numbers between 0 and 100.");
        Thread.sleep(1000);
        System.out.println("They will disappear after 5 seconds.");
        Thread.sleep(1000);
        System.out.println("You must re-enter the numbers in the same order.");
        Thread.sleep(1000);
        System.out.println("You have 5 attempts total.");
        Thread.sleep(5000);

        // ask user to start the game
        System.out.println("\nWould you like me to give you the 10 numbers? (yes/no)");
        String choice = scanner.nextLine().toLowerCase();

        if (!choice.equals("yes")) {
            System.out.println("Game ended. No reset.");
            scanner.close();
            return;
        }

        // generate the numbers
        for (int i = 0; i < 10; i++) {
            numbers.add(random.nextInt(101)); 
        }

        // display the numbers
        System.out.println("\nMemorize the numbers:");
        for (int num : numbers) {
            System.out.println(num);
        }

        Thread.sleep(5000);

        // clear screen
        for (int i = 0; i < 30; i++) {
            System.out.println();
        }

        int attempts = 0;
        int index = 0;

        // user inputs one number at a time
        while (index < numbers.size()) {
            System.out.print("Enter number " + (index + 1) + ": ");
            int input = scanner.nextInt();

            if (input == numbers.get(index)) {
                System.out.println("Correct!");
                index++;
            } else {
                attempts++;
                System.out.println("Incorrect.");

                if (attempts == 5) {
                    System.out.println("You failed 5 times. Restart the entire guessing game.");
                    scanner.close();
                    return;
                }
            }
        }

        // win condition (only if you won)
        System.out.println("Congratulations, you won the game!");
        scanner.close();
    }
}
