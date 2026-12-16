package studyplanner;

/**
 * An assignment. It is a Task that also has points.
 *
 * @author Varun Pannala
 *
 */
public class Assignment extends Task
{
	// Name used in toString and the save file
	public static final String TYPE = "Assignment";

	private int points;

	// Creates an assignment; throws an exception if points <= 0
	public Assignment(String title, String course, String dueDate,
			int priority, int points)
	{
		super(title, course, dueDate, priority);

		if (points <= 0)
		{
			throw new IllegalArgumentException("Invalid arguments");
		}

		this.points = points;
	}

	// Returns "Assignment"
	public String getType()
	{
		return TYPE;
	}

	// Returns the task info plus the points
	public String toString()
	{
		return super.toString() + ", Points: " + points;
	}

	// Returns the save file line plus the points
	public String toFileString()
	{
		return super.toFileString() + DELIMITER + points;
	}
}
