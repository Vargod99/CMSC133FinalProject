# Student Study Planner 
Helps students organize their schedule and stay on top of tasks.
 Student Study Plan
 
 ## Overview

For my final project, I created a Student Study Planner that helps students organize their assignments and exams. Users can add, view, edit, delete, and complete tasks, check which tasks are overdue, track their progress, and save or load their tasks from a text file.

  ## How to Run

To run my program, download the code and open it in Eclipse or another Java IDE. Make sure to add JUnit 4 to the project path. To use the planner, run Driver.java in the src/studyplanner folder. To run the tests, run PublicTests.java and ReleaseTests.java in the src/tests folder as JUnit tests.

## Classes

Plannable: Interface I created that serves as the blueprint for every task. It requires each task to check if it is overdue, mark itself complete, report whether it is complete, and convert itself into a line for the save file.

Task: Class that implements  Plannable. It stores the title, course, due date, priority, and completion status of a task, checks that each value is valid, and checks if the task is overdue by turning dates into numbers that can be compared.

Assignment: Subclass of Task that adds the number of points the assignment is worth, which must be more than 0. It overrides toString and toFileString from Task by using super to add the points.

Exam: Subclass of Task that adds the location of the exam, which cannot be blank. It overrides toString and toFileString from Task by using super to add the location.

StudyPlanner: Manages all of the tasks using an ArrayList. It adds, finds, removes, and completes tasks, changes due dates, lists overdue tasks, makes the progress report using a recursive method, and saves and loads tasks from a text file.

Driver:  Main method that runs the program. It displays the menu, reads the user's input, and allows users to add, remove, and change their own assignments and exams.

					
 ##  Features

My planner allows users to add assignments and exams, view all tasks or only overdue ones, change a due date, delete a task, and mark a task complete. Additionally, the progress report shows how many tasks are finished, and the number of unfinished tasks is counted using recursion. Furthermore, tasks can be saved to and loaded from studyPlannerData.txt. Finally, bad input, such as a blank title, the date 13/01/2026, or letters instead of a number, is rejected and treated appropriately without crashing the program.
					
## Proposal

For my final project, I aim to create a Student Study Planner that helps students organize their assignments, exams, and study schedules. They will be able to add, edit, delete, view tasks, set due dates/priorities, and track their progress.

I plan to use a parent Task class with Assignment and Exam subclasses, which demonstrates inheritance. Additionally, I will create an interface that will serve as a blueprint for Task. I will also incorporate a StudyPlanner class that will use ArrayLists to manage tasks, and some loops/conditions for navigating the application and evaluating deadlines.

Furthermore, I will use file input/output for saving and loading information. I will also implement a recursive method to process task information, such as counting incomplete tasks. Finally, I will create many test cases and upload my code regularly on GitHub.

## Test Plan

Public tests:

1. Input: a new assignment. Expected: it prints its title, course, due date, priority, status, and points. Actual: Pass
2. Input: a new exam. Expected: it prints its title, course, date, priority, status, and location. Actual: Pass
3. Input: overdue checks for a task due in the past, one due today, one due next year, and the past one after it is completed. Expected: true, false, false, false. Actual: Pass
4. Input: add 3 tasks and complete 1. Expected: all 3 are listed and the report says "Completed 1 of 3 tasks (33%), 2 remaining". Actual: Pass

Release tests:

1. Input: add an assignment due 13/01/2026. Expected: it is not added. Actual: Pass
2. Input: change a due date to a bad date, change the date of a missing task, then change a date correctly. Expected: false, false, true. Actual: Pass
3. Input: save 2 tasks and load them into a new planner. Expected: the same 2 tasks come back. Actual: Pass
4. Input: load a file that does not exist. Expected: it returns false and does not crash. Actual: Pass.


## Debugging Summary

Bug 1: My save file first used "|" between fields, so every line was skipped when loading and my save-then-load test failed. I added a print statement and saw that split("|") was cutting each line into single letters, because split treats "|" as a special symbol. I fixed it by changing the delimiter to ";". Tools used: JUnit and print statements.

Bug 2: When I saved my tasks, the program said "Tasks saved.", but studyPlannerData.txt was empty and my save-load test failed. I opened the file and saw it was empty, so I investigated saveTasks. It turns out that I had forgotten to call writer.close(), and PrintWriter only writes to the file when it is closed. I fixed it by adding writer.close() after the loop. Tools used: JUnit and checking the save file by hand.


 ## Challenges and What I Learned

The most challenging part of this project was designing all of the classes myself and comparing dates without extra libraries. I struggled to visually conceptualize everything that I wanted to happen, since I had to picture how each class would connect to the others before writing any code. In my earlier projects, the classes and methods were already given to me, so I only had to fill them in. However, for this project, I had to decide which information belonged in the Task, what Assignment and Exam should be added, and how StudyPlanner and Driver would pass information between each other. It was especially difficult to picture what happens when a user picks their menu option, because a single choice moves from Driver, to StudyPlanner, and then to a specific Task. To work through this, I broke the program into smaller pieces and focused on one class at a time, testing each part before moving on to the next. I solved the date problem by converting each date into a number like 20261217, so a later date always gives a bigger number.  

Another challenge was using file IO so that tasks would be saved after the program closes, since I didn’t know how to use this at first. I had to figure out how to turn each task into one line of text, write every line to a file with PrintWriter, and then read the file back with Scanner and turn each line into a task again. Additionally, I learned how to write my own JUnit tests by studying the tests from my old projects. Through this, I learned how assert statements work and when to use them to check whether my code gives the expected result. I also learned how to incorporate different kinds of test cases, such as normal cases, edge cases like a task due today, and bad input like the date 13/01/2026. Finally, I learned how to incorporate PrintWriter to save my tasks to a text file, so they are not lost when the program closes.




