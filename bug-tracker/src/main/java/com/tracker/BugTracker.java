package com.tracker;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class BugTracker {
    private List<Bug> bugs = new ArrayList<>();

    public void addBug(Bug bug) {
        bugs.add(bug);
    }

    public List<Bug> getAllBugs() {
        return bugs;
    }

    public List<Bug> searchByStatus(BugStatus status) {
        return bugs.stream()
                .filter(b -> b.getStatus() == status)
                .collect(Collectors.toList());

    }

    public boolean updateBugStatus(int id, BugStatus newStatus) {
        for (Bug bug : bugs) {
            if (bug.getId() == id) {
                bug.setStatus(newStatus);
                return true;
            }
        }
        return false;
    }

    public boolean updateBugSeverity(int id, BugSeverity newSeverity) {
        for (Bug bug : bugs) {
            if (bug.getId() == id) {
                bug.setSeverity(newSeverity);
                return true;
            }
        }
        return false;
    }

    public boolean updateBugStoryPoints(int id, int newStoryPoints) {
        for (Bug bug : bugs) {
            if (bug.getId() == id) {
                bug.setStoryPoints(newStoryPoints);
                return true;
            }
        }
        return false;

    }

    public boolean deleteBug(int id) {
        for (Bug bug : bugs) {
            if (bug.getId() == id) {
                // 1. Eliminar carpeta de attachments
                String attachmentFolderPath = "attachments/bug_" + id;
                File folder = new File(attachmentFolderPath);

                if (folder.exists() && folder.isDirectory()) {
                    try {
                        // Eliminar todos los archivos dentro y la carpeta
                        Files.walk(folder.toPath())
                                .sorted(Comparator.reverseOrder()) // eliminar hijos antes que padre
                                .map(Path::toFile)
                                .forEach(File::delete);

                        System.out.println("Attachment folder deleted: " + attachmentFolderPath);
                    } catch (IOException e) {
                        System.out.println("Could not delete attachment folder: " + e.getMessage());
                    }
                }

                // 2. Eliminar el bug de la lista
                bugs.remove(bug);
                return true;
            }
        }
        return false;
    }

}