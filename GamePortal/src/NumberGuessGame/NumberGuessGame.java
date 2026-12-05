//Brighten Sun

package NumberGuessGame;

import Game.*;
import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

public class NumberGuessGame implements GameWriteable {
    public int rangeVal = 0;
    public boolean playedHuman = false;
    public boolean playedComputer = false;
    Scanner input = new Scanner(System.in);
    ArrayList<Integer> guesses = new ArrayList<Integer>();
    int computerGuessNumber = 1434;
    int getHumanScore () {
        if (guesses.size() != 0) {
            return guesses.size();
        } else {
            return 100000;
        }
    }
    int getComputerScore() {
        return computerGuessNumber;
    }

    void clearGuesses(){
        guesses = new ArrayList<Integer>();
    }
    void playAgain() {
        //timesPlayed++;
        Scanner input1 = new Scanner(System.in);
        System.out.println("Would you like to play the numberguess game? y for yes, n for no, and m for the secret minigame.");
        String newinput = input1.next();
        // options of what game to play
        if (newinput.equals("y")) {
            playNumberGuessGame();
        } else if (newinput.equals("m")) {
            playComputerGuesses();
        } else if (newinput.equals("n")) {
            playedComputer = false;
            playedHuman = false;
            System.out.println("Thank you. See you next time!");
        } else {
            // recursion if message not understood

            System.out.println("I didn't get it.");
            //timesPlayed--;
            ///input.nextLine();
            playAgain();
            
        }
        
    }
    void playNumberGuessGame() {
        playedHuman = true;
        int[] range = getRange();
        Random r = new Random();
        int magicNumber = r.nextInt(range[1]+1 - range[0]) + range[0];
        // gets a random number including range[0] and range[1]
        //System.out.println("The number is " + magicNumber); for debugging
        // runs the function to see number of guesses
        System.out.println("It took you " + guessNumber(magicNumber, range).size() +  " guesses to find the number. Thanks for Playing!");
        //playAgain();
    }

    void playComputerGuesses() {
        playedComputer = true;
        System.out.println("Welcome to the secret minigame");
        System.out.println("Here, I will guess the number");
        Random r = new Random();
        int a = r.nextInt(1000)+1;
        int b = r.nextInt(1000)+1;
        //gets a random range
        System.out.println("Think of a number between " + Math.min(a,b) + " and " + Math.max(a,b) + " inclusive.");
        // sets the range to be valid
        rangeVal = Math.max(a,b) - Math.min(a,b);
        int[] range = {Math.min(a,b), Math.max(a,b)};
        // makes the computer guess
        computerGuesses(range, 0);
    }

    void computerGuesses (int[] range, int numberOfGuesses) {
        // increase number of guesses
        numberOfGuesses++;
        computerGuessNumber = numberOfGuesses;
        int guess = (range[0] + range[1])/2;
        //asks question
        System.out.println("Is the number " + (range[0] + range[1])/2 + "?");
        String higherOrLower = getHorL();
        // user answers if guess is higher lower or correct
        if (higherOrLower.equals("h")) {
            range[0] = guess+1;
            
        } else if (higherOrLower.equals("l")){
            range[1] = guess-1;
        } else {
            System.out.println("Let's go! It took me " + numberOfGuesses + " guesses.");
            //playAgain();
            return;
        }
        if (range[0] > range[1]) {
            // if there is some problem, this will restart the game
            System.out.println("That doesn't make sense. Let's do this again.");
            playComputerGuesses();
            return;
        }
        computerGuesses(range, numberOfGuesses);
    }

    String getHorL () {
        // makes sure this enters h or l
        System.out.println("Enter h for higher, l for lower, and v if I got it.");
        Scanner input = new Scanner(System.in);
        String newInput = input.next();
        // if it is h or l, it returns the value
        if (newInput.equals("h") || newInput.equals("l") || newInput.equals("v")) {
            return newInput;
        } else {
            System.out.println("I didn't understand that.");
            input.nextLine();
            return getHorL();
        }
    }

    int[] getRange() {
        //Get First Number for the range for human guess
        /*System.out.println("Enter the Range. These numbers are increasing and inclusive.");
        System.out.println("Enter the First Number");
        int n1 = nextNumber();
        System.out.println("Thanks for the Number. It is " + n1 + ".");
        //gets second number
        System.out.println("Enter Your Last number");
        int n2 = nextNumber();
        // checks if range is valid
        if (n2 <= n1) {
            System.out.println("Your last number if smaller than or equal to your first number. Stop goofing around. Enter two new numbers.");
            return getRange();
        }
        System.out.println("Okay, I have gotten the range. It is from " + n1 + " to " + n2 + " inclusive.");
        rangeVal = n2-n1;*/
        int[] range = {1, 100};
        //returns the range
        return range;
    }

    int nextNumber() {
        // gets next number if it is an int; otherwise, it restarts the function
        Scanner input = new Scanner(System.in);
        if (!input.hasNextInt()) {
            System.out.println("Stop Fooling Around and Enter a Real Number");
            input.nextLine();
            return nextNumber();

        } else {
            return input.nextInt();
        }
    }

    ArrayList<Integer> guessNumber(int magicNumber, int[] range) {
        Scanner input = new Scanner(System.in);
        //prompts user to guess again
        System.out.println("Please guess a number!");
        int guess = nextNumber();
        if (guesses.contains(guess)) {
            System.out.println("Buddy, you already guessed that, womp womp.");
        }
        guesses.add(guess);
        //evaluates whether the human's guess is correct
        if (guess == magicNumber) {
            System.out.println("You Got the Number! Congratulations!");
            return guesses;
        }
        if (guess > magicNumber) {
            System.out.println("The Number You Guessed is Too Big!");    
        } else if (guess < magicNumber) {
            System.out.println("The Number You Guessed is Too Small!");
        }
        if (guess < range[0] || guess > range[1]) {
            // if the user guesses out of the range, its their problem
            System.out.println("Buddy, you just wasted a guess. Thats not in the boundaries. Womp Womp!");
        }
        //calls the function again to guess again
        //adds to list of guesses
        return guessNumber(magicNumber, range);
    }
    @Override
    public String getGameName() {
        return "NumberGuessGame";
    }
    @Override
    public void play() {
        playAgain();
    }
    @Override
    public String getScore() {
        return this.getHumanScore() + "";
    }
    @Override
    public boolean isHighScore(String score, String currentHighScore) {
        return Integer.valueOf(score) < Integer.valueOf(currentHighScore);
    }
}
