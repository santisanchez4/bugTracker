package com.tracker;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.util.List;
import java.util.Scanner;

public class BugConsoleUI {
    private Scanner scanner = new Scanner(System.in);
    private BugTracker tracker = new BugTracker();

    public void start() {
        int option = -1;

        while (true) {
            printBoxedTitle(" BUG TRACKER MENU ");
            showMenu();
            try {
                option = Integer.parseInt(scanner.nextLine());

                switch (option) {
                    case 1:
                        printBoxedTitle(" REPORT NEW BUG ");
                        createBug();
                        break;
                    case 2:
                        printBoxedTitle(" LIST ALL BUGS ");
                        listBugs();
                        break;
                    case 3:
                        printBoxedTitle(" UPDATE BUG STATUS ");
                        updateBugStatus();
                        break;
                    case 4:
                        printBoxedTitle(" UPDATE BUG SEVERITY ");
                        updateBugSeverity();
                        break;
                    case 5:
                        printBoxedTitle(" UPDATE STORY POINTS ");
                        updateBugStoryPoints();
                        break;
                    case 6:
                        printBoxedTitle(" ADD ATTACHMENT ");
                        addAttachmentToBug();
                        break;
                    case 7:
                        printBoxedTitle(" VIEW BUG DETAILS ");
                        viewBugDetails();
                        break;
                    case 8:
                        printBoxedTitle(" DELETE BUG ");
                        deleteBug();
                        break;
                    case 9:
                        System.out.print("Are you sure you want to exit? (Y/N): ");
                        String confirm = scanner.nextLine().trim().toUpperCase();
                        if ("Y".equals(confirm)) {
                            System.out.println("\nGoodbye!");
                            return;
                        }
                        break;
                    default:
                        System.out.println("Invalid option.\n");
                }
            } catch (NumberFormatException e) {
                System.out.println("\nPlease enter a valid number.\n");
            }
        }
    }

    private void showMenu() {
        System.out.println("1. Report new bug");
        System.out.println("2. List all bugs");
        System.out.println("3. Update bug status");
        System.out.println("4. Update bug severity");
        System.out.println("5. Update bug story points");
        System.out.println("6. Add attachment to bug");
        System.out.println("7. View bug details by ID");
        System.out.println("8. Delete bug");
        System.out.println("9. Exit");
        System.out.print("\nSelect an option: ");
    }

    private void printBoxedTitle(String title) {
        String border = "+" + "-".repeat(title.length() + 4) + "+";
        System.out.println("\n" + border);
        System.out.println("|  " + title + "  |");
        System.out.println(border + "\n");
    }

    private void createBug() {
        try {
            System.out.print("Title: ");
            String title = scanner.nextLine();

            System.out.print("Description: ");
            String description = scanner.nextLine();

            System.out.print("Reporter: ");
            String reporter = scanner.nextLine();

            System.out.print("Severity (LOW, MEDIUM, HIGH, CRITICAL): ");
            BugSeverity severity = BugSeverity.valueOf(scanner.nextLine().toUpperCase());

            int storyPoints;
            try {
                System.out.print("Story Points: ");
                storyPoints = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("\nInvalid story points. Please enter a whole number (e.g. 1, 3, 5, 8).\n");
                return;
            }

            Bug bug = new Bug(title, description, severity, reporter, storyPoints);
            tracker.addBug(bug);
            System.out.println("\n Bug added successfully.\n");

        } catch (IllegalArgumentException e) {
            System.out.println("\nInvalid severity. Please enter one of: LOW, MEDIUM, HIGH, CRITICAL.\n");
        }
    }

    private void listBugs() {
        List<Bug> bugs = tracker.getAllBugs();
        if (bugs.isEmpty()) {
            System.out.println("\n No bugs reported.\n");
        } else {
            System.out.println("\n------------------------------");
            for (Bug bug : bugs) {
                System.out.println(bug);
                System.out.println("------------------------------");
            }
        }
    }

    private void updateBugStatus() {
        try {
            System.out.print("Enter Bug ID: ");
            int id = Integer.parseInt(scanner.nextLine());

            System.out.print("New Status (NEW, IN_PROGRESS, RESOLVED): ");
            BugStatus status = BugStatus.valueOf(scanner.nextLine().toUpperCase());

            boolean updated = tracker.updateBugStatus(id, status);
            if (updated) {
                System.out.println("\n Status updated.\n");
            } else {
                System.out.println("\n Bug not found.\n");
            }

        } catch (NumberFormatException e) {
            System.out.println("\nInvalid ID. Must be an integer.\n");
        } catch (IllegalArgumentException e) {
            System.out.println("\nInvalid status. Please enter: NEW, IN_PROGRESS or RESOLVED.\n");
        }
    }

    private void updateBugSeverity() {
        try {
            System.out.print("Enter Bug ID: ");
            int id = Integer.parseInt(scanner.nextLine());

            System.out.print("New Severity (LOW, MEDIUM, HIGH, CRITICAL): ");
            BugSeverity severity = BugSeverity.valueOf(scanner.nextLine().toUpperCase());

            boolean updated = tracker.updateBugSeverity(id, severity);
            if (updated) {
                System.out.println("\n Severity updated.\n");
            } else {
                System.out.println("\n Bug not found.\n");
            }

        } catch (NumberFormatException e) {
            System.out.println("\nInvalid ID. Must be an integer.\n");
        } catch (IllegalArgumentException e) {
            System.out.println("\nInvalid severity. Please enter: LOW, MEDIUM, HIGH or CRITICAL.\n");
        }
    }

    private void updateBugStoryPoints() {
        try {
            System.out.print("Enter Bug ID: ");
            int id = Integer.parseInt(scanner.nextLine());

            System.out.print("New Story Points: ");
            int newPoints = Integer.parseInt(scanner.nextLine());

            if (newPoints < 0) {
                System.out.println("\nStory Points must be a positive number.\n");
                return;
            }

            boolean updated = tracker.updateBugStoryPoints(id, newPoints);
            if (updated) {
                System.out.println("\n Story Points updated successfully.\n");
            } else {
                System.out.println("\n Bug not found.\n");
            }

        } catch (NumberFormatException e) {
            System.out.println("\nInvalid input. Story Points and ID must be whole numbers.\n");
        }
    }

    private void addAttachmentToBug() {
        try {
            System.out.print("Enter Bug ID to attach file: ");
            int id = Integer.parseInt(scanner.nextLine());

            List<Bug> bugs = tracker.getAllBugs();
            for (Bug bug : bugs) {
                if (bug.getId() == id) {
                    System.out.print("Enter full path to the file you want to attach: ");
                    String sourcePath = scanner.nextLine();
                    File sourceFile = new File(sourcePath);

                    if (!sourceFile.exists() || !sourceFile.isFile()) {
                        System.out.println("\nFile not found or invalid path.\n");
                        return;
                    }

                    String attachmentDir = "attachments/bug_" + bug.getId();
                    File attachmentFolder = new File(attachmentDir);
                    if (!attachmentFolder.exists()) {
                        attachmentFolder.mkdirs();
                    }

                    File destinationFile = new File(attachmentFolder, sourceFile.getName());
                    try {
                        Files.copy(
                                sourceFile.toPath(),
                                destinationFile.toPath(),
                                StandardCopyOption.REPLACE_EXISTING);

                        bug.addAttachment(destinationFile.getPath());
                        System.out.println("\n Attachment saved to: " + destinationFile.getPath() + "\n");
                    } catch (IOException e) {
                        System.out.println("\nError saving file: " + e.getMessage() + "\n");
                    }
                    return;
                }
            }

            System.out.println("\n Bug not found.\n");

        } catch (NumberFormatException e) {
            System.out.println("\nInvalid ID. Must be an integer.\n");
        }
    }

    private void viewBugDetails() {
        try {
            System.out.print("Enter Bug ID to view details: ");
            int id = Integer.parseInt(scanner.nextLine());

            List<Bug> bugs = tracker.getAllBugs();
            for (Bug bug : bugs) {
                if (bug.getId() == id) {
                    System.out.println("\n=========== BUG DETAILS ===========");
                    System.out.println("ID:           " + bug.getId());
                    System.out.println("Title:        " + bug.getTitle());
                    System.out.println("Description:  " + bug.getDescription());
                    System.out.println("Severity:     " + bug.getSeverity());
                    System.out.println("Status:       " + bug.getStatus());
                    System.out.println("Story Points: " + bug.getStoryPoints());
                    System.out.println("Reporter:     " + bug.getReporter());
                    System.out.println("Attachments:");
                    if (bug.getAttachments().isEmpty()) {
                        System.out.println("  - No attachments.");
                    } else {
                        for (String attachment : bug.getAttachments()) {
                            System.out.println("  - " + attachment);
                        }
                    }
                    System.out.println("===================================\n");
                    return;
                }
            }

            System.out.println("\n Bug not found.\n");

        } catch (NumberFormatException e) {
            System.out.println("\nInvalid ID. Must be an integer.\n");
        }
    }

    private void deleteBug() {
        try {
            System.out.print("Enter Bug ID to delete: ");
            int id = Integer.parseInt(scanner.nextLine());

            List<Bug> bugs = tracker.getAllBugs();
            for (Bug bug : bugs) {
                if (bug.getId() == id) {
                    System.out.print("Are you sure you want to delete bug #" + id + " and its attachments? (Y/N): ");
                    String confirm = scanner.nextLine().trim().toUpperCase();

                    if (!confirm.equals("Y")) {
                        System.out.println("\nDeletion cancelled.\n");
                        return;
                    }

                    boolean deleted = tracker.deleteBug(id);
                    if (deleted) {
                        System.out.println("\n Bug deleted successfully.\n");
                    } else {
                        System.out.println("\n Failed to delete bug.\n");
                    }
                    return;
                }
            }

            System.out.println("\n Bug not found.\n");

        } catch (NumberFormatException e) {
            System.out.println("\nInvalid input. ID must be an integer.\n");
        }
    }
}
