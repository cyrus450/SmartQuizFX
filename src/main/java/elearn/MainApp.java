package elearn;

import javafx.application.Application;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.geometry.*;

import javafx.animation.ScaleTransition;
import javafx.animation.Animation;
import javafx.util.Duration;

public class MainApp extends Application {
    private Student student;
    private PerformanceStats stats;
    private QuizService quizService;
    private String topic = "Basics";

    private Label labelWelcome;
    private Label labelDifficulty;
    private Label labelQuestion;
    private RadioButton[] optionButtons;
    private ToggleGroup optionsGroup;

    private Question currentQuestion;
    private int questionsAsked = 0;
    private static final int MAX_QUESTIONS = 5;

    private Stage primaryStage;

    @Override
    public void start(Stage stage) {
        this.primaryStage = stage;

        // Initialize core services
        QuestionRepository repo = new InMemoryQuestionRepository();
        AdaptiveEngine engine = new AdaptiveEngine();
        this.quizService = new QuizService(repo, engine);

        Scene startScene = buildStartScene();
        stage.setTitle("SMARTQUIZ – Adaptive Java Quiz");
        stage.setScene(startScene);
        stage.show();
    }

    // START SCREEN 
    private Scene buildStartScene() {

        // SMARTQUIZ LOGO 
        Label logo = new Label("SMARTQUIZ");
        logo.setStyle(
                "-fx-font-size: 48px;" +
                "-fx-font-weight: bold;" +
                "-fx-text-fill: linear-gradient(to right, #00d4ff, #a020f0);" +
                "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.7), 15, 0, 0, 4);" +
                "-fx-padding: 10px;"
        );

        // Pulse / zoom animation
        ScaleTransition scale = new ScaleTransition(Duration.seconds(1.8), logo);
        scale.setFromX(1.0);
        scale.setFromY(1.0);
        scale.setToX(1.08);
        scale.setToY(1.08);
        scale.setCycleCount(Animation.INDEFINITE);
        scale.setAutoReverse(true);
        scale.play();

        // Input controls
        Label nameLabel = new Label("Enter your name:");
        TextField nameField = new TextField();
        nameField.setPromptText("Enter your name");
        nameField.setPrefWidth(300);
        nameField.setMaxWidth(300);   // <--- This keeps it short

        Label topicLabel = new Label("Select topic:");
        ComboBox<String> topicBox = new ComboBox<>();
        topicBox.getItems().addAll(
                "Basics",
                "OOP",
                "Collections",
                "Exceptions",
                "Threads"
        );
        topicBox.getSelectionModel().selectFirst();

        Button startButton = new Button("Start Quiz");
        Label infoLabel = new Label("Adaptive quiz — difficulty changes based on your answers.");

        //  Start button action 
        startButton.setOnAction(e -> {
            String name = nameField.getText().trim();
            if (name.isEmpty()) {
                name = "Student";
            }

            this.student = new Student(name);
            this.stats = new PerformanceStats();
            this.topic = topicBox.getValue();
            this.questionsAsked = 0;

            Scene quizScene = buildQuizScene();
            primaryStage.setScene(quizScene);
            loadNextQuestion();
        });

        //  Layout 
        VBox root = new VBox(12);
        
        root.setAlignment(Pos.CENTER);
        root.setAlignment(Pos.CENTER);
        root.setPadding(new Insets(30));
        root.setStyle("-fx-background-color: linear-gradient(to bottom, hsla(186, 72%, 32%, 1.00), #6045a9ff);");
        root.getChildren().addAll(
                logo,
                nameLabel,
                nameField,
                topicLabel,
                topicBox,
                startButton,
                infoLabel
        );

        return new Scene(root, 700, 450);
    }

    // ===================== QUIZ SCREEN =====================
    private Scene buildQuizScene() {
        labelWelcome = new Label();
        labelDifficulty = new Label();
        labelQuestion = new Label();
        labelQuestion.setWrapText(true);

        optionsGroup = new ToggleGroup();
        optionButtons = new RadioButton[4];
        VBox optionsBox = new VBox(8);
        for (int i = 0; i < 4; i++) {
            optionButtons[i] = new RadioButton();
            optionButtons[i].setToggleGroup(optionsGroup);
            optionsBox.getChildren().add(optionButtons[i]);
        }

        Button nextButton = new Button("Next");
        nextButton.setOnAction(e -> handleNext());

        HBox topBar = new HBox(20, labelWelcome, labelDifficulty);
        topBar.setAlignment(Pos.CENTER_LEFT);
        topBar.setPadding(new Insets(10));

        VBox centerBox = new VBox(15, labelQuestion, optionsBox, nextButton);
        centerBox.setPadding(new Insets(20));

        BorderPane root = new BorderPane();
        root.setTop(topBar);
        root.setCenter(centerBox);

        return new Scene(root, 700, 450);
    }

    // ===================== QUIZ LOGIC =====================
    private void loadNextQuestion() {
        if (questionsAsked >= MAX_QUESTIONS) {
            showSummary();
            return;
        }

        Question q = quizService.getNextQuestion(topic);
        if (q == null) {
            showAlert(Alert.AlertType.INFORMATION,
                    "No questions available for this topic/difficulty.");
            showSummary();
            return;
        }

        currentQuestion = q;
        questionsAsked++;

        labelWelcome.setText("Student: " + student.getName() + " | Topic: " + topic);
        labelDifficulty.setText("Difficulty: " + currentQuestion.getDifficulty());
        labelQuestion.setText("Q" + questionsAsked + ": " + currentQuestion.getQuestionText());

        if (currentQuestion instanceof MCQQuestion mcq) {
            var opts = mcq.getOptions();
            for (int i = 0; i < optionButtons.length; i++) {
                if (i < opts.size()) {
                    optionButtons[i].setText((i + 1) + ". " + opts.get(i));
                    optionButtons[i].setVisible(true);
                } else {
                    optionButtons[i].setVisible(false);
                }
            }
        }
        optionsGroup.selectToggle(null);
    }

    private void handleNext() {
    if (currentQuestion == null) return;

    Toggle selected = optionsGroup.getSelectedToggle();
    if (selected == null) {
        showAlert(Alert.AlertType.WARNING, "Please select an option.");
        return;
    }

    int selectedIndex = -1;
    for (int i = 0; i < optionButtons.length; i++) {
        if (optionButtons[i].isSelected()) {
            selectedIndex = i;
            break;
        }
    }

    // Use your existing Question.checkAnswer(String) method.
    // Here we pass 1-based index as a string, e.g. "1", "2", ...
    boolean correct = currentQuestion.checkAnswer(String.valueOf(selectedIndex + 1));

    // Let QuizService update stats (as per your design)
    quizService.recordAnswer(currentQuestion, correct, stats);

    showAlert(
            correct ? Alert.AlertType.INFORMATION : Alert.AlertType.ERROR,
            correct ? "Correct! ✅" : "Wrong ❌"
    );

    loadNextQuestion();
}

    private void showSummary() {
        String msg = "Quiz finished!\n" +
                "Student: " + student.getName() + "\n" +
                "Topic: " + topic + "\n" +
                "Total questions: " + stats.getTotalQuestions() + "\n" +
                "Correct answers: " + stats.getCorrectAnswers() + "\n" +
                String.format("Accuracy: %.2f%%", stats.getAccuracy());

        showAlert(Alert.AlertType.INFORMATION, msg);

        // Back to start screen after summary
        primaryStage.setScene(buildStartScene());
    }

    private void showAlert(Alert.AlertType type, String message) {
        Alert alert = new Alert(type, message, ButtonType.OK);
        alert.showAndWait();
    }

    public static void main(String[] args) {
        launch(args);
    }
}