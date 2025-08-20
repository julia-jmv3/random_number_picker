import java.util.Scanner;
public class GuessTheNumber {

    public static void main(String[] args){

        //create variable to track number of guesses
        int guesses = 0;

        //create variable for the number to be guessed
        int answer= (int)(Math.random() * 100) +1; //numbers 0-99, the +1 means the range is 1-100

        //output an explanation of the game
        System.out.println("Welcome to Guess the Number. You have 5 guesses to identify the number I'm thinking of.");

        //scanner for answers

        Scanner numberGuess = new Scanner(System.in);

        while(guesses < 5){
            System.out.println("Enter a guess between 1 and 100: ");

            //takes user input and coverts to int
            int guess= Integer.parseInt(numberGuess.nextLine()); //needs a catch for when a user enters something that's not an int

            //checks the number is in the correct range
            if (guess > 100 || guess < 1){
                System.out.println("The number you guessed is not between 1 and 100");
            } else if (guess == answer){
                System.out.println("You guessed it!!! You win!!!");
                guesses = 5;
            } else{
                if (guess> answer){
                    System.out.println("The number you guessed is too high");
                } else{
                    System.out.println("The number you guessed is too low");
                }
                guesses++;
                System.out.println("You have " + (5-guesses) + " guesses left");
            }
        }
        System.out.println("The answer was: " + answer);

    }



}
