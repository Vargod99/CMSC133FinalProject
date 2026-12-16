package studyplanner;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Scanner;

/**
 * Keeps all the tasks in an ArrayList. No two tasks have the same title.
 *
 */
public class StudyPlanner
{
	// Returned when a task isn't found
	private static final int NOT_FOUND = -1;

	// Used to turn a fraction into a percent
	private static final int PERCENT = 100;

	// Every save file line has this many fields
	private static final int FIELDS_PER_LINE = 7;

	private ArrayList<Task> tasks;

	// Creates an empty planner
	public StudyPlanner()
	{
		tasks = new ArrayList<Task>();
	}

	// Adds an assignment; false if invalid or the title is taken
	public boolean addAssignment(String title, String course, String dueDate,
			int priority, int points)
	{
		boolean added = false;

		try
		{
			added = addTask(new Assignment(title, course, dueDate, priority,
					points));
		}
		catch (IllegalArgumentException e)
		{
			// Bad values, so nothing is added
		}

		return added;
	}

	// Adds an exam; false if invalid or the title is taken
	public boolean addExam(String title, String course, String examDate,
			int priority, String location)
	{
		boolean added = false;

		try
		{
			added = addTask(new Exam(title, course, examDate, priority,
					location));
		}
		catch (IllegalArgumentException e)
		{
			// Bad values, so nothing is added
		}

		return added;
	}

	// Returns every task, one per line
	public String toString()
	{
		String info = "";

		for (Task task : tasks)
		{
			info += task + "\n";
		}

		return info;
	}

	// Returns where the task with this title is, or -1
	public int findTask(String title)
	{
		int index = NOT_FOUND;

		for (int i = 0; i < tasks.size() && index == NOT_FOUND; i++)
		{
			if (tasks.get(i).getTitle().equalsIgnoreCase(title.trim()))
			{
				index = i;
			}
		}

		return index;
	}

	// Removes the task; false if not found
	public boolean removeTask(String title)
	{
		int index = findTask(title);

		if (index != NOT_FOUND)
		{
			tasks.remove(index);
		}

		return index != NOT_FOUND;
	}

	// Marks the task complete; false if not found
	public boolean markComplete(String title)
	{
		int index = findTask(title);

		if (index != NOT_FOUND)
		{
			tasks.get(index).markComplete();
		}

		return index != NOT_FOUND;
	}

	// Changes a due date; false if not found or the date is invalid
	public boolean editDueDate(String title, String newDueDate)
	{
		int index = findTask(title);
		boolean edited = false;

		if (index != NOT_FOUND)
		{
			try
			{
				tasks.get(index).setDueDate(newDueDate);
				edited = true;
			}
			catch (IllegalArgumentException e)
			{
				// Bad date, so nothing is changed
			}
		}

		return edited;
	}

	// Returns the overdue tasks, one per line
	public String getOverdueTasks(String today)
	{
		String info = "";

		for (Task task : tasks)
		{
			if (task.isOverdue(today))
			{
				info += task + "\n";
			}
		}

		return info;
	}

	// Returns how many tasks are not complete
	public int countIncompleteTasks()
	{
		return countIncompleteFrom(0);
	}

	// Recursion: counts incomplete tasks from index to the end
	private int countIncompleteFrom(int index)
	{
		int count = 0;

		// Base case: past the end, so the count stays 0
		if (index < tasks.size())
		{
			if (!tasks.get(index).isComplete())
			{
				count = 1;
			}

			// Recursive case: add the count for the rest of the list
			count += countIncompleteFrom(index + 1);
		}

		return count;
	}

	// Returns something like "Completed 2 of 5 tasks (40%), 3 remaining"
	public String getProgressReport()
	{
		int remaining = countIncompleteTasks();
		int completed = tasks.size() - remaining;
		int percent = 0;

		// Can't divide by zero when there are no tasks
		if (!tasks.isEmpty())
		{
			percent = completed * PERCENT / tasks.size();
		}

		return "Completed " + completed + " of " + tasks.size() + " tasks ("
				+ percent + "%), " + remaining + " remaining";
	}

	// Writes every task to the file; false if it fails
	public boolean saveTasks(String filename)
	{
		boolean saved = false;

		try
		{
			PrintWriter writer = new PrintWriter(filename);

			for (Task task : tasks)
			{
				writer.println(task.toFileString());
			}

			writer.close();
			saved = true;
		}
		catch (FileNotFoundException e)
		{
			System.err.println("File could not be written");
		}

		return saved;
	}

	// Adds the tasks from the file; false if it can't be opened
	public boolean loadTasks(String filename)
	{
		boolean loaded = false;

		try
		{
			Scanner fileScanner = new Scanner(new File(filename));

			while (fileScanner.hasNextLine())
			{
				String line = fileScanner.nextLine();

				if (!line.isBlank())
				{
					loadLine(line);
				}
			}

			fileScanner.close();
			loaded = true;
		}
		catch (FileNotFoundException e)
		{
			System.err.println("File could not be opened");
		}

		return loaded;
	}

	// Adds the task if the title isn't taken
	private boolean addTask(Task task)
	{
		boolean isNewTitle = findTask(task.getTitle()) == NOT_FOUND;

		if (isNewTitle)
		{
			tasks.add(task);
		}

		return isNewTitle;
	}

	// Turns one save file line back into a task and adds it
	private void loadLine(String line)
	{
		// type;title;course;date;priority;completed;points or location
		String[] fields = line.split(Task.DELIMITER);
		Task task = null;

		try
		{
			if (fields.length == FIELDS_PER_LINE)
			{
				int priority = Integer.parseInt(fields[4].trim());

				if (fields[0].equals(Assignment.TYPE))
				{
					task = new Assignment(fields[1], fields[2], fields[3],
							priority, Integer.parseInt(fields[6].trim()));
				}
				else if (fields[0].equals(Exam.TYPE))
				{
					task = new Exam(fields[1], fields[2], fields[3], priority,
							fields[6]);
				}
			}
		}
		catch (IllegalArgumentException e)
		{
			task = null;
		}

		// Skips bad lines and titles that are taken
		if (task == null || !addTask(task))
		{
			System.err.println("loadTasks: Skipping line: " + line);
		}
		else if (fields[5].trim().equals("true"))
		{
			task.markComplete();
		}
	}
}
