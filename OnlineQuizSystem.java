package quizapp;

import quizapp.ui.LoginFrame;

public class OnlineQuizSystem {

	public static void main(String[] args) {
        javax.swing.SwingUtilities.invokeLater(() -> {
            new LoginFrame().setVisible(true);
        });
    }
}

