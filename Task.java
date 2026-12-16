package studyplanner;

/**
 * A task for a course. Superclass of Assignment and Exam.
 *
 * @author Varun Pannala
 *
 */
public class Task implements Plannable
{
	// Priority goes from 1 (high) to 3 (low)
	private static final int HIGH_PRIORITY = 1;
	private static final int LOW_PRIORITY = 3;

	// Goes between the fields in the save file. Got the idea from Recursion Project
	public static final String DELIMITER = ";";

	// Used to check a date like 12/18/2026
	private static final int DATE_PARTS = 3;
	private static final int MONTHS_PER_YEAR = 12;
	private static final int MAX_DAYS = 31;

	// Used to turn formal date into numbers
	private static final int YEAR_PLACE = 10000;
	private static final int MONTH_PLACE = 100;

	private String title, course, dueDate;
	private int priority;
	private boolean completed;

	// Creates a task and throws an exception if anything is invalid
	public Task(String title, String course, String dueDate, int priority)
	{
		if (!isValidText(title) || !isValidText(course)
				|| priority < HIGH_PRIORITY || priority > LOW_PRIORITY)
		{
			throw new IllegalArgumentException("Invalid arguments");
		}

		// Throws an exception if the date is invalid
		dateToNumber(dueDate);

		this.title = title.trim();
		this.course = course.trim();
		this.dueDate = dueDate.trim();
		this.priority = priority;
	}

	// Returns "Task"
	public String getType()
	{
		return "Task";
	}

	// Returns the task as one line of text
	public String toString()
	{
		String status = "Incomplete";

		if (completed)
		{
			status = "Complete";
		}

		return "[" + getType() + "] " + title + " (" + course + ") - Due: "
				+ dueDate + ", Priority: " + priority + ", " + status;
	}

	// Returns the fields separated by the delimiter
	public String toFileString()
	{
		return getType() + DELIMITER + title + DELIMITER + course + DELIMITER
				+ dueDate + DELIMITER + priority + DELIMITER + completed;
	}

	// Returns the title
	public String getTitle()
	{
		return title;
	}

	// Returns true if complete
	public boolean isComplete()
	{
		return completed;
	}

	// Marks the task complete
	public void markComplete()
	{
		completed = true;
	}

	// Changes the due date; throws an exception if invalid
	public void setDueDate(String newDueDate)
	{
		dateToNumber(newDueDate);
		dueDate = newDueDate.trim();
	}

	// Returns true if not complete and due before today
	public boolean isOverdue(String today)
	{
		return !completed && dateToNumber(dueDate) < dateToNumber(today);
	}

	// Returns true if the text isn't null, blank, or using the delimiter
	public static boolean isValidText(String text)
	{
		return text != null && !text.isBlank() && !text.contains(DELIMITER);
	}

	// Turns MM/DD/YYYY into a number and throws an exception if invalid
	private static int dateToNumber(String date)
	{
		if (date == null)
		{
			throw new IllegalArgumentException("Invalid date");
		}

		String[] parts = date.trim().split("/");

		if (parts.length != DATE_PARTS)
		{
			throw new IllegalArgumentException("Invalid date");
		}

		int month = Integer.parseInt(parts[0]);
		int day = Integer.parseInt(parts[1]);
		int year = Integer.parseInt(parts[2]);

		if (month < 1 || month > MONTHS_PER_YEAR || day < 1 || day > MAX_DAYS)
		{
			throw new IllegalArgumentException("Invalid date");
		}

		// A later date gives  bigger number
		return year * YEAR_PLACE + month * MONTH_PLACE + day;
	}
}
