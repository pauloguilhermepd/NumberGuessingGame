
import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Random randomNumber = new Random();
        Scanner read = new Scanner(System.in);

        String playing = "Y";
        int dificulty;
        int playerChances = 0;
        int correctNumber;
        int playerNumber;
        int attempts = 0;
        
        while (playing.equals("Y")) { 
                
            
            System.out.println("Welcome to the Number Guessing Game!");
            System.out.println("I'm thinking of a number between 1 and 100.");
            System.out.println("You have 5 chances to guess the correct number.");
            
            System.out.println("Please select the difficulty level:");
            System.out.println("1. Easy (10 chances)");
            System.out.println("2. Medium (5 chances)");
            System.out.println("3. Hard (3 chances)");

            System.out.print("Enter your choice: ");
            dificulty = read.nextInt();

            switch (dificulty) {
                case 1:
                        playerChances = 10;
                        System.out.println("Great! You have selected the Easy difficulty level.");
                    break;
                case 2:
                        playerChances = 5;
                        System.out.println("Great! You have selected the Medium difficulty level.");
                    break;
                case 3:
                        playerChances = 3;
                        System.out.println("Great! You have selected the Hard difficulty level.");
                    break;
            }

            System.out.println("Let's start the game!");

            correctNumber = randomNumber.nextInt(101);

            while (playerChances > 0) { 
                attempts++;
                System.out.print("Enter your guess: ");
                playerNumber = read.nextInt();
                if(playerNumber == correctNumber){
                    System.out.println("Congratulations! You guessed the correct number in " + attempts + " attempts.");
                    break;
                } else {
                    playerChances--;
                    if(correctNumber > playerNumber){
                        System.out.println("Incorrect! The number is greater than " + playerNumber + ".");
                    } else {
                        System.out.println("Incorrect! The number is less than " + playerNumber + ".");
                    }
                }
            }
            
            if(playerChances == 0){System.out.println("Unfortunately you cannot guessed the number.");}
            System.out.println("Do you want to continue playing(y/n)?");
            playing = read.next().toUpperCase();
        }
    }
}