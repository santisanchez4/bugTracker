package com.tracker;

import org.junit.jupiter.api.*;
import org.junit.jupiter.api.MethodOrderer.OrderAnnotation;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullAndEmptySource;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@TestMethodOrder(OrderAnnotation.class)
public class BugTrackerTest {

    private static BugTracker tracker;

    @BeforeAll
    static void setupAll() {
        tracker = new BugTracker();
        System.out.println("Starting BugTracker tests...");
    }

    @AfterAll
    static void tearDownAll() {
        System.out.println("BugTracker tests completed.");
    }

    @Test
    @Order(1)
    @Tag("smoke")
    @DisplayName("Should add a bug successfully")
    void shouldAddBugSuccessfully() {
        Bug bug = new Bug("Crash", "App crashes", BugSeverity.CRITICAL, "qa", 5);
        tracker.addBug(bug);
        List<Bug> bugs = tracker.getAllBugs();
        assertTrue(bugs.contains(bug));
    }

    @Test
    @Order(2)
    @Tag("regression")
    @DisplayName("Should update bug status by ID")
    void shouldUpdateBugStatusById() {
        Bug bug = new Bug("Login Issue", "Cannot login", BugSeverity.HIGH, "qa", 3);
        tracker.addBug(bug);

        boolean updated = tracker.updateBugStatus(bug.getId(), BugStatus.RESOLVED);
        assertTrue(updated);
        assertEquals(BugStatus.RESOLVED, bug.getStatus());
    }

    @Test
    @Order(3)
    @Tag("regression")
    @DisplayName("Should search bugs by status")
    void shouldSearchBugsByStatus() {
        Bug newBug = new Bug("UI", "Misaligned button", BugSeverity.MEDIUM, "dev", 2);
        tracker.addBug(newBug);

        List<Bug> result = tracker.searchByStatus(BugStatus.NEW);
        assertTrue(result.contains(newBug));
    }

    @Test
    @Order(4)
    @Tag("regression")
    @DisplayName("Should delete a bug and return true")
    void shouldDeleteBugAndReturnTrue() {
        Bug bug = new Bug("Remove", "To be deleted", BugSeverity.LOW, "dev", 1);
        tracker.addBug(bug);
        boolean deleted = tracker.deleteBug(bug.getId());
        assertTrue(deleted);
        assertFalse(tracker.getAllBugs().contains(bug));
    }

    @Test
    @Order(5)
    @Tag("regression")
    @DisplayName("Should return false if bug ID does not exist")
    void shouldReturnFalseIfBugIdDoesNotExist() {
        boolean deleted = tracker.deleteBug(999); // Nonexistent ID
        assertFalse(deleted);
    }

    @ParameterizedTest
    @NullAndEmptySource
    @Order(6)
    @Tag("regression")
    @DisplayName("Should throw exception for null or empty reporter")
    void shouldNotAllowNullOrEmptyReporter(String invalidReporter) {
        assertThrows(IllegalArgumentException.class, () -> {
            Bug bug = new Bug("Title", "desc", BugSeverity.LOW, invalidReporter, 1);
            tracker.addBug(bug);
        });
    }
}
