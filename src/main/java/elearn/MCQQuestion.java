package elearn;

import java.util.List;

public class MCQQuestion extends Question {

    private final List<String> options;
    private final int correctIndex; // 0-based

    public MCQQuestion(int id, String topic, String questionText,
                       List<String> options, int correctIndex,
                       Difficulty difficulty) {
        super(id, topic, questionText, difficulty);
        this.options = options;
        this.correctIndex = correctIndex;
    }

    public List<String> getOptions() {
        return options;
    }

    @Override
    public boolean checkAnswer(String userAnswer) {
        try {
            int idx = Integer.parseInt(userAnswer.trim()) - 1; // user selects 1..4
            return idx == correctIndex;
        } catch (NumberFormatException e) {
            return false;
        }
    }
}