package elearn;

public class AdaptiveEngine {

    private int streakCorrect = 0;
    private int streakWrong = 0;
    private Difficulty currentDifficulty = Difficulty.MEDIUM;

    public Difficulty getCurrentDifficulty() {
        return currentDifficulty;
    }

    public void recordAnswer(boolean correct) {
        if (correct) {
            streakCorrect++;
            streakWrong = 0;
        } else {
            streakWrong++;
            streakCorrect = 0;
        }
        adjustDifficulty();
    }

    private void adjustDifficulty() {
        if (streakCorrect >= 3) {
            if (currentDifficulty == Difficulty.EASY) currentDifficulty = Difficulty.MEDIUM;
            else if (currentDifficulty == Difficulty.MEDIUM) currentDifficulty = Difficulty.HARD;
            streakCorrect = 0;
        }
        // 3 wrong → go easier
        else if (streakWrong >= 3) {
            if (currentDifficulty == Difficulty.HARD) currentDifficulty = Difficulty.MEDIUM;
            else if (currentDifficulty == Difficulty.MEDIUM) currentDifficulty = Difficulty.EASY;
            streakWrong = 0;
        }
    }
}