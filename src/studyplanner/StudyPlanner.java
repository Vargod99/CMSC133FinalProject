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
	//Returned when a task isn't found
	private static final int NOT_FOUND = -1;

	//Used to turn a fraction into a percent
	private static final int PERCENT = 100;

	//Every save file line has this many fields
	private static final int FIELDS_PER_LINE = 7;

	private ArrayList<Task> tasks;

	//Creates an empty planner
	public StudyPlanner()
	{
		tasks = new ArrayList<Task>();
	}

	//Adds an assignment and returns false if invalid or the title is taken
	public boolean addAssignment(String title, String course, String dueDate,
			int priority, int points)
	{
		boolean added = false;

		try
		{
			//Makes the assignment and adds it if the title is new
			added = addTask(new Assignment(title, course, dueDate, priority, points));
		}
		catch (IllegalArgumentException e)
		{
			//Catches error and doesn't add anything
		}

		return added;
	}

	//Adds an exam and returns false if invalid or the title is taken
	public boolean addExam(String title, String course, String examDate,
			int priority, String location)
	{
		boolean added = false;

		try
		{
			//Makes the exam and adds it if the title is new
			added = addTask(new Exam(title, course, examDate, priority,
					location));
		}
		catch (IllegalArgumentException e)
		{
			//Catches error and doesn't add anything
		}

		return added;
	}

	//Returns every task, one per line
	public String toString()
	{
		String info = "";

		//Adds each task on its own line
		for (Task task : tasks)
		{
			info += task + "\n";
		}

		return info;
	}

	//Returns where the task with this title is, or -1
	public int findTask(String title)
	{
		int index = NOT_FOUND;

		//Stops looking once the task is found
		for (int i = 0; i < tasks.size() && index == NOT_FOUND; i++)
		{
			//Ignores capital letters and extra spaces
			if (tasks.get(i).getTitle().equalsIgnoreCase(title.trim()))
			{
				index = i;
			}
		}

		return index;
	}

	//Removes the task and returns false if not found
	public boolean removeTask(String title)
	{
		int index = findTask(title);

		if (index != NOT_FOUND)
		{
			tasks.remove(index);
		}

		return index != NOT_FOUND;
	}

	//Marks the task complete and returns false if not found
	public boolean markComplete(String title)
	{
		int index = findTask(title);

		if (index != NOT_FOUND)
		{
			tasks.get(index).markComplete();
		}

		return index != NOT_FOUND;
	}

	//Changes a due date and returns false if not found or the date is invalid
	public boolean editDueDate(String title, String newDueDate)
	{
		int index = findTask(title);
		boolean edited = false;

		//Only changes the date if the task was found
		if (index != NOT_FOUND)
		{
			try
			{
				//Throws an exception if the new date is bad
				tasks.get(index).setDueDate(newDueDate);
				edited = true;
			}
			catch (IllegalArgumentException e)
			{
				//Bad date, so nothing is changed
			}
		}

		return edited;
	}

	//Returns the overdue tasks per line
	public String getOverdueTasks(String today)
	{
		//Throws exception if today's date is invalid
		Task.dateToNumber(today);
		
		String info = "";

		//Adds only the tasks that are overdue
		for (Task task : tasks)
		{
			if (task.isOverdue(today))
			{
				info += task + "\n";
			}
		}

		return info;
	}

	//Returns how many tasks are not complete
	public int countIncompleteTasks()
	{
		return countIncompleteFrom(0);
	}

	//Recursion: counts incomplete tasks from index given to the end
	private int countIncompleteFrom(int index)
	{
		int count = 0;

		//Base case
		if (index < tasks.size())
		{
			//Counts this task if it isn't done
			if (!tasks.get(index).isComplete())
			{
				count = 1;
			}

			//Recursive case: add the count for the rest of the list
			count += countIncompleteFrom(index + 1);
		}

		return count;
	}

	//Returns format like "Completed 2 of 5 tasks (40%), 3 remaining"
	public String getProgressReport()
	{
		//Finds how many tasks are left and how many are done
		int remaining = countIncompleteTasks();
		int completed = tasks.size() - remaining;
		int percent = 0;

		//Can't divide by zero when there no tasks are there
		if (!tasks.isEmpty())
		{
			percent = completed * PERCENT / tasks.size();
		}

		return "Completed " + completed + " of " + tasks.size() + " tasks ("
				+ percent + "%), " + remaining + " remaining";
	}

	//Writes every task to the file and returns false if not possible
	public boolean saveTasks(String filename)
	{
		boolean saved = false;

		try
		{
			//Opens the file for writing
			PrintWriter writer = new PrintWriter(filename);

			//Writes one line for each task
			for (Task task : tasks)
			{
				writer.println(task.toFileString());
			}

			//Closing the file saves what was written
			writer.close();
			saved = true;
		}
		catch (FileNotFoundException e)
		{
			System.err.println("File could not be written");
		}

		return saved;
	}

	//Adds the tasks from the file; false if it can't be opened
	public boolean loadTasks(String filename)
	{
		boolean loaded = false;

		try
		{
			//Opens the file for reading
			Scanner fileScanner = new Scanner(new File(filename));

			//Reads the file one line at a time
			while (fileScanner.hasNextLine())
			{
				String line = fileScanner.nextLine();

				//Skips empty lines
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

	//Adds the task if the title isn't taken
	private boolean addTask(Task task)
	{
		//True if no task has this title yet
		boolean isNewTitle = findTask(task.getTitle()) == NOT_FOUND;

		if (isNewTitle)
		{
			tasks.add(task);
		}

		return isNewTitle;
	}

	//Turns one save file line back into a task and adds it
	private void loadLine(String line)
	{
		//Splits the line into its apporiate fields
		String[] fields = line.split(Task.DELIMITER);

		//Stays null if the line is invalid
		Task task = null;

		try
		{
			//Only makes a task if all 7 fields are there
			if (fields.length == FIELDS_PER_LINE)
			{
				//Turns the priority into a number
				int priority = Integer.parseInt(fields[4].trim());

				//The first field says which kind of task it is
				if (fields[0].equals(Assignment.TYPE))
				{
					//Last field is the points
					task = new Assignment(fields[1], fields[2], fields[3],
							priority, Integer.parseInt(fields[6].trim()));
				}
				else if (fields[0].equals(Exam.TYPE))
				{
					//Last field is the location
					task = new Exam(fields[1], fields[2], fields[3], priority, 
							fields[6]);
				}
			}
		}
		catch (IllegalArgumentException e)
		{
			//Bad number or bad value, so no task is made
			task = null;
		}

		//Skips bad lines and titles that are taken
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
