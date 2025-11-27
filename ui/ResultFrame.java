package ui;

import model.Result;
import javax.swing.*;
import java.awt.*;

public class ResultFrame extends JFrame {
    public ResultFrame(Result result) {
        setTitle("Results");
        setSize(300, 200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new GridLayout(4, 1));

        add(new JLabel("Score: " + result.getScore()));
        add(new JLabel("Percentage: " + String.format("%.2f", result.getPercentage()) + "%"));
        add(new JLabel("Status: " + (result.isPassed() ? "Passed" : "Failed")));
        add(new JLabel("Details: Implement to show correct/incorrect."));

        setVisible(true);
    }
}
