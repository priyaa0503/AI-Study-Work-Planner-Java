import java.util.*;

public class PlannerAI {

    public static List<Task> generatePlan(List<Task> tasks) {

        Collections.sort(tasks, new Comparator<Task>() {

            public int compare(Task t1, Task t2) {

                int p1 = priorityValue(t1.getPriority());
                int p2 = priorityValue(t2.getPriority());

                if (p1 != p2) {
                    return p1 - p2;
                }

                return t1.getDeadline().compareTo(t2.getDeadline());
            }
        });

        return tasks;
    }

    private static int priorityValue(String priority) {

        switch(priority) {

            case "High":
                return 1;

            case "Medium":
                return 2;

            case "Low":
                return 3;

            default:
                return 4;
        }
    }
}