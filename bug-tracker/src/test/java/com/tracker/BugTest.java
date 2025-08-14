package com.tracker;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;
import java.util.stream.Stream;

import org.junit.jupiter.api.*;
import org.junit.jupiter.api.MethodOrderer.OrderAnnotation;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.*;

@TestMethodOrder(OrderAnnotation.class)
@DisplayName("Bug Unit Tests")
public class BugTest {

    @BeforeAll
    static void initAll() {
        System.out.println("Starting Bug tests...");
    }

    @AfterAll
    static void tearDownAll() {
        System.out.println("All Bug tests completed.");
    }

    @Test
    @Tag("smoke")
    @Order(1)
    @DisplayName("Bug creation initializes correctly")
    void bugCreationShouldInitializeCorrectly() {
        Bug bug = new Bug("Login Error", "Null pointer on login", BugSeverity.HIGH, "qauser", 5);
        assertEquals("Login Error", bug.getTitle());
        assertEquals("Null pointer on login", bug.getDescription());
        assertEquals(BugSeverity.HIGH, bug.getSeverity());
        assertEquals(BugStatus.NEW, bug.getStatus());
        assertEquals("qauser", bug.getReporter());
        assertEquals(5, bug.getStoryPoints());
    }

    @Test
    @Tag("regression")
    @Order(2)
    @DisplayName("Bug status can be updated")
    void shouldAllowUpdatingStatus() {
        Bug bug = new Bug("UI glitch", "Button misaligned", BugSeverity.LOW, "tester", 2);
        bug.setStatus(BugStatus.RESOLVED);
        assertEquals(BugStatus.RESOLVED, bug.getStatus());
    }

    @Test
    @Tag("regression")
    @Order(3)
    @DisplayName("Bug supports adding attachments")
    void shouldAllowAddingAttachments() {
        Bug bug = new Bug("Attachment test", "Testing addAttachment", BugSeverity.MEDIUM, "test", 3);
        bug.addAttachment("attachments/bug_1/error.png");
        List<String> attachments = bug.getAttachments();
        assertFalse(attachments.isEmpty());
        assertEquals("attachments/bug_1/error.png", attachments.get(0));
    }

    @ParameterizedTest
    @Order(4)
    @Tag("regression")
    @DisplayName("Bug creation using CSV data")
    @CsvFileSource(resources = "/bugs.csv", numLinesToSkip = 1)
    void shouldCreateBugsFromCsv(String title, String description, BugSeverity severity, int storyPoints) {
        Bug bug = new Bug(title, description, severity, "tester", storyPoints);
        assertEquals(title, bug.getTitle());
        assertEquals(description, bug.getDescription());
        assertEquals(severity, bug.getSeverity());
        assertEquals(storyPoints, bug.getStoryPoints());
    }

    @ParameterizedTest
    @Order(5)
    @Tag("regression")
    @DisplayName("Bug creation using MethodSource data")
    @MethodSource("provideBugData")
    void shouldCreateBugWithMethodSource(String title, String description, BugSeverity severity, int points) {
        Bug bug = new Bug(title, description, severity, "qauser", points);
        assertNotNull(bug);
        assertEquals(title, bug.getTitle());
    }

    static Stream<Arguments> provideBugData() {
        return Stream.of(
                Arguments.of("Crash", "App crashes randomly", BugSeverity.CRITICAL, 8),
                Arguments.of("Typo", "Text misaligned", BugSeverity.LOW, 2));
    }

    @ParameterizedTest
    @Order(6)
    @Tag("regression")
    @DisplayName("Should throw exception for invalid title or reporter")
    @MethodSource("invalidTitleOrReporterProvider")
    void shouldThrowForInvalidTitleOrReporter(String title, String reporter) {
        assertThrows(IllegalArgumentException.class, () -> {
            new Bug(title, "desc", BugSeverity.MEDIUM, reporter, 3);
        });
    }

    static Stream<Arguments> invalidTitleOrReporterProvider() {
        return Stream.of(
                Arguments.of(null, "qa"),
                Arguments.of(" ", "qa"),
                Arguments.of("Bug A", null),
                Arguments.of("Bug B", "   "));
    }
}
