package tests;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

/**
 * Compares a test's output with its file in the expectedResults folder.
 *
 * @author Varun Pannala
 *
 */
public class TestingSupport
{
	// Folder with the expected output of each test
	private static final String RESULTS_FOLDER = "expectedResults/";

	// Returns true if the result matches the expected file
	public static boolean isResultCorrect(String testName, String result)
	{
		String expected = readFile(RESULTS_FOLDER + testName + ".txt");
		boolean correct = expected.trim().equals(result.trim());

		// Prints both so the difference is easy to see
		if (!correct)
		{
			System.out.println("***** " + testName + " *****");
			System.out.println("Expected:\n" + expected);
			System.out.println("Actual:\n" + result);
		}

		return correct;
	}

	// Returns the text in a file
	private static String readFile(String filename)
	{
		String text = "";

		try
		{
			Scanner fileScanner = new Scanner(new File(filename));

			while (fileScanner.hasNextLine())
			{
				text += fileScanner.nextLine() + "\n";
			}

			fileScanner.close();
		}
		catch (FileNotFoundException e)
		{
			System.err.println("Could not open " + filename);
		}

		return text;
	}
}
