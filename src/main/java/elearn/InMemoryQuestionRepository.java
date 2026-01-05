package elearn;

import java.util.*;

public class InMemoryQuestionRepository implements QuestionRepository {

    private final Map<String, Map<Difficulty, List<Question>>> bank = new HashMap<>();

    public InMemoryQuestionRepository() {
        seedData();
    }

    private void addQuestion(Question q) {
        bank
            .computeIfAbsent(q.getTopic(), t -> new HashMap<>())
            .computeIfAbsent(q.getDifficulty(), d -> new ArrayList<>())
            .add(q);
    }

        private void seedData() {
        // ---------- BASICS QUESTIONS ----------
        // EASY
        addQuestion(new MCQQuestion(
                1,
                "Basics",
                "Which keyword is used for inheritance in Java?",
                List.of("implements", "extends", "inherits", "super"),
                1,
                Difficulty.EASY
        ));

        addQuestion(new MCQQuestion(
                2,
                "Basics",
                "Which symbol is used to end a Java statement?",
                List.of(":", ";", ".", ","),
                1,
                Difficulty.EASY
        ));

        // MEDIUM
        addQuestion(new MCQQuestion(
                3,
                "Basics",
                "Which of these is NOT a primitive type in Java?",
                List.of("int", "boolean", "String", "double"),
                2,
                Difficulty.MEDIUM
        ));

        addQuestion(new MCQQuestion(
                4,
                "Basics",
                "What is the default value of an int instance variable?",
                List.of("0", "null", "undefined", "1"),
                0,
                Difficulty.MEDIUM
        ));

        // HARD
        addQuestion(new MCQQuestion(
                5,
                "Basics",
                "Which of these will correctly declare an array of 10 integers?",
                List.of("int[10] a;", "int a[] = new int[10];",
                        "int a = new int[10];", "array<int> a = 10;"),
                1,
                Difficulty.HARD
        ));

        // ---------- OOP QUESTIONS ----------
        // MEDIUM
        addQuestion(new MCQQuestion(
                6,
                "OOP",
                "Which OOP concept allows many forms of the same method?",
                List.of("Encapsulation", "Inheritance", "Polymorphism", "Abstraction"),
                2,
                Difficulty.MEDIUM
        ));

        addQuestion(new MCQQuestion(
                7,
                "OOP",
                "Which keyword is used to prevent method overriding?",
                List.of("static", "final", "abstract", "private"),
                1,
                Difficulty.MEDIUM
        ));

        // HARD
        addQuestion(new MCQQuestion(
                8,
                "OOP",
                "Which option best describes Encapsulation?",
                List.of(
                        "Hiding internal details and exposing only necessary parts",
                        "Creating many subclasses",
                        "Overloading constructors",
                        "Using only interfaces"
                ),
                0,
                Difficulty.HARD
        ));

        addQuestion(new MCQQuestion(
                9,
                "OOP",
                "In Java, which relationship is represented by 'extends'?",
                List.of(
                        "has-a relationship",
                        "is-a relationship",
                        "uses-a relationship",
                        "knows-a relationship"
                ),
                1,
                Difficulty.HARD
        ));
        // ---------- COLLECTIONS ----------
addQuestion(new MCQQuestion(
        20,
        "Collections",
        "Which interface is the root of the Java Collections Framework?",
        List.of("Collection", "Collections", "List", "Iterable"),
        3,
        Difficulty.EASY
));

addQuestion(new MCQQuestion(
        21,
        "Collections",
        "Which collection does NOT allow duplicates?",
        List.of("ArrayList", "LinkedList", "HashSet", "Vector"),
        2,
        Difficulty.MEDIUM
));

addQuestion(new MCQQuestion(
        22,
        "Collections",
        "Which Map implementation maintains insertion order?",
        List.of("HashMap", "TreeMap", "Hashtable", "LinkedHashMap"),
        3,
        Difficulty.HARD
));
// ---------- EXCEPTIONS ----------
addQuestion(new MCQQuestion(
        30,
        "Exceptions",
        "Which keyword is used to manually throw an exception?",
        List.of("throws", "throw", "catch", "final"),
        1,
        Difficulty.EASY
));

addQuestion(new MCQQuestion(
        31,
        "Exceptions",
        "Which exception is unchecked?",
        List.of("IOException", "SQLException", "NullPointerException", "FileNotFoundException"),
        2,
        Difficulty.MEDIUM
));

addQuestion(new MCQQuestion(
        32,
        "Exceptions",
        "Which block always executes regardless of exceptions?",
        List.of("try", "catch", "finally", "throw"),
        2,
        Difficulty.HARD
));
// ---------- THREADS ----------
addQuestion(new MCQQuestion(
        40,
        "Threads",
        "Which method starts a thread execution?",
        List.of("run()", "start()", "execute()", "init()"),
        1,
        Difficulty.EASY
));

addQuestion(new MCQQuestion(
        41,
        "Threads",
        "Which interface must a class implement to create a thread?",
        List.of("Runnable", "Callable", "Threadable", "Executor"),
        0,
        Difficulty.MEDIUM
));

addQuestion(new MCQQuestion(
        42,
        "Threads",
        "Which method makes a thread wait until another completes?",
        List.of("wait()", "sleep()", "notify()", "join()"),
        3,
        Difficulty.HARD
));
    }
    @Override
    public List<Question> getQuestions(String topic, Difficulty difficulty) {
        return bank
                .getOrDefault(topic, Collections.emptyMap())
                .getOrDefault(difficulty, Collections.emptyList());
    }
}