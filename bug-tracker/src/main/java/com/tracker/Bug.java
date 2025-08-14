package com.tracker;

import java.util.ArrayList;
import java.util.List;

public class Bug {
    private static int nextId = 1;
    private final int id;
    private String title;
    private String description;
    private BugStatus status;
    private BugSeverity severity;
    private String reporter;
    private int storyPoints;

    public Bug(String title, String description, BugSeverity severity, String reporter, int storyPoints) {
        if (title == null || title.trim().isEmpty()) {
            throw new IllegalArgumentException("Title cannot be null or empty");
        }
        if (reporter == null || reporter.trim().isEmpty()) {
            throw new IllegalArgumentException("Reporter cannot be null or empty");
        }
        this.id = nextId++;
        this.title = title;
        this.description = description;
        this.status = BugStatus.NEW;
        this.severity = severity;
        this.reporter = reporter;
        this.storyPoints = storyPoints;

    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public BugStatus getStatus() {
        return status;
    }

    public BugSeverity getSeverity() {
        return severity;
    }

    public String getReporter() {
        return reporter;
    }

    public int getStoryPoints() {
        return storyPoints;
    }

    public void setStatus(BugStatus status) {
        this.status = status;
    }

    public void setSeverity(BugSeverity severity) {
        this.severity = severity;
    }

    public void setStoryPoints(int storyPoints) {
        this.storyPoints = storyPoints;
    }

    private List<String> attachments = new ArrayList<>();

    public void addAttachment(String filename) {
        attachments.add(filename);
    }

    public List<String> getAttachments() {
        return attachments;
    }

    @Override
    public String toString() {
        return "[" + id + "] " + title + " (" + severity + ") - " + status + " - Story Points: " + storyPoints
                + " - Reported by: " + reporter;
    }

}