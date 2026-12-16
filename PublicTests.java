package tests;

import static org.junit.Assert.*;

import studyplanner.*;

/**
 * Public tests for the main features.
 *
 * @author Varun Pannala
 *
 */
public class PublicTests
{
	// Every test uses the same "today" so results never change
	private static final String TODAY = "12/15/2026";

	@org.junit.Test
	public void pub01AssignmentToString()
	{
		String testName = new Object() {
		}.getClass().getEnclosingMethod().getName();
		String answer = "";

		Assignment assignment = new Assignment("Project 5", "CMSC131",
				"12/17/2026", 1, 100);
		answer += assignment;

		assertTrue(TestingSupport.isResultCorrect(testName, answer));
	}

	@org.junit.Test
	public void pub02ExamToString()
	{
		String testName = new Object() {
		}.getClass().getEnclosingMethod().getName();
		String answer = "";

		Exam exam = new Exam("Final Exam", "MATH140", "12/19/2026", 2,
				"ESJ 0202");
		answer += exam;

		assertTrue(TestingSupport.isResultCorrect(testName, answer));
	}

	@org.junit.Test
	public void pub03IsOverdue()
	{
		Assignment past = new Assignment("Lab 9", "CMSC131", "12/12/2026", 3,
				20);
		Assignment dueToday = new Assignment("Quiz", "CMSC131", "12/15/2026",
				2, 10);
		Assignment nextYear = new Assignment("Essay", "ENGL101", "1/5/2027",
				2, 50);

		assertTrue(past.isOverdue(TODAY));
		assertFalse(dueToday.isOverdue(TODAY));
		assertFalse(nextYear.isOverdue(TODAY));

		// A completed task is never overdue
		past.markComplete();
		assertFalse(past.isOverdue(TODAY));
	}

	@org.junit.Test
	public void pub04AddCompleteAndProgress()
	{
		String testName = new Object() {
		}.getClass().getEnclosingMethod().getName();
		String answer = "";

		StudyPlanner planner = new StudyPlanner();
		planner.addAssignment("Project 5", "CMSC131", "12/17/2026", 1, 100);
		planner.addAssignment("Lab 9", "CMSC131", "12/12/2026", 3, 20);
		planner.addExam("Final Exam", "MATH140", "12/19/2026", 2,
				"ESJ 0202");
		planner.markComplete("Lab 9");

		answer += planner;
		answer += planner.getProgressReport() + "\n";
		answer += "Incomplete: " + planner.countIncompleteTasks() + "\n";

		assertTrue(TestingSupport.isResultCorrect(testName, answer));
	}
}
