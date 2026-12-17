package studyplanner;

/**
 *A specific kind of Task(Assigment) that also has points.
 *
 */
public class Assignment extends Task
{
	//Name used in toString and the save file
	public static final String TYPE = "Assignment";
	private int points;

	//Creates an assignment and throws an exception if points <= 0
	public Assignment(String title, String course, String dueDate, int priority, 
			int points)
	{
		//Task checks the title, course, date and priority
		super(title, course, dueDate, priority);

		//Points must be more than 0
		if (points <= 0)
		{
			throw new IllegalArgumentException("Invalid arguments");
		}

		this.points = points;
	}

	//Returns "Assignment"
	public String getType()
	{
		return TYPE;
	}

	//Returns the task info plus the points
	public String toString()
	{
		return super.toString() + ", Points: " + points;
	}

	//Returns the save file line plus the points
	public String toFileString()
	{
		return super.toFileString() + DELIMITER + points;
	}
}
