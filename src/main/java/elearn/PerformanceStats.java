package elearn;

public class PerformanceStats {
    private int totalQuestions;
    private int correctAnswers;

    public void record(boolean correct) {
        totalQuestions++;
        if (correct) correctAnswers++;
    }

    public int getTotalQuestions() { return totalQuestions; }
    public int getCorrectAnswers() { return correctAnswers; }

    public double getAccuracy() {
        if (totalQuestions == 0) return 0.0;
        return (correctAnswers * 100.0) / totalQuestions;
    }
}