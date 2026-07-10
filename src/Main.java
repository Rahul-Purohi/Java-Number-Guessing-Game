import java.util.Random;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Random random = new Random();

        int number = random.nextInt(100) + 1;

        int guess;

        int attempts = 0;

        System.out.println("=================================");
        System.out.println("WELCOME TO NUMBER GUESSING GAME");
        System.out.println("Guess Number Between 1 to 100");
        System.out.println("=================================");

        while (true) {

            System.out.print("Enter Your Guess : ");

            guess = sc.nextInt();

            attempts++;

            if (guess < number) {

                System.out.println("Too Low");

            }

            else if (guess > number) {

                System.out.println("Too High");

            }

            else {

                System.out.println("Congratulations!");

                System.out.println("Correct Number = " + number);

                System.out.println("Attempts = " + attempts);

                break;

            }

        }

        sc.close();

    }

}