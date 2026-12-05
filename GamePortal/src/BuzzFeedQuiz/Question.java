package BuzzFeedQuiz;

/* Irene Feng 10/12/2022
A question class with Answers.
*/ 
import java.util.*;

public class Question {
    // Fields
    String label;
    Answer[] possibleAnswers = new Answer[4];

    Question(String label) {
        this.label = label;
    }

    // ask a question, and return the category that corresponds to the answer
    Category ask(Scanner sc, int howMany) {
        System.out.println(this.label);

        ArrayList<String> possibleVal = new ArrayList<String>();
        // prints out all the answer choices
        for (int i = 0; i < howMany; i++) {
            String choice = Integer.toString(i + 1);
            System.out.println("[" + choice + "]:" + this.possibleAnswers[i].label);
            //Brighten and Teo
            possibleVal.add(String.valueOf(i+1));
        }
        int ans = scNextAnswer(sc, possibleVal);
        return possibleAnswers[ans - 1].cat;
    }

    int scNextAnswer(Scanner sc, ArrayList<String> listofpossibleanswers) {
        sc.nextLine();
        //Error checking brighten/Teo
        String newAnswer = sc.next();
        if (listofpossibleanswers.contains(newAnswer)) {
            return Integer.parseInt(newAnswer);
        } else {
            System.out.println("Input not identifiable, please try again");
            return scNextAnswer(sc, listofpossibleanswers);
        }
    }

}
