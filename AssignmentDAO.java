package com.assignmenttracker;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class AssignmentDAO {

    public void addAssignment(Assignment assignment) {

        String sql = "INSERT INTO assignments " +
                "(subject, assignment_name, description, assigned_date, " +
                "deadline, priority, status, submission_date) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, assignment.getSubject());
            stmt.setString(2, assignment.getAssignmentName());
            stmt.setString(3, assignment.getDescription());
            stmt.setDate(4, assignment.getAssignedDate());
            stmt.setDate(5, assignment.getDeadline());
            stmt.setString(6, assignment.getPriority());
            stmt.setString(7, assignment.getStatus());
            stmt.setDate(8, assignment.getSubmissionDate());

            stmt.executeUpdate();

            System.out.println("Assignment added successfully!");

        } catch (SQLException e) {
            System.out.println("Error adding assignment.");
            e.printStackTrace();
        }
    }


    public List<Assignment> getAllAssignments() {

        List<Assignment> assignments = new ArrayList<>();

        String sql = "SELECT * FROM assignments";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {

                Assignment assignment = new Assignment();

                assignment.setAssignmentId(
                        rs.getInt("assignment_id"));

                assignment.setSubject(
                        rs.getString("subject"));

                assignment.setAssignmentName(
                        rs.getString("assignment_name"));

                assignment.setDescription(
                        rs.getString("description"));

                assignment.setAssignedDate(
                        rs.getDate("assigned_date"));

                assignment.setDeadline(
                        rs.getDate("deadline"));

                assignment.setPriority(
                        rs.getString("priority"));

                assignment.setStatus(
                        rs.getString("status"));

                assignment.setSubmissionDate(
                        rs.getDate("submission_date"));

                assignments.add(assignment);
            }

        } catch (SQLException e) {
            System.out.println("Error retrieving assignments.");
            e.printStackTrace();
        }

        return assignments;
    }


    public void updateAssignment(Assignment assignment) {

        String sql = "UPDATE assignments SET " +
                "subject = ?, assignment_name = ?, description = ?, " +
                "assigned_date = ?, deadline = ?, priority = ?, " +
                "status = ?, submission_date = ? " +
                "WHERE assignment_id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, assignment.getSubject());
            stmt.setString(2, assignment.getAssignmentName());
            stmt.setString(3, assignment.getDescription());
            stmt.setDate(4, assignment.getAssignedDate());
            stmt.setDate(5, assignment.getDeadline());
            stmt.setString(6, assignment.getPriority());
            stmt.setString(7, assignment.getStatus());
            stmt.setDate(8, assignment.getSubmissionDate());
            stmt.setInt(9, assignment.getAssignmentId());

            stmt.executeUpdate();

            System.out.println("Assignment updated successfully!");

        } catch (SQLException e) {
            System.out.println("Error updating assignment.");
            e.printStackTrace();
        }
    }


    public void deleteAssignment(int assignmentId) {

        String sql =
                "DELETE FROM assignments WHERE assignment_id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, assignmentId);

            stmt.executeUpdate();

            System.out.println("Assignment deleted successfully!");

        } catch (SQLException e) {
            System.out.println("Error deleting assignment.");
            e.printStackTrace();
        }
    }


    public List<Assignment> searchAssignments(String keyword) {

        List<Assignment> assignments = new ArrayList<>();

        String sql = "SELECT * FROM assignments " +
                "WHERE subject LIKE ? OR assignment_name LIKE ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            String searchKeyword = "%" + keyword + "%";

            stmt.setString(1, searchKeyword);
            stmt.setString(2, searchKeyword);

            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {

                Assignment assignment = new Assignment();

                assignment.setAssignmentId(
                        rs.getInt("assignment_id"));

                assignment.setSubject(
                        rs.getString("subject"));

                assignment.setAssignmentName(
                        rs.getString("assignment_name"));

                assignment.setDescription(
                        rs.getString("description"));

                assignment.setAssignedDate(
                        rs.getDate("assigned_date"));

                assignment.setDeadline(
                        rs.getDate("deadline"));

                assignment.setPriority(
                        rs.getString("priority"));

                assignment.setStatus(
                        rs.getString("status"));

                assignment.setSubmissionDate(
                        rs.getDate("submission_date"));

                assignments.add(assignment);
            }

        } catch (SQLException e) {
            System.out.println("Error searching assignments.");
            e.printStackTrace();
        }

        return assignments;
    }
}