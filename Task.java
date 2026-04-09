public class Task {

    String name;
    String priority;
    String deadline;

    public Task(String name, String priority, String deadline) {
        this.name = name;
        this.priority = priority;
        this.deadline = deadline;
    }

    public String getName() {
        return name;
    }

    public String getPriority() {
        return priority;
    }

    public String getDeadline() {
        return deadline;
    }

    @Override
    public String toString() {
        return name + " | Priority: " + priority + " | Deadline: " + deadline;
    }
}