//Brighten Sun, imports
package NumberGuessGame;

import java.util.*;
import java.io.*;

public class App {
    public static void main(String[] args) throws Exception {
        System.out.println("Hi! What is your name?");
        Scanner input = new Scanner(System.in);
        String name = input.next();
        Scanner highScores = new Scanner(new File("src/highscorelist.txt"));
        int n = highScores.nextInt();
        HashMap<String, Integer> scoresAllTime = new HashMap<String, Integer>();
        for (int i = 0; i < n; i++) {
            //System.out.println(highScores.next());
            scoresAllTime.put(highScores.next(), highScores.nextInt());
        }
        int highScoreHuman = Integer.MAX_VALUE;
        int highScoreRobot = Integer.MAX_VALUE;
        int highScoreRangeVal = 0;
        int highScoreRangeValRobot = 0;
        NumberGuessGame newGame = new NumberGuessGame();
        for (int i = 1; i < 4; i++){
            newGame.playAgain();
            if (newGame.playedHuman) {
                if (newGame.getHumanScore() < highScoreHuman){
                    highScoreRangeVal = newGame.rangeVal;
                } else if (newGame.getHumanScore() == highScoreHuman) {
                    highScoreRangeVal = Math.max(highScoreRangeVal, newGame.rangeVal);
                }
                highScoreHuman = Math.min(highScoreHuman, newGame.getHumanScore());
                newGame.playedHuman = false;
            } else if (newGame.playedComputer) {
                if (newGame.getComputerScore() < highScoreRobot){
                    highScoreRangeValRobot = newGame.rangeVal;
                } else if (newGame.getComputerScore() == highScoreRobot) {
                    highScoreRangeValRobot = Math.max(highScoreRangeValRobot, newGame.rangeVal);
                }
                highScoreRobot = Math.min(highScoreRobot, newGame.getComputerScore());
                newGame.playedHuman = false;
            }
            newGame.clearGuesses();
            newGame.rangeVal = 0;
        }
        if (highScoreHuman != Integer.MAX_VALUE) {
            System.out.println("The best score this run for you was " + highScoreHuman + " with range " + highScoreRangeVal + ".");
        }
        if (highScoreRobot != Integer.MAX_VALUE) {
            System.out.println("The best score for the computer this run was " + highScoreRobot + " with range " + highScoreRangeValRobot + ".");
        }
        //playAgain(0); // runs the core function
        if (scoresAllTime.containsKey(name+":"+highScoreRangeVal)) {
            scoresAllTime.put(name + ":" + highScoreRangeVal, Math.min(scoresAllTime.get(name+":"+highScoreRangeVal), highScoreHuman));
        } else if (highScoreHuman != Integer.MAX_VALUE) {
            scoresAllTime.put(name+":"+highScoreRangeVal, highScoreHuman);
        }
        if (scoresAllTime.containsKey(":"+highScoreRangeValRobot)) {
            scoresAllTime.put(":" + highScoreRangeValRobot, Math.min(scoresAllTime.get(":"+highScoreRangeValRobot), highScoreRobot));
        } else if (highScoreRobot != Integer.MAX_VALUE) {
            scoresAllTime.put(":"+highScoreRangeValRobot, highScoreRobot);
        }
        

        input.close();
        highScores.close();
        PrintWriter output = new PrintWriter(new File("src/highscorelist.txt"));
        output.flush();
        output.println(scoresAllTime.size());
        for (String i: scoresAllTime.keySet()) {
            output.print(i + " ");
            output.println(scoresAllTime.get(i));
        }
        output.close();

        System.out.println("These are the all times scores.");
        for (String i: scoresAllTime.keySet()) {
            String [] temp = i.split(":");
            if (!temp[0].equals("")) {
                System.out.println(temp[0] + " got a score of " + scoresAllTime.get(i) + " when guessing with range " +  temp[1]);
            } else {
                System.out.println("The computer got a score of " + scoresAllTime.get(i) + " when guessing with range " + temp[1]);
            }
            
        }
        System.out.println("This is it printed in CSV format.");
        System.out.println("nameOfKey, nameOfVal");
        for (String i: scoresAllTime.keySet()) {
            System.out.println(i + ", " + scoresAllTime.get(i));
        }

    }
    
}

//Brighten

