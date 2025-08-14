package com.tracker.suite;

import org.junit.platform.suite.api.SelectClasses;
import org.junit.platform.suite.api.Suite;

import com.tracker.BugTest;
import com.tracker.BugTrackerTest;

@Suite
@SelectClasses({
                BugTest.class,
                BugTrackerTest.class
})
public class AllTestsSuite {
}
