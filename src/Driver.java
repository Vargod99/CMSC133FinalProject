package studyplanner;

import java.util.Scanner;

/**
 *Driver for Study Planner
 *
 */
public class Driver
{
	//Menu options
	private static final int QUIT = 0;
	private static final int ADD_ASSIGNMENT = 1;
	private static final int ADD_EXAM = 2;
	private static final int VIEW_ALL = 3;
	private static final int VIEW_OVERDUE = 4;
	private static final int EDIT_DUE_DATE = 5;
	private static final int DELETE = 6;
	private static final int COMPLETE = 7;
	private static final int PROGRESS = 8;
	private static final int SAVE = 9;
	private static final int LOAD = 10;

	//File the planner is saved to and loaded from
	private static final String DATA_FILE = "studyPlannerData.txt";

	//Runs the menu until the user quits
	public static void main(String[] args)
	{
		Scanner input = new Scanner(System.in);
		StudyPlanner planner = new StudyPlanner();
		int choice = ADD_ASSIGNMENT;

		System.out.println("Welcome to the Student Study Planner!");

		//Keeps showing the menu until the user chooses to quit
		while (choice != QUIT)
		{
			printMenu();
			choice = readInt(input, "Enter your choice: ");
			handleChoice(choice, planner, input);
		}

		System.out.println("Thank you, Goodbye!");
		input.close();
	}

	//Prints the main menu
	private static void printMenu()
	{
		System.out.println("\n========== STUDY PLANNER ==========");
		System.out.println(ADD_ASSIGNMENT + ". Add an assignment");
		System.out.println(ADD_EXAM + ". Add an exam");
		System.out.println(VIEW_ALL + ". View all tasks");
		System.out.println(VIEW_OVERDUE + ". View overdue tasks");
		System.out.println(EDIT_DUE_DATE + ". Change a due date");
		System.out.println(DELETE + ". Delete a task");
		System.out.println(COMPLETE + ". Mark a task complete");
		System.out.println(PROGRESS + ". View progress");
		System.out.println(SAVE + ". Save tasks to " + DATA_FILE);
		System.out.println(LOAD + ". Load tasks from " + DATA_FILE);
		System.out.println(QUIT + ". Quit");
	}

	//Runs the action for the menu option the user picked
	private static void handleChoice(int choice, StudyPlanner planner,
			Scanner input)
	{
		//Checks which option was picked
		if (choice == ADD_ASSIGNMENT)
		{
			addAssignment(planner, input);
		}
		else if (choice == ADD_EXAM)
		{
			addExam(planner, input);
		}
		else if (choice == VIEW_ALL)
		{
			printList(planner.toString(), "You have no tasks yet.");
		}
		else if (choice == VIEW_OVERDUE)
		{
			viewOverdue(planner, input);
		}
		else if (choice == EDIT_DUE_DATE)
		{
			String title = readText(input, "Title of task to change: ");
			String newDate = readText(input, "New due date (MM/DD/YYYY): ");
			
			printResult(planner.editDueDate(title, newDate),
					"Due date changed.", "Task not found or date invalid.");
		}
		else if (choice == DELETE)
		{
			String title = readText(input, "Title of task to delete: ");
			printResult(planner.removeTask(title), "Task deleted.",
					"No task found with that title.");
		}
		else if (choice == COMPLETE)
		{
			String title = readText(input, "Title of task to complete: ");
			printResult(planner.markComplete(title), "Task marked complete.",
					"No task found with that title.");
		}
		else if (choice == PROGRESS)
		{
			System.out.println(planner.getProgressReport());
		}
		else if (choice == SAVE)
		{
			printResult(planner.saveTasks(DATA_FILE), "Tasks saved.",
					"Tasks could not be saved.");
		}
		else if (choice == LOAD)
		{
			printResult(planner.loadTasks(DATA_FILE), "Tasks loaded.",
					"Tasks could not be loaded.");
		}
		else if (choice != QUIT)
		{
			//Any number not on the menu
			System.out.println("That is not a menu option. Try again.");
		}
	}

	//Asks for today's date and prints the overdue tasks
	private static void viewOverdue(StudyPlanner planner, Scanner input)
	{
		String today = readText(input, "Today's date (MM/DD/YYYY): ");

		//An invalid date throws an exception instead of listing tasks
		try
		{
			printList(planner.getOverdueTasks(today), "Nothing overdue.");
		}
		catch (IllegalArgumentException e)
		{
			System.out.println("That date is not valid.");
		}
	}

	//Asks for assignment info and adds it to the planner
	private static void addAssignment(StudyPlanner planner, Scanner input)
	{
		//Asks for each value
		String title = readText(input, "Assignment title: ");
		String course = readText(input, "Course: ");
		String dueDate = readText(input, "Due date (MM/DD/YYYY): ");
		int priority = readInt(input, "Priority (1 = high, 3 = low): ");
		int points = readInt(input, "Points: ");

		//Tries to add it and says if it worked
		printResult(planner.addAssignment(title, course, dueDate, priority,
				points), "Assignment added.", "Assignment not added. Check "
				+ "the values or use a title that is not taken.");
	}

	//Asks for exam info and adds it to the planner
	private static void addExam(StudyPlanner planner, Scanner input)
	{
		//Asks for each value
		String title = readText(input, "Exam title: ");
		String course = readText(input, "Course: ");
		String examDate = readText(input, "Exam date (MM/DD/YYYY): ");
		int priority = readInt(input, "Priority ((1 = high) (3 = low)): ");
		String location = readText(input, "Location: ");

		//Tries to add it and says if it worked
		printResult(planner.addExam(title, course, examDate, priority,
				location), "Exam added.", "Exam not added. Check the values "
				+ "or use a title that is not taken.");
	}

	//Prints the list, or the message if the list is empty
	private static void printList(String list, String emptyMessage)
	{
		if (list.isEmpty())
		{
			System.out.println(emptyMessage);
		}
		else
		{
			System.out.print(list);
		}
	}

	//Prints the success or failure message
	private static void printResult(boolean success, String successMessage,
			String failureMessage)
	{
		if (success)
		{
			System.out.println(successMessage);
		}
		else
		{
			System.out.println(failureMessage);
		}
	}

	//Prints the prompt and returns the trimmed line typed
	private static String readText(Scanner input, String prompt)
	{
		System.out.print(prompt);
		return input.nextLine().trim();
	}

	//Keeps asking until the user types a whole number
	private static int readInt(Scanner input, String prompt)
	{
		int number = 0;
		boolean valid = false;

		//Repeats the prompt until the line can be turned into valid number
		while (!valid)
		{
			String line = readText(input, prompt);

			try
			{
				//Throws an exception if the line isn't a whole number
				number = Integer.parseInt(line);
				valid = true;
			}
			catch (NumberFormatException e)
			{
				//Loop keeps asking until valid is true
				System.out.println("Please enter a whole number.");
			}
		}

		return number;
	}
}
