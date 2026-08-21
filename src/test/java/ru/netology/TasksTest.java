package ru.netology;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class TasksTest {

    @Test
    public void matchesSimpleTaskTestTrue() {
        SimpleTask simpleTask = new SimpleTask(5, "Test");
        String query = "Test";
        boolean expected  = true;
        boolean actual = simpleTask.matches(query);
        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void matchesSimpleTaskTestFalse() {
        SimpleTask simpleTask = new SimpleTask(5, "Test");
        String query = "Testing";
        boolean expected  = false;
        boolean actual = simpleTask.matches(query);
        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void matchesEpicTestTrue() {
        String[] subTasks = { "Add", "Bit", "Cool" };
        Epic epic = new Epic(5, subTasks);
        String query = "Cool";
        boolean expected  = true;
        boolean actual = epic.matches(query);
        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void matchesEpicTestFalse() {
        String[] subTasks = { "Add", "Bit", "Cool" };
        Epic epic = new Epic(5, subTasks);
        String query = "Doom";
        boolean expected  = false;
        boolean actual = epic.matches(query);
        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void matchesMeetingTestTrueTopic() {
        Meeting meeting = new Meeting(5, "Yes", "Not", "Start");
        String query = "Yes";
        boolean expected  = true;
        boolean actual = meeting.matches(query);
        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void matchesMeetingTestTrueProject() {
        Meeting meeting = new Meeting(5, "Yes", "Not", "Start");
        String query = "Not";
        boolean expected  = true;
        boolean actual = meeting.matches(query);
        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void matchesMeetingTestFalse() {
        Meeting meeting = new Meeting(5, "Yes", "Not", "Start");
        String query = "Nothing";
        boolean expected  = false;
        boolean actual = meeting.matches(query);
        Assertions.assertEquals(expected, actual);
    }
}
