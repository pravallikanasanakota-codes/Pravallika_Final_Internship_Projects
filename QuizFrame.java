package quizapp.ui;

import quizapp.dao.QuestionDAO;
import quizapp.dao.ResultDAO;
import quizapp.models.Question;
import quizapp.models.user;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.List;
import javax.swing.Timer;

public class QuizFrame extends JFrame {
    private List<Question> questions;
    private int currentIndex = 0;
    private int score = 0;
    private int remainingTime = 60; // 60 seconds per question
    private JLabel timerLabel, questionLabel;
    private JRadioButton optA, optB, optC, optD;
    private ButtonGroup optionsGroup;
    private Timer timer;
    private user user;

    public QuizFrame(user user) {
        this.user = user;
        setTitle("Quiz - Online Quiz System");
        setSize(600, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        QuestionDAO dao = new QuestionDAO();
        questions = dao.getRandomQuestions(1, 5);

        questionLabel = new JLabel("", JLabel.CENTER);
        optA = new JRadioButton();
        optB = new JRadioButton();
        optC = new JRadioButton();
        optD = new JRadioButton();
        optionsGroup = new ButtonGroup();
        optionsGroup.add(optA);
        optionsGroup.add(optB);
        optionsGroup.add(optC);
        optionsGroup.add(optD);

        JButton nextButton = new JButton("Next");
        nextButton.addActionListener(e -> nextQuestion());

        timerLabel = new JLabel("Time: 60", JLabel.RIGHT);
        timer = new Timer(1000, e -> updateTimer());

        JPanel panel = new JPanel(new GridLayout(7, 1, 5, 5));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        panel.add(timerLabel);
        panel.add(questionLabel);
        panel.add(optA);
        panel.add(optB);
        panel.add(optC);
        panel.add(optD);
        panel.add(nextButton);

        add(panel);
        showQuestion();
        timer.start();
    }

    private void showQuestion() {
        if (currentIndex < questions.size()) {
            Question q = questions.get(currentIndex);
            questionLabel.setText((currentIndex + 1) + ". " + q.getQuestionText());
            optA.setText("A. " + q.getOptionA());
            optB.setText("B. " + q.getOptionB());
            optC.setText("C. " + q.getOptionC());
            optD.setText("D. " + q.getOptionD());
            optionsGroup.clearSelection();
            remainingTime = 60;
        } else {
            timer.stop();
            finishQuiz();
        }
    }

    private void updateTimer() {
        remainingTime--;
        timerLabel.setText("Time: " + remainingTime);
        if (remainingTime <= 0) nextQuestion();
    }

    private void nextQuestion() {
        checkAnswer();
        currentIndex++;
        showQuestion();
    }

    private void checkAnswer() {
        if (currentIndex >= questions.size()) return;
        Question q = questions.get(currentIndex);
        String selected = "";
        if (optA.isSelected()) selected = "A";
        else if (optB.isSelected()) selected = "B";
        else if (optC.isSelected()) selected = "C";
        else if (optD.isSelected()) selected = "D";
        if (selected.equalsIgnoreCase(q.getCorrectOption())) score++;
    }

    private void finishQuiz() {
        new ResultDAO().saveResult(user.getId(), 1, score, questions.size());
        JOptionPane.showMessageDialog(this, "Quiz finished! Your score: " + score + "/" + questions.size());
        new ResultFrame(user, score, questions.size()).setVisible(true);
        dispose();
    }
}
