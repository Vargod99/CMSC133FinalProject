package studyplanner;

/**
 * Things every task in the planner can do.
 *
 */
public interface Plannable
{
	// Returns true if not complete and due before today
	public boolean isOverdue(String today);

	// Marks it complete
	public void markComplete();

	// Returns true if it is complete
	public boolean isComplete();

	// Returns one line for the save file
	public String toFileString();
}
