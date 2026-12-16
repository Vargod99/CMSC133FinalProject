package tests;

import static org.junit.Assert.*;

import studyplanner.*;

/**
 * Release tests for edge cases and bad input.
 *
 * @author Varun Pannala
 *
 */
public class ReleaseTests
{
	@org.junit.Test
	public void rel01InvalidDate()
	{
		String testName = new Object() {
		}.getClass().getEnclosingMethod().getName();
		String answer = "";

		// There is no 13th month
		StudyPlanner planner = new StudyPlanner();
		answer += "Added: " + planner.addAssignment("HW 1", "CMSC131",
				"13/01/2026", 1, 10) + "\n";
		answer += planner;

		assertTrue(TestingSupport.isResultCorrect(testName, answer));
	}

	@org.junit.Test
	public void rel02EditDueDate()
	{
		String testName = new Object() {
		}.getClass().getEnclosingMethod().getName();
		String answer = "";

		StudyPlanner planner = new StudyPlanner();
		planner.addAssignment("Project 5", "CMSC131", "12/17/2026", 1, 100);

		answer += "Bad date: " + planner.editDueDate("Project 5",
				"13/01/2026") + "\n";
		answer += "Missing task: " + planner.editDueDate("Lab 9",
				"12/21/2026") + "\n";
		answer += "Good date: " + planner.editDueDate("project 5",
				"12/21/2026") + "\n";
		answer += planner;

		assertTrue(TestingSupport.isResultCorrect(testName, answer));
	}

	@org.junit.Test
	public void rel03SaveThenLoad()
	{
		String testName = new Object() {
		}.getClass().getEnclosingMethod().getName();
		String answer = "", filename = "testSaveFile.txt";

		StudyPlanner planner = new StudyPlanner();
		planner.addAssignment("Project 5", "CMSC131", "12/17/2026", 1, 100);
		planner.addExam("Final Exam", "MATH140", "12/19/2026", 2,
				"ESJ 0202");
		planner.markComplete("Project 5");
		planner.saveTasks(filename);

		StudyPlanner loadedPlanner = new StudyPlanner();
		loadedPlanner.loadTasks(filename);
		answer += loadedPlanner;

		new java.io.File(filename).delete();
		assertTrue(TestingSupport.isResultCorrect(testName, answer));
	}

	@org.junit.Test
	public void rel04LoadMissingFile()
	{
		String testName = new Object() {
		}.getClass().getEnclosingMethod().getName();
		String answer = "";

		StudyPlanner planner = new StudyPlanner();
		answer += "Loaded: " + planner.loadTasks("fileThatDoesNotExist.txt")
				+ "\n";
		answer += planner.getProgressReport() + "\n";

		assertTrue(TestingSupport.isResultCorrect(testName, answer));
	}
}
