package com.assignmenttracker;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.Date;
import java.util.List;

public class AssignmentGUI extends JFrame {

    private JTextField subjectField;
    private JTextField titleField;
    private JTextArea descriptionArea;
    private JTextField assignedDateField;
    private JTextField deadlineField;
    private JTextField submissionDateField;

    private JComboBox<String> priorityBox;
    private JComboBox<String> statusBox;

    private JTable table;
    private DefaultTableModel tableModel;

    private AssignmentDAO dao;

    public AssignmentGUI() {

        dao = new AssignmentDAO();

        setTitle("Assignment Tracker");
        setSize(1100, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        createGUI();
        loadAssignments();
    }

    private void createGUI() {

        setLayout(new BorderLayout(10, 10));

        JLabel heading = new JLabel(
                "ASSIGNMENT TRACKER",
                SwingConstants.CENTER
        );

        heading.setFont(new Font("Arial", Font.BOLD, 24));

        add(heading, BorderLayout.NORTH);

        JPanel inputPanel = new JPanel(new GridLayout(4, 4, 10, 10));

        inputPanel.setBorder(
                BorderFactory.createEmptyBorder(10, 10, 10, 10)
        );

        inputPanel.add(new JLabel("Subject:"));
        subjectField = new JTextField();
        inputPanel.add(subjectField);

        inputPanel.add(new JLabel("Assignment Title:"));
        titleField = new JTextField();
        inputPanel.add(titleField);

        inputPanel.add(new JLabel("Assigned Date:"));
        assignedDateField = new JTextField();
        inputPanel.add(assignedDateField);

        inputPanel.add(new JLabel("Deadline:"));
        deadlineField = new JTextField();
        inputPanel.add(deadlineField);

        inputPanel.add(new JLabel("Priority:"));
        priorityBox = new JComboBox<>(
                new String[]{"Low", "Medium", "High"}
        );
        inputPanel.add(priorityBox);

        inputPanel.add(new JLabel("Status:"));
        statusBox = new JComboBox<>(
                new String[]{"Pending", "Completed"}
        );
        inputPanel.add(statusBox);

        inputPanel.add(new JLabel("Submission Date:"));
        submissionDateField = new JTextField();
        inputPanel.add(submissionDateField);

        inputPanel.add(new JLabel("Description:"));
        descriptionArea = new JTextArea(3, 20);
        inputPanel.add(new JScrollPane(descriptionArea));

        add(inputPanel, BorderLayout.NORTH);

        tableModel = new DefaultTableModel();

        tableModel.addColumn("ID");
        tableModel.addColumn("Subject");
        tableModel.addColumn("Title");
        tableModel.addColumn("Assigned Date");
        tableModel.addColumn("Deadline");
        tableModel.addColumn("Priority");
        tableModel.addColumn("Status");
        tableModel.addColumn("Submission Date");
        tableModel.addColumn("Description");

        table = new JTable(tableModel);

        JScrollPane tableScrollPane =
                new JScrollPane(table);

        add(tableScrollPane, BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel();

        JButton addButton = new JButton("Add");
        JButton updateButton = new JButton("Update");
        JButton deleteButton = new JButton("Delete");
        JButton searchButton = new JButton("Search");
        JButton clearButton = new JButton("Clear");

        buttonPanel.add(addButton);
        buttonPanel.add(updateButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(searchButton);
        buttonPanel.add(clearButton);

        add(buttonPanel, BorderLayout.SOUTH);

        addButton.addActionListener(e -> addAssignment());

        updateButton.addActionListener(e -> updateAssignment());

        deleteButton.addActionListener(e -> deleteAssignment());

        searchButton.addActionListener(e -> searchAssignments());

        clearButton.addActionListener(e -> clearFields());

        table.getSelectionModel().addListSelectionListener(e -> {

            if (!e.getValueIsAdjusting()) {

                int row = table.getSelectedRow();

                if (row >= 0) {

                    subjectField.setText(
                            tableModel.getValueAt(row, 1).toString()
                    );

                    titleField.setText(
                            tableModel.getValueAt(row, 2).toString()
                    );

                    assignedDateField.setText(
                            tableModel.getValueAt(row, 3).toString()
                    );

                    deadlineField.setText(
                            tableModel.getValueAt(row, 4).toString()
                    );

                    priorityBox.setSelectedItem(
                            tableModel.getValueAt(row, 5).toString()
                    );

                    statusBox.setSelectedItem(
                            tableModel.getValueAt(row, 6).toString()
                    );

                    Object submissionDate =
                            tableModel.getValueAt(row, 7);

                    if (submissionDate != null) {
                        submissionDateField.setText(
                                submissionDate.toString()
                        );
                    } else {
                        submissionDateField.setText("");
                    }

                    Object description =
                            tableModel.getValueAt(row, 8);

                    if (description != null) {
                        descriptionArea.setText(
                                description.toString()
                        );
                    } else {
                        descriptionArea.setText("");
                    }
                }
            }
        });
    }

    private void addAssignment() {

        try {

            Assignment assignment = new Assignment();

            assignment.setSubject(
                    subjectField.getText()
            );

            assignment.setAssignmentName(
                    titleField.getText()
            );

            assignment.setDescription(
                    descriptionArea.getText()
            );

            assignment.setAssignedDate(
                    Date.valueOf(
                            assignedDateField.getText()
                    )
            );

            assignment.setDeadline(
                    Date.valueOf(
                            deadlineField.getText()
                    )
            );

            assignment.setPriority(
                    priorityBox.getSelectedItem().toString()
            );

            assignment.setStatus(
                    statusBox.getSelectedItem().toString()
            );

            String submissionDate =
                    submissionDateField.getText();

            if (!submissionDate.isEmpty()) {

                assignment.setSubmissionDate(
                        Date.valueOf(submissionDate)
                );
            }

            dao.addAssignment(assignment);

            JOptionPane.showMessageDialog(
                    this,
                    "Assignment added successfully!"
            );

            clearFields();
            loadAssignments();

        } catch (Exception ex) {

            JOptionPane.showMessageDialog(
                    this,
                    "Error: " + ex,
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    private void updateAssignment() {

        int row = table.getSelectedRow();

        if (row == -1) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please select an assignment from the table."
            );

            return;
        }

        try {

            int id = Integer.parseInt(
                    tableModel.getValueAt(row, 0).toString()
            );

            Assignment assignment = new Assignment();

            assignment.setAssignmentId(id);

            assignment.setSubject(
                    subjectField.getText()
            );

            assignment.setAssignmentName(
                    titleField.getText()
            );

            assignment.setDescription(
                    descriptionArea.getText()
            );

            assignment.setAssignedDate(
                    Date.valueOf(
                            assignedDateField.getText()
                    )
            );

            assignment.setDeadline(
                    Date.valueOf(
                            deadlineField.getText()
                    )
            );

            assignment.setPriority(
                    priorityBox.getSelectedItem().toString()
            );

            assignment.setStatus(
                    statusBox.getSelectedItem().toString()
            );

            String submissionDate =
                    submissionDateField.getText();

            if (!submissionDate.isEmpty()) {

                assignment.setSubmissionDate(
                        Date.valueOf(submissionDate)
                );

            } else {

                assignment.setSubmissionDate(null);
            }

            dao.updateAssignment(assignment);

            JOptionPane.showMessageDialog(
                    this,
                    "Assignment updated successfully!"
            );

            clearFields();
            loadAssignments();

        } catch (Exception ex) {

            JOptionPane.showMessageDialog(
                    this,
                    "Error: " + ex,
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    private void deleteAssignment() {

        int row = table.getSelectedRow();

        if (row == -1) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please select an assignment to delete."
            );

            return;
        }

        try {

            int id = Integer.parseInt(
                    tableModel.getValueAt(row, 0).toString()
            );

            int confirmation = JOptionPane.showConfirmDialog(
                    this,
                    "Are you sure you want to delete this assignment?",
                    "Confirm Delete",
                    JOptionPane.YES_NO_OPTION
            );

            if (confirmation == JOptionPane.YES_OPTION) {

                dao.deleteAssignment(id);

                JOptionPane.showMessageDialog(
                        this,
                        "Assignment deleted successfully!"
                );

                clearFields();
                loadAssignments();
            }

        } catch (Exception ex) {

            JOptionPane.showMessageDialog(
                    this,
                    "Error: " + ex,
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    private void searchAssignments() {

        String keyword =
                JOptionPane.showInputDialog(
                        this,
                        "Enter subject or assignment title:"
                );

        if (keyword == null || keyword.trim().isEmpty()) {
            return;
        }

        List<Assignment> results =
                dao.searchAssignments(keyword);

        tableModel.setRowCount(0);

        for (Assignment assignment : results) {

            tableModel.addRow(new Object[]{
                    assignment.getAssignmentId(),
                    assignment.getSubject(),
                    assignment.getAssignmentName(),
                    assignment.getAssignedDate(),
                    assignment.getDeadline(),
                    assignment.getPriority(),
                    assignment.getStatus(),
                    assignment.getSubmissionDate(),
                    assignment.getDescription()
            });
        }
    }

    private void loadAssignments() {

        tableModel.setRowCount(0);

        List<Assignment> assignments =
                dao.getAllAssignments();

        for (Assignment assignment : assignments) {

            tableModel.addRow(new Object[]{
                    assignment.getAssignmentId(),
                    assignment.getSubject(),
                    assignment.getAssignmentName(),
                    assignment.getAssignedDate(),
                    assignment.getDeadline(),
                    assignment.getPriority(),
                    assignment.getStatus(),
                    assignment.getSubmissionDate(),
                    assignment.getDescription()
            });
        }
    }

    private void clearFields() {

        subjectField.setText("");
        titleField.setText("");
        descriptionArea.setText("");
        assignedDateField.setText("");
        deadlineField.setText("");
        submissionDateField.setText("");

        priorityBox.setSelectedIndex(0);
        statusBox.setSelectedIndex(0);

        table.clearSelection();
    }
}