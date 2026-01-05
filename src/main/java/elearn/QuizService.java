package elearn;

import java.util.List;
import java.util.Random;

public class QuizService {

    private final QuestionRepository repo;
    private final AdaptiveEngine engine;
    private final Random random = new Random();

    public QuizService(QuestionRepository repo, AdaptiveEngine engine) {
        this.repo = repo;
        this.engine = engine;
    }

    public Question getNextQuestion(String topic) {
        Difficulty diff = engine.getCurrentDifficulty();
        List<Question> list = repo.getQuestions(topic, diff);
        if (list.isEmpty()) return null;
        return list.get(random.nextInt(list.size()));
    }

    public void recordAnswer(Question q, boolean correct, PerformanceStats stats) {
        engine.recordAnswer(correct);
        stats.record(correct);
    }
}