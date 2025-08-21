
package twelvedaysofchristmasobjectoriented;
import java.util.Scanner;

public class TwelveDaysOfChristmasObjectOriented {

    public static void main(String[] args) {
               
       Question[] questions = setUpQuestions();
         //for (Question question : questions) {
         //runQuiz(questions); 
         //}
       runQuiz(questions); // Here, I am Calling runQuiz with the questions array
       
    }
public static Question[] setUpQuestions() {
        Question[] questions = new Question[12];

        // Set up each question with the appropriate text and answer.
        questions[0] = new Question("first", "A partridge in a pear tree");
        questions[1] = new Question("second", "Two turtle doves");
        questions[2] = new Question("third", "Three French hens");
        questions[3] = new Question("fourth", "Four calling birds");
        questions[4] = new Question("fifth", "Five gold rings");
        questions[5] = new Question("sixth", "Six geese a-laying");
        questions[6] = new Question("seventh", "Seven swans a-swimming");
        questions[7] = new Question("eighth", "Eight maids a-milking");
        questions[8] = new Question("ninth", "Nine ladies dancing");
        questions[9] = new Question("tenth", "Ten lords a-leaping");
        questions[10] = new Question("eleventh", "Eleven pipers piping");
        questions[11] = new Question("twelfth", "Twelve drummers drumming");

        return questions;
    }
    public static void runQuiz(Question[] questions) {
        Scanner input = new Scanner(System.in); // Allow for User Input

        for (Question question : questions) {
            System.out.println(question); // Print out the text using the toString method of Question
            String userGuess;
            boolean isCorrect;

            do {
                System.out.print("Your guess: ");
                userGuess = input.nextLine(); // Get the user's guess
                isCorrect = question.isCorrect(userGuess); // Determine if the guess is correct

                if (isCorrect) {
                    System.out.println("Correct! We move on to the next question.");
                } else {
                    System.out.println("Incorrect, please try again!");
                }
            } while (!isCorrect); // Keep looping until the answer is correct
        }
    }
}


    

 
    
