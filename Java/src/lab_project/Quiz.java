
package lab_project;

import javax.swing.*;

public class Quiz {

    private Question[] questions;
    private int score;

    public Quiz(Question[] questions) {
        this.questions = questions;
        score = 0;
    }

    public void startQuiz() {

        score = 0;

        for (int i = 0; i < questions.length; i++) {

            Question q = questions[i];

            String message = "Question " + (i + 1) + "\n\n";
            message += q.getQuestionText() + "\n\n";

            String[] options = q.getOptions();

            for (int j = 0; j < options.length; j++) {
                message += (j + 1) + ". " + options[j] + "\n";
            }

            JLabel timerLabel = new JLabel("Time: 02:00");
            JTextField answer = new JTextField(5);

            Object[] content = {
                timerLabel,
                message,
                "Your answer (1-" + options.length + "):",
                answer
            };

            JOptionPane optionPane = new JOptionPane(
                content,
                JOptionPane.QUESTION_MESSAGE,
                JOptionPane.OK_CANCEL_OPTION
            );

            JDialog dialog = optionPane.createDialog(
                null,
                "Java Theory Exam"
            );

            int[] time = {120};
            boolean[] timeExpired = {false};

            Timer timer = new Timer(1000, e -> {

                time[0]--;

                int minutes = time[0] / 60;
                int seconds = time[0] % 60;

                timerLabel.setText(
                    String.format("Time: %02d:%02d", minutes, seconds)
                );

                if (time[0] <= 0) {

                    timeExpired[0] = true;

                    e.getSource();

                    ((Timer) e.getSource()).stop();

                    dialog.dispose();
                }
           
            });

            timer.start();
            dialog.setVisible(true);
            timer.stop();

            if (timeExpired[0]) {
                JOptionPane.showMessageDialog(
                    null,
                    "Time is up! Moving to the next question."
                );
                continue;
            }

            if (optionPane.getValue() == null ||
                !optionPane.getValue().equals(JOptionPane.OK_OPTION)) {

                JOptionPane.showMessageDialog(null, "Exam cancelled.");
                return;
            }

            try {

                int userAnswer = Integer.parseInt(
                    answer.getText().trim()
                ) - 1;

                if (userAnswer >= 0 && userAnswer < options.length) {

                    if (q.checkAnswer(userAnswer)) {
                        score += 2;
                    }

                } else {
                    JOptionPane.showMessageDialog(
                        null,
                        "Invalid answer."
                    );
                }

            } catch (NumberFormatException e) {

                JOptionPane.showMessageDialog(
                    null,
                    "Invalid answer."
                );
            }
        }

        int totalMarks = questions.length * 2;

        JOptionPane.showMessageDialog(
            null,
            "Exam completed!\nYour score: " + score + " / " + totalMarks
        );
    }
}
