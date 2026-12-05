package BuzzFeedQuiz;


/*
 * Brighten Sun Dec 2022
 * This is the class where we create the Quiz and run it. It has the main method.  
 */
import java.util.*;

import Game.GameWriteable;

public class Quiz implements GameWriteable{
        static Scanner sc = new Scanner(System.in);
        Category kyrgios = new Category("Kyrgios",
                                "You have lots of talent and potential, but you don't work hard and all the potential is wasted like Teo.");
        Category djokovic = new Category("Djokovic", "You work really hard and have insane mental toughness. "
                        + "You just went on your winter arc.");
        Category federer = new Category("Federer)",
                        "You are a really chill dude who is really nice, humble, and graceful.");
        Category zverev = new Category("Zverev", "Even though people like you, you are really angry and violent a lot.");
        Question q1 = new Question("You have a test next period but you forgot to study, what do you do?");
        Question q2 = new Question("How much do you do your favorite hobby?");
        Question q3 = new Question("Your partner in a group project isn't doing any work, what do you do?");
        Question q4 = new Question("You just failed a test(the one you forgot to study for). What do you do?");
        Question q5 = new Question("You are playing soccer with your friends, and you score a goal. What do you do?");
        Question q6 = new Question("You are in the middle of the school project, and it is due tomorrow. You haven’t started. What do you do?");
        Question q7 = new Question("You have a project due tomorrow, but your friend invites you to a party. What do you do?");
        Question q8 = new Question("Your friend stole your credit card. What do you do when you see them?");
        Question q9 = new Question("You walk into a starbucks, and a hacker just hacked the public wifi with terminal. What is your favorite color?");
        Question[] qList = { q1, q2  , q3, q4, q5, q6, q7, q8 };
        Category[] cList = { kyrgios, djokovic, federer, zverev };
        ArrayList<Integer> listOfIndices; 
        public void setAnswers () {
                // Create Questions - Teo Q1-6
                
                // Attach Answers to Questions
                q1.possibleAnswers[0] = new Answer("You cheat on the test.", kyrgios);
                q1.possibleAnswers[1] = new Answer("You try your hardest on the test.",djokovic);
                q1.possibleAnswers[2] = new Answer("You meet with your teacher right before and ask your friends to study with you.", federer);
                q1.possibleAnswers[3] = new Answer("You skip school and pretend to be sick.", zverev);

                
                // Attach Answers to Questions
                q2.possibleAnswers[0] = new Answer("You do it when you have time, which is never.", kyrgios);
                q2.possibleAnswers[1] = new Answer("You live and breathe it.",djokovic);
                q2.possibleAnswers[2] = new Answer("You rarely do it but when you do, you're very involved.", federer);
                q2.possibleAnswers[3] = new Answer("You do it often.", zverev);
                // ... more questions here

                
                // Attach Answers to Questions
                q3.possibleAnswers[0] = new Answer("You don’t care.", kyrgios);
                q3.possibleAnswers[1] = new Answer("You do the work yourself.",djokovic);
                q3.possibleAnswers[2] = new Answer("You show your partner how.", federer);
                q3.possibleAnswers[3] = new Answer("You get annoyed at them and tell the teacher.", zverev);
                // ... more questions here
                
                // Attach Answers to Questions
                q4.possibleAnswers[0] = new Answer("You rip up the test and throw it in the garbage.", kyrgios);
                q4.possibleAnswers[1] = new Answer("You meditate and use your willpower to change your grade.",djokovic);
                q4.possibleAnswers[2] = new Answer("You meet hands with the teacher and try to get back some points.", federer);
                q4.possibleAnswers[3] = new Answer("Scream and shout at the teacher, almost escalating into a fight.", zverev);
                
                // Attach Answers to Questions
                q5.possibleAnswers[0] = new Answer("You shrug it off.", kyrgios);
                q5.possibleAnswers[1] = new Answer("You rip off shirt.",djokovic);
                q5.possibleAnswers[2] = new Answer("You look at your friend who gave you the assist, and point to them.", federer);
                q5.possibleAnswers[3] = new Answer("You do a fist pump.", zverev);
                
                // Attach Answers to Questions
                //Create answers 6-9
                q6.possibleAnswers[0] = new Answer("You complain to your teacher.", kyrgios);
                q6.possibleAnswers[1] = new Answer("You sleep and do it in the morning.",djokovic);
                q6.possibleAnswers[2] = new Answer("You tough it out and pull an all nighter.", federer);
                q6.possibleAnswers[3] = new Answer("You submit the empty project.", zverev);
                // Attach Answers to Questions
                q7.possibleAnswers[0] = new Answer("You loooooove parties. You finna party all night.", kyrgios);
                q7.possibleAnswers[1] = new Answer("You would politely decline.",djokovic);
                q7.possibleAnswers[2] = new Answer("You would go but stand in the corner.", federer);
                q7.possibleAnswers[3] = new Answer("You would say absolutely not.", zverev);
                // Attach Answers to Questions
                q8.possibleAnswers[0] = new Answer("You ask them to pay for you because you lost your id, then steal theirs.", kyrgios);
                q8.possibleAnswers[1] = new Answer("You use your mind to take it out of their pocket and float it toward you.",djokovic);
                q8.possibleAnswers[2] = new Answer("You confront them about it and take it back.", federer);
                q8.possibleAnswers[3] = new Answer("You beat them up.", zverev);
                // Attach Answers to Questions
                q9.possibleAnswers[0] = new Answer("You like purple.", kyrgios);
                q9.possibleAnswers[1] = new Answer("You like white.",djokovic);
                q9.possibleAnswers[2] = new Answer("You like green.", federer);
                q9.possibleAnswers[3] = new Answer("You like yellow.", zverev);
        }

        //Brighten
        public static void tiebreaker(ArrayList<Integer> listOfIndices, Question tiebreakerQuestion) {
                System.out.println("You have a tie! Now, we have a tiebreaker question!");
                int j = 0;
                Question newtiebreakerQuestion = new Question(tiebreakerQuestion.label);
                for (int i : listOfIndices) {
                        newtiebreakerQuestion.possibleAnswers[j] = tiebreakerQuestion.possibleAnswers[i];
                        j++;
                }
                Category c = newtiebreakerQuestion.ask(sc, listOfIndices.size());
                System.out.println("If you were a tennis player, you would be " + c.label + ".");
        }

        public static void gameIntro() {
                // requires 1 to keep going
                System.out.println("What male tennis player are you?");
                System.out.println("You get to choose numbers 1-4 for every question. Enter '1' to play!");
                String play = sc.next();
                if (!play.equals("1")) {
                        System.out.println("Unidentifiable input. Please enter '1' to play");
                        gameIntro();
                }
        }

        // returns the index that is the max
        // the tie breaker is the first Category that has the count is the "max" :/ 
        public static ArrayList<Integer> getMostPopularCatIndex(Category[] counts) {
                ArrayList<Integer> listOfIndices = new ArrayList<Integer>();
                int maxCount = 0;
                for (int i = 0; i < counts.length; i++) {
                        if (counts[i].points > maxCount) {
                                maxCount = counts[i].points;
                                listOfIndices = new ArrayList<Integer>();
                                listOfIndices.add(i);
                        } else if (counts[i].points == maxCount) {
                                listOfIndices.add(i);
                        }
                }
                return listOfIndices;
        }
        @Override
        public String getGameName() {
                // TODO Auto-generated method stub
                return "BuzzFeedQuiz";
        }
        @Override
        public void play() {
                setAnswers();
                
                // For each question, ask, read input, store answer. - Teo
                gameIntro();
                for (Question q : qList) {
                        Category c = q.ask(sc, 4);
                        c.points++;
                }
                // Get most common category from the questions asked
                // Return Category
                // these need to be in the same order or the points will be incorrect!
                listOfIndices = getMostPopularCatIndex(cList);
                if (listOfIndices.size() >= 2) {
                        //Brighten - Tiebreaker
                        tiebreaker(listOfIndices, q9);
                } else {

                // Prints results - Teo
                        System.out.println("If you were a tennis player, you would be " + cList[listOfIndices.get(0)].label + ". ");
                        System.out.println(cList[listOfIndices.get(0)].description);
                }
        }

        @Override
        public String getScore() {
                // TODO Auto-generated method stub
                return cList[listOfIndices.get(0)].label;
        }
        @Override
        public boolean isHighScore(String score, String currentHighScore) {
                // TODO Auto-generated method stub
                return true;
        }
        
}
