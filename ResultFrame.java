package quizapp.ui;

import quizapp.models.user;
import javax.swing.*;
import java.awt.*;

public class ResultFrame extends JFrame {
    public ResultFrame(user user, int score, int total) {
        setTitle("Result - Pravallika's Online Quiz System");
        setSize(400, 250);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JLabel lbl = new JLabel("Your Score: " + score + "/" + total, JLabel.CENTER);
        lbl.setFont(new Font("Arial", Font.BOLD, 20));

        JButton exitBtn = new JButton("Exit");
        exitBtn.addActionListener(e -> System.exit(0));

        JPanel panel = new JPanel(new BorderLayout());
        panel.add(lbl, BorderLayout.CENTER);
        panel.add(exitBtn, BorderLayout.SOUTH);

        add(panel);
    }
}
