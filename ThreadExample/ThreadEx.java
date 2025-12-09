package ThreadExample;

import javax.swing.*;

public class ThreadEx extends JFrame {
    public ThreadEx() {

        ThreadPanel panel = new ThreadPanel();
        add(panel);

        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(800, 500);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    public static void main(String[] args) {
        new ThreadEx();
    }
}

