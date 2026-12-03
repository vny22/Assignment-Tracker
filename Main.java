package com.assignmenttracker;

import javax.swing.SwingUtilities;

public class Main {

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            AssignmentGUI gui = new AssignmentGUI();
            gui.setVisible(true);

        });
    }
}