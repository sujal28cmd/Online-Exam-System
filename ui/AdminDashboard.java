package ui;

import service.QuestionService;
import model.Question;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

public class AdminDashboard extends JFrame {
    private QuestionService questionService = new QuestionService();
    private JList<String> questionList;
    private DefaultListModel<String> listModel;

    public AdminDashboard() {
        setTitle("Admin Dashboard");
        setSize(600, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        listModel = new DefaultListModel<>();
        loadQuestions();
        questionList = new JList<>(listModel);
        add(new JScrollPane(questionList), BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel();
        JButton addButton = new JButton("Add Question");
        addButton.addActionListener(e -> addQuestion());
        buttonPanel.add(addButton);

        JButton editButton = new JButton("Edit Question");
        editButton.addActionListener(e -> editQuestion());
        buttonPanel.add(editButton);

        JButton deleteButton = new JButton("Delete Question");
        deleteButton.addActionListener(e -> deleteQuestion());
        buttonPanel.add(deleteButton);

        add(buttonPanel, BorderLayout.SOUTH);
        setVisible(true);
    }

    private void loadQuestions() {
        listModel.clear();
        List<Question> questions = questionService.getAllQuestions();
        for (int i = 0; i < questions.size(); i++) {
            listModel.addElement((i + 1) + ". " + questions.get(i).getQuestionText());
        }
    }

    private void addQuestion() {
        // Simple dialog for adding (extend for full form)
        String text = JOptionPane.showInputDialog("Enter question text:");
        String[] options = new String[4];
        for (int i = 0; i < 4; i++) {
            options[i] = JOptionPane.showInputDialog("Option " + (i + 1) + ":");
        }
        String correct = JOptionPane.showInputDialog("Correct option index (0-3):");
        int correctIndex = Integer.parseInt(correct);
        Question q = new Question(text, options, correctIndex);
        questionService.addQuestion(q);
        loadQuestions();
    }

    private void editQuestion() {
        int index = questionList.getSelectedIndex();
        if (index != -1) {
            // Similar to add, but load existing
            JOptionPane.showMessageDialog(null, "Edit functionality: Implement dialog to update.");
        }
    }

    private void deleteQuestion() {
        int index = questionList.getSelectedIndex();
        if (index != -1) {
            questionService.deleteQuestion(index);
            loadQuestions();
        }
    }
}
