package com.assignmenttracker;

import java.sql.Date;

public class Assignment {

    private int assignmentId;
    private String subject;
    private String assignmentName;
    private String description;
    private Date assignedDate;
    private Date deadline;
    private String priority;
    private String status;
    private Date submissionDate;

    public Assignment() {
    }

    public Assignment(String subject, String assignmentName,
                      String description, Date assignedDate,
                      Date deadline, String priority,
                      String status, Date submissionDate) {

        this.subject = subject;
        this.assignmentName = assignmentName;
        this.description = description;
        this.assignedDate = assignedDate;
        this.deadline = deadline;
        this.priority = priority;
        this.status = status;
        this.submissionDate = submissionDate;
    }

    public int getAssignmentId() {
        return assignmentId;
    }

    public void setAssignmentId(int assignmentId) {
        this.assignmentId = assignmentId;
    }

    public String getSubject() {
        return subject;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }

    public String getAssignmentName() {
        return assignmentName;
    }

    public void setAssignmentName(String assignmentName) {
        this.assignmentName = assignmentName;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Date getAssignedDate() {
        return assignedDate;
    }

    public void setAssignedDate(Date assignedDate) {
        this.assignedDate = assignedDate;
    }

    public Date getDeadline() {
        return deadline;
    }

    public void setDeadline(Date deadline) {
        this.deadline = deadline;
    }

    public String getPriority() {
        return priority;
    }

    public void setPriority(String priority) {
        this.priority = priority;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Date getSubmissionDate() {
        return submissionDate;
    }

    public void setSubmissionDate(Date submissionDate) {
        this.submissionDate = submissionDate;
    }
}