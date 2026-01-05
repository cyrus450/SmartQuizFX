package elearn;

public abstract class Question {
    protected int id;
    protected String topic;
    protected String questionText;
    protected Difficulty difficulty;

    public Question(int id, String topic, String questionText, Difficulty difficulty) {
        this.id = id;
        this.topic = topic;
        this.questionText = questionText;
        this.difficulty = difficulty;
    }

    public String getTopic() { return topic; }
    public String getQuestionText() { return questionText; }
    public Difficulty getDifficulty() { return difficulty; }

    public abstract boolean checkAnswer(String userAnswer);
}
