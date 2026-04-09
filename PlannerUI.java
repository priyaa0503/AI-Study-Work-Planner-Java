import javax.swing.*;
import java.awt.FlowLayout;
import java.util.ArrayList;
import java.util.List;

public class PlannerUI extends JFrame {

    JTextField taskField;
    JComboBox priorityBox;
    JTextField deadlineField;
    JTextArea resultArea;

    List<Task> tasks = new ArrayList<>();

    public PlannerUI() {

        setTitle("AI Study / Work Planner");
        setSize(500,400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new FlowLayout());

        add(new JLabel("Task"));

        taskField = new JTextField(20);
        add(taskField);

        add(new JLabel("Priority"));

        priorityBox = new JComboBox(new String[]{"High","Medium","Low"});
        add(priorityBox);

        add(new JLabel("Deadline"));

        deadlineField = new JTextField(10);
        add(deadlineField);

        JButton addButton = new JButton("Add Task");
        add(addButton);

        JButton planButton = new JButton("Generate Plan");
        add(planButton);

        resultArea = new JTextArea(10,40);
        add(new JScrollPane(resultArea));

        addButton.addActionListener(e -> addTask());

        planButton.addActionListener(e -> generatePlan());
    }

    private void addTask() {

        String name = taskField.getText();
        String priority = (String) priorityBox.getSelectedItem();
        String deadline = deadlineField.getText();

        tasks.add(new Task(name, priority, deadline));

        resultArea.append("Task Added: " + name + "\n");

        taskField.setText("");
        deadlineField.setText("");
    }

    private void generatePlan() {

        List<Task> plan = PlannerAI.generatePlan(tasks);

        resultArea.append("\nAI Generated Plan:\n");

        for(Task t : plan) {

            resultArea.append(t.toString() + "\n");
        }
    }
}