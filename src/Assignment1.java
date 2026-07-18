import java.util.Scanner;

public class Assignment1 {

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        while (true) {
            System.out.println("1. Even or Odd");
            System.out.println("2. Multiplication Tables");
            System.out.println("3. Prime Numbers in Range");
            System.out.println("4. Guess the Secret Number");
            System.out.println("5. Strong Numbers");
            System.out.println("6. Exit");

            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    evenOdd();
                    break;

                case 2:
                    multiplicationTables();
                    break;

                case 3:
                    primeRange();
                    break;

                case 4:
                    guessNumber();
                    break;

                case 5:
                    strongNumbers();
                    break;

                case 6:
                    System.out.println("Thank You!");
                    return;

                default:
                    System.out.println("Invalid Choice!");
            }
        }
    }

    //Problem 1

    static void evenOdd() {

        System.out.print("Enter N: ");
        int n = sc.nextInt();

        for (int i = 1; i <= n; i++) {
            if (i % 2 == 0)
                System.out.println(i + " is Even");
            else
                System.out.println(i + " is Odd");
        }
    }

    //Problem 2

    static void multiplicationTables() {

        System.out.print("Enter N: ");
        int n = sc.nextInt();

        for (int i = 1; i <= n; i++) {

            System.out.println("\nTable of " + i);

            for (int j = 1; j <= 10; j++) {
                System.out.println(i + " x " + j + " = " + (i * j));
            }
        }
    }

    //Problem 3

    static void primeRange() {

        System.out.print("Enter Start: ");
        int start = sc.nextInt();

        System.out.print("Enter End: ");
        int end = sc.nextInt();

        System.out.println("Prime Numbers:");

        for (int i = start; i <= end; i++) {

            if (i < 2)
                continue;

            boolean isPrime = true;

            for (int j = 2; j <= Math.sqrt(i); j++) {

                if (i % j == 0) {
                    isPrime = false;
                    break;
                }
            }

            if (isPrime)
                System.out.println(i);
        }
    }

    // Problem 4

    static void guessNumber() {

        int secret = 27;
        boolean guessed = false;

        for (int attempt = 1; attempt <= 5; attempt++) {

            System.out.print("Guess the number: ");
            int guess = sc.nextInt();

            if (guess == secret) {
                System.out.println("Congratulations!");
                guessed = true;
                break;
            }
            else if (guess < secret) {
                System.out.println("Too Low");
            }
            else {
                System.out.println("Too High");
            }
        }

        if (!guessed)
            System.out.println("Better Luck Next Time!");
    }

    // Problem 5

    static int factorial(int n) {

        int fact = 1;

        for (int i = 1; i <= n; i++) {
            fact *= i;
        }

        return fact;
    }

    static void strongNumbers() {

        System.out.print("Enter Start: ");
        int start = sc.nextInt();

        System.out.print("Enter End: ");
        int end = sc.nextInt();

        System.out.println("Strong Numbers:");

        for (int num = start; num <= end; num++) {

            int temp = num;
            int sum = 0;

            while (temp > 0) {

                int digit = temp % 10;
                sum += factorial(digit);
                temp /= 10;
            }

            if (sum == num) {
                System.out.println(num);
            }
        }
    }
}
