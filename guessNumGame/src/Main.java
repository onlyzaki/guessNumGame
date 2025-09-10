import java.util.InputMismatchException;
import java.util.Random;
import java.util.Scanner;
import java.util.HashSet;
import java.util.Set;
public class Main {
    public static void main(String[] args){

        Scanner scanner = new Scanner(System.in);
        Random random = new Random();
        Set<Integer> stop = new HashSet<>();
        Set<Integer> retry = new HashSet<>();

        int guess = 0;
        int attempts = 0;
        int min;
        int max;
        int upperLimit = 9999;
        int mediumLimit = 10;
        int lowerLimit = -9999;
        int randomNum;
        int tenPercent;
        int fortyPercent;
        int range;
        boolean valid = false;
        boolean otherValid = true;

        stop.add(upperLimit + 1);
        retry.add(lowerLimit - 1);

        String onlyNum = "accepts only numbers, try again!";
        do {
            while (true) {
                System.out.print("What's the minimum number: ");
                try {
                    min = scanner.nextInt();
                } catch (InputMismatchException e) {
                    System.out.println(onlyNum);
                    scanner.nextLine();
                    continue;
                }
                if (min < lowerLimit) {
                    System.out.printf("minimum can't go lower than (%d), try again\n", lowerLimit);
                    continue;
                } else if (min > (mediumLimit - 9)) {
                    System.out.printf("minimum can't go higher than (%d), try again\n", (mediumLimit - 9));
                    continue;
                }
                System.out.print("What's the maximum number: ");
                try {
                    max = scanner.nextInt();
                } catch (InputMismatchException e) {
                    System.out.println(onlyNum);
                    scanner.nextLine();
                    continue;
                }

                if (max > upperLimit) {
                    System.out.printf("maximum can't go higher than (%d), try again\n", upperLimit);
                } else if (max < mediumLimit) {
                    System.out.printf("maximum can't go lower than (%d), try again\n", mediumLimit);
                } else {
                    break;
                }
            }

            do {
                randomNum = random.nextInt(min, max + 1);
                range = Math.abs(max - min);
                tenPercent = 10% range ;
                //Maybe in the next update!

                fortyPercent = 40% range;
                do {
                    System.out.print("guess the random number: ");
                    try {
                        guess = scanner.nextInt();
                    } catch (InputMismatchException e) {
                        System.out.println(onlyNum);
                        scanner.nextLine();
                        continue;
                    }

                    if (stop.contains(guess)) {
                        System.out.println("Thank you for playing this game, made by onlyzaki");
                        otherValid = true;
                        valid = true;
                        break;
                    } else if (retry.contains(guess)) {
                        System.out.println("let's try again!");
                        valid = true;
                        otherValid = false;
                        break;
                    }

                    attempts++;

                    if (!(guess <(randomNum - tenPercent)) && !(guess >(randomNum + tenPercent)) && guess < randomNum){
                        System.out.println("you are so close,so go higher!");
                    } else if (!(guess <(randomNum - tenPercent)) && !(guess >(randomNum + tenPercent)) && guess > randomNum) {
                        System.out.println("you are so close,so go lower!");
                    } else if (guess < randomNum) {
                        System.out.println("you are far away, Go higher!");
                    } else if (guess > randomNum) {
                        System.out.println("you are far away, Go lower!");
                    } else {
                        System.out.printf("You've guessed it, it was %d.\n", randomNum);
                        System.out.println("It took you " + attempts + " attempts.");
                        attempts = 0;
                    }
                } while (!(guess == randomNum));
            }while (!valid);
        }while (!otherValid);
        scanner.close();
    }
}