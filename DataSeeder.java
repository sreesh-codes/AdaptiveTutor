package com.adaptivetutor.util;

import com.adaptivetutor.model.MultipleChoiceQuestion;
import com.adaptivetutor.model.Question;
import com.adaptivetutor.model.ShortAnswerQuestion;
import com.adaptivetutor.model.User;
import com.adaptivetutor.repository.QuestionRepository;
import com.adaptivetutor.service.UserManager;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class DataSeeder {

    private final UserManager userManager;
    private final QuestionRepository questionRepository;

    public DataSeeder(UserManager userManager, QuestionRepository questionRepository) {
        this.userManager = Objects.requireNonNull(userManager, "UserManager must not be null");
        this.questionRepository = Objects.requireNonNull(questionRepository, "QuestionRepository must not be null");
    }

    public void seedIfEmpty() {
        if (!userManager.isEmpty() && !questionRepository.isEmpty()) {
            return;
        }
        resetAndSeed();
    }

    public void resetAndSeed() {
        userManager.clear();
        questionRepository.clear();

        populateUsers();
        populateQuestions();
    }

    private void populateUsers() {
        User admin = userManager.registerUser("admin", "admin@adaptivetutor.com");
        admin.setAdmin(true);

        User alice = userManager.registerUser("alice", "alice@example.com");
        recordPerformance(alice, "math", 1.0, 0.8, 0.9);
        recordPerformance(alice, "science", 0.7, 0.9);
        recordPerformance(alice, "history", 0.6);

        User bob = userManager.registerUser("bob", "bob@example.com");
        recordPerformance(bob, "programming", 1.0, 1.0, 0.9);
        recordPerformance(bob, "math", 0.5, 0.4);
        recordPerformance(bob, "language", 0.8);

        User charlie = userManager.registerUser("charlie", "charlie@example.com");
        recordPerformance(charlie, "science", 0.6, 0.7, 0.8);
        recordPerformance(charlie, "history", 0.9, 0.85);
        recordPerformance(charlie, "geography", 0.75);
    }

    private void recordPerformance(User user, String topic, double... scores) {
        for (double score : scores) {
            user.addPerformanceScore(topic, score);
        }
    }

    private void populateQuestions() {
        List<Question> bank = new ArrayList<>();
        addMathQuestions(bank);
        addScienceQuestions(bank);
        addHistoryQuestions(bank);
        addProgrammingQuestions(bank);
        addLanguageQuestions(bank);
        addGeographyQuestions(bank);

        for (Question question : bank) {
            questionRepository.addQuestion(question);
        }
    }

    private void addMathQuestions(List<Question> bank) {
        bank.add(new MultipleChoiceQuestion(
                "math-mcq-01",
                "math",
                "easy",
                "What is 3 + 5?",
                List.of("6", "7", "8", "9"),
                2
        ));
        bank.add(new MultipleChoiceQuestion(
                "math-mcq-02",
                "math",
                "easy",
                "What is the square root of 144?",
                List.of("10", "11", "12", "13"),
                2
        ));
        bank.add(new MultipleChoiceQuestion(
                "math-mcq-03",
                "math",
                "moderate",
                "Solve for x: 2x = 14",
                List.of("5", "6", "7", "8"),
                2
        ));
        bank.add(new MultipleChoiceQuestion(
                "math-mcq-04",
                "math",
                "moderate",
                "What is the derivative of x^2?",
                List.of("x", "2x", "x^2", "2"),
                1
        ));
        bank.add(new ShortAnswerQuestion(
                "math-sa-05",
                "math",
                "hard",
                "What is the integral of 1/x dx?",
                "ln|x| + C"
        ));
        bank.add(new ShortAnswerQuestion(
                "math-sa-06",
                "math",
                "hard",
                "What is Euler's number rounded to two decimals?",
                "2.72"
        ));
    }

    private void addScienceQuestions(List<Question> bank) {
        bank.add(new MultipleChoiceQuestion(
                "sci-mcq-01",
                "science",
                "easy",
                "What planet is known as the Red Planet?",
                List.of("Earth", "Mars", "Venus", "Jupiter"),
                1
        ));
        bank.add(new MultipleChoiceQuestion(
                "sci-mcq-02",
                "science",
                "easy",
                "What gas do plants absorb from the atmosphere?",
                List.of("Oxygen", "Carbon Dioxide", "Nitrogen", "Helium"),
                1
        ));
        bank.add(new MultipleChoiceQuestion(
                "sci-mcq-03",
                "science",
                "moderate",
                "What is the chemical symbol for gold?",
                List.of("Ag", "Au", "Gd", "Go"),
                1
        ));
        bank.add(new MultipleChoiceQuestion(
                "sci-mcq-04",
                "science",
                "moderate",
                "Which part of the cell contains genetic material?",
                List.of("Nucleus", "Cytoplasm", "Membrane", "Ribosome"),
                0
        ));
        bank.add(new ShortAnswerQuestion(
                "sci-sa-05",
                "science",
                "hard",
                "Name the process by which plants make their food.",
                "Photosynthesis"
        ));
        bank.add(new ShortAnswerQuestion(
                "sci-sa-06",
                "science",
                "hard",
                "What is the powerhouse of the cell?",
                "Mitochondria"
        ));
    }

    private void addHistoryQuestions(List<Question> bank) {
        bank.add(new MultipleChoiceQuestion(
                "hist-mcq-01",
                "history",
                "easy",
                "Who was the first President of the United States?",
                List.of("George Washington", "Abraham Lincoln", "John Adams", "Thomas Jefferson"),
                0
        ));
        bank.add(new MultipleChoiceQuestion(
                "hist-mcq-02",
                "history",
                "easy",
                "In which year did World War II end?",
                List.of("1942", "1945", "1948", "1950"),
                1
        ));
        bank.add(new MultipleChoiceQuestion(
                "hist-mcq-03",
                "history",
                "moderate",
                "Which civilization built Machu Picchu?",
                List.of("Aztec", "Maya", "Inca", "Olmec"),
                2
        ));
        bank.add(new MultipleChoiceQuestion(
                "hist-mcq-04",
                "history",
                "moderate",
                "The Magna Carta was signed in which country?",
                List.of("France", "England", "Spain", "Germany"),
                1
        ));
        bank.add(new ShortAnswerQuestion(
                "hist-sa-05",
                "history",
                "hard",
                "Who wrote the Communist Manifesto?",
                "Karl Marx"
        ));
        bank.add(new ShortAnswerQuestion(
                "hist-sa-06",
                "history",
                "hard",
                "Which war is also known as the Great War?",
                "World War I"
        ));
    }

    private void addProgrammingQuestions(List<Question> bank) {
        bank.add(new MultipleChoiceQuestion(
                "prog-mcq-01",
                "programming",
                "easy",
                "Which language is primarily used for Android development?",
                List.of("Swift", "Kotlin", "Ruby", "Go"),
                1
        ));
        bank.add(new MultipleChoiceQuestion(
                "prog-mcq-02",
                "programming",
                "easy",
                "What does HTML stand for?",
                List.of("HyperText Markup Language", "HighText Machine Language", "Hyperlinking Text Module Language", "Home Tool Markup Language"),
                0
        ));
        bank.add(new MultipleChoiceQuestion(
                "prog-mcq-03",
                "programming",
                "moderate",
                "Which data structure operates on a FIFO basis?",
                List.of("Stack", "Queue", "Tree", "Graph"),
                1
        ));
        bank.add(new MultipleChoiceQuestion(
                "prog-mcq-04",
                "programming",
                "moderate",
                "Which keyword is used to inherit a class in Java?",
                List.of("implements", "extends", "inherits", "instanceof"),
                1
        ));
        bank.add(new ShortAnswerQuestion(
                "prog-sa-05",
                "programming",
                "hard",
                "Name the algorithmic technique that breaks a problem into subproblems, solves them, and combines results.",
                "Divide and conquer"
        ));
        bank.add(new ShortAnswerQuestion(
                "prog-sa-06",
                "programming",
                "hard",
                "What keyword prevents a method from being overridden in Java?",
                "final"
        ));
    }

    private void addLanguageQuestions(List<Question> bank) {
        bank.add(new MultipleChoiceQuestion(
                "lang-mcq-01",
                "language",
                "easy",
                "Select the synonym for 'happy'.",
                List.of("Sad", "Joyful", "Angry", "Tired"),
                1
        ));
        bank.add(new MultipleChoiceQuestion(
                "lang-mcq-02",
                "language",
                "easy",
                "Which word is a noun?",
                List.of("Run", "Blue", "Apple", "Quickly"),
                2
        ));
        bank.add(new MultipleChoiceQuestion(
                "lang-mcq-03",
                "language",
                "moderate",
                "Choose the correct spelling.",
                List.of("Accomodate", "Acommodate", "Accommodate", "Acommodete"),
                2
        ));
        bank.add(new MultipleChoiceQuestion(
                "lang-mcq-04",
                "language",
                "moderate",
                "Identify the figure of speech: 'The wind whispered through the trees.'",
                List.of("Simile", "Metaphor", "Personification", "Hyperbole"),
                2
        ));
        bank.add(new ShortAnswerQuestion(
                "lang-sa-05",
                "language",
                "hard",
                "What is the term for a word with the same pronunciation but different meaning?",
                "Homonym"
        ));
        bank.add(new ShortAnswerQuestion(
                "lang-sa-06",
                "language",
                "hard",
                "Provide the plural form of 'cactus'.",
                "cacti"
        ));
    }

    private void addGeographyQuestions(List<Question> bank) {
        bank.add(new MultipleChoiceQuestion(
                "geo-mcq-01",
                "geography",
                "easy",
                "Which is the largest ocean on Earth?",
                List.of("Atlantic", "Indian", "Pacific", "Arctic"),
                2
        ));
        bank.add(new MultipleChoiceQuestion(
                "geo-mcq-02",
                "geography",
                "easy",
                "Mount Everest is located on the border of which two countries?",
                List.of("China and India", "Nepal and China", "India and Nepal", "Bhutan and China"),
                1
        ));
        bank.add(new MultipleChoiceQuestion(
                "geo-mcq-03",
                "geography",
                "moderate",
                "Which river flows through Paris?",
                List.of("Seine", "Danube", "Thames", "Rhine"),
                0
        ));
        bank.add(new MultipleChoiceQuestion(
                "geo-mcq-04",
                "geography",
                "moderate",
                "Which desert is the largest hot desert in the world?",
                List.of("Gobi", "Kalahari", "Sahara", "Arabian"),
                2
        ));
        bank.add(new ShortAnswerQuestion(
                "geo-sa-05",
                "geography",
                "hard",
                "What is the capital of Australia?",
                "Canberra"
        ));
        bank.add(new ShortAnswerQuestion(
                "geo-sa-06",
                "geography",
                "hard",
                "Name the imaginary line that divides the Earth into Northern and Southern Hemispheres.",
                "Equator"
        ));
    }
}



