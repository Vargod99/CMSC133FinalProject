package studyplanner;

/**
 * An exam. It is a Task that also has a location.
 * 
 */
public class Exam extends Task
{
	//Name used in toString and the save file
	public static final String TYPE = "Exam";

	private String location;

	//Creates an exam and throws an exception if the location is invalid
	public Exam(String title, String course, String examDate, int priority,
			String location)
	{
		//Task checks the title, course, date and priority
		super(title, course, examDate, priority);

		//Location can't be blank
		if (!isValidText(location))
		{
			throw new IllegalArgumentException("Invalid arguments");
		}

		this.location = location.trim();
	}

	//Returns "Exam"
	public String getType()
	{
		return TYPE;
	}

	//Returns the task info plus the location
	public String toString()
	{
		return super.toString() + ", Location: " + location;
	}

	//Returns the save file line plus the location
	public String toFileString()
	{
		return super.toFileString() + DELIMITER + location;
	}
}
