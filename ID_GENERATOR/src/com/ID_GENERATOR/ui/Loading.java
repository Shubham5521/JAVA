package com.ID_GENERATOR.ui;

import javax.swing.*;
import java.awt.*;

public class Loading extends JFrame {

    private JProgressBar progressBar;
    private Timer timer;

    public Loading() {
        setSize(500, 500);
        setUndecorated(true);
        setLocationRelativeTo(null);
        getContentPane().setBackground(Color.BLACK);
        setLayout(new BorderLayout());

        ImageIcon icon = new ImageIcon(getClass().getResource("/images/Main.png"));
        if(icon.getImage() == null) System.out.println("Splash image not found!");
        Image img = icon.getImage().getScaledInstance(350, 350, Image.SCALE_SMOOTH);
        JLabel lbl = new JLabel(new ImageIcon(img));
        lbl.setHorizontalAlignment(JLabel.CENTER);
        add(lbl, BorderLayout.CENTER);

        progressBar = new JProgressBar(0, 100);
        progressBar.setStringPainted(true);
        progressBar.setForeground(new Color(0, 120, 215));
        progressBar.setBackground(Color.LIGHT_GRAY);
        add(progressBar, BorderLayout.SOUTH);

        startLoading();
    }

    private void startLoading() {
        timer = new Timer(40, e -> {
            int val = progressBar.getValue();
            if(val < 100){
                progressBar.setValue(val + 1);
            } else {
                timer.stop();
                dispose(); 
                new RegisterUI();
            }
        });
        timer.start();
    }
}
