package twelvedaysofchristmasobjectoriented;


public class Question {
    // Data members
    private String text;
    private String answer;

    // Default constructor
    public Question() {
        this.text = "";
        this.answer = "";
    }

    // Constructor with parameters
    public Question(String text, String answer) {
        this.text = text;
        this.answer = answer;
    }

    // setText method
    public void setText(String text) {
        this.text = text;
    }

    // setAnswer method
    public void setAnswer(String answer) {
        this.answer = answer;
    }

    // getText method
    public String getText() {
        return this.text;
    }

    // getAnswer method
    public String getAnswer() {
        return this.answer;
    }

    // isCorrect method
    public boolean isCorrect(String userGuess) {
        return userGuess.equalsIgnoreCase(this.answer);
    }

    // toString method
    @Override
    public String toString() {
        return "On the " + text + " day of Christmas, my true love gave to me:";
    }
} 

