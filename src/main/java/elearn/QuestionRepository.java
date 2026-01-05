package elearn;

import java.util.List;

public interface QuestionRepository {
    List<Question> getQuestions(String topic, Difficulty difficulty);
}