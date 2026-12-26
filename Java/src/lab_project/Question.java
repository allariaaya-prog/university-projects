
package lab_project;

// This class represents a single question
public class Question {

    // Question information
    private String questionText;
    private String[] options;
    private int correctAnswer;

    // Parameterized Constructor
    public Question(String questionText, String[] options, int correctAnswer) {
        this.questionText = questionText;
        this.options = options;
        this.correctAnswer = correctAnswer;
    }

    // Returns the question text
    public String getQuestionText() {
        return questionText;
    }

    // Returns the available answer options
    public String[] getOptions() {
        return options;
    }

    // Checks whether the selected answer is correct
    public boolean checkAnswer(int userAnswer) {
        return userAnswer == correctAnswer;
    }
}
