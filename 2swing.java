import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

public class TaskCommandCenter extends JFrame {

    // Store tasks
    private ArrayList<String> tasks = new ArrayList<>();

    // GUI components
    private JTextField taskField;
    private DefaultListModel<String> listModel;
    private JList<String> taskList;
    private JLabel statusLabel;
    private JProgressBar progressBar;

    public TaskCommandCenter() {

        // -----------------------------
        // WINDOW
        // -----------------------------

        setTitle("Task Command Center");
        setSize(600, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // -----------------------------
        // MAIN PANEL
        // -----------------------------

        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(
            BorderFactory.createEmptyBorder(15, 15, 15, 15)
        );

        // -----------------------------
        // TITLE
        // -----------------------------

        JLabel title = new JLabel(
            "TASK COMMAND CENTER",
            SwingConstants.CENTER
        );

        title.setFont(
            new Font("Arial", Font.BOLD, 26)
        );

        mainPanel.add(title, BorderLayout.NORTH);

        // -----------------------------
        // INPUT AREA
        // -----------------------------

        JPanel inputPanel = new JPanel(new BorderLayout(5, 5));

        taskField = new JTextField();

        JButton addButton = new JButton("ADD TASK");

        inputPanel.add(taskField, BorderLayout.CENTER);
        inputPanel.add(addButton, BorderLayout.EAST);

        mainPanel.add(inputPanel, BorderLayout.PAGE_START);

        // -----------------------------
        // TASK LIST
        // -----------------------------

        listModel = new DefaultListModel<>();

        taskList = new JList<>(listModel);

        taskList.setFont(
            new Font("Arial", Font.PLAIN, 16)
        );

        JScrollPane scrollPane =
            new JScrollPane(taskList);

        mainPanel.add(
            scrollPane,
            BorderLayout.CENTER
        );

        // -----------------------------
        // BUTTON PANEL
        // -----------------------------

        JPanel buttonPanel = new JPanel();

        JButton completeButton =
            new JButton("COMPLETE");

        JButton removeButton =
            new JButton("REMOVE");

        JButton clearButton =
            new JButton("CLEAR ALL");

        buttonPanel.add(completeButton);
        buttonPanel.add(removeButton);
        buttonPanel.add(clearButton);

        mainPanel.add(
            buttonPanel,
            BorderLayout.SOUTH
        );

        // -----------------------------
        // STATUS AREA
        // -----------------------------

        JPanel statusPanel =
            new JPanel(new BorderLayout());

        statusLabel =
            new JLabel("Tasks: 0");

        progressBar =
            new JProgressBar(0, 100);

        progressBar.setStringPainted(true);

        statusPanel.add(
            statusLabel,
            BorderLayout.WEST
        );

        statusPanel.add(
            progressBar,
            BorderLayout.CENTER
        );

        mainPanel.add(
            statusPanel,
            BorderLayout.PAGE_END
        );

        // -----------------------------
        // ADD TASK
        // -----------------------------

        addButton.addActionListener(e -> {

            String task =
                taskField.getText().trim();

            if (!task.isEmpty()) {

                tasks.add(task);

                listModel.addElement(
                    "☐ " + task
                );

                taskField.setText("");

                updateStatus();
            }
        });

        // Allow Enter to add a task
        taskField.addActionListener(e -> {

            addButton.doClick();
        });

        // -----------------------------
        // COMPLETE TASK
        // -----------------------------

        completeButton.addActionListener(e -> {

            int index =
                taskList.getSelectedIndex();

            if (index >= 0) {

                String task =
                    listModel.getElementAt(index);

                if (task.startsWith("☐")) {

                    listModel.set(
                        index,
                        "☑ " + task.substring(2)
                    );
                }

                updateStatus();
            }
        });

        // -----------------------------
        // REMOVE TASK
        // -----------------------------

        removeButton.addActionListener(e -> {

            int index =
                taskList.getSelectedIndex();

            if (index >= 0) {

                tasks.remove(index);

                listModel.remove(index);

                updateStatus();
            }
        });

        // -----------------------------
        // CLEAR ALL
        // -----------------------------

        clearButton.addActionListener(e -> {

            tasks.clear();

            listModel.clear();

            updateStatus();
        });

        // Add everything to window
        add(mainPanel);

        setVisible(true);
    }

    // -----------------------------
    // UPDATE PROGRESS
    // -----------------------------

    private void updateStatus() {

        int total =
            listModel.size();

        int completed = 0;

        for (int i = 0; i < total; i++) {

            String task =
                listModel.getElementAt(i);

            if (task.startsWith("☑")) {

                completed++;
            }
        }

        int percentage = 0;

        if (total > 0) {

            percentage =
                (completed * 100) / total;
        }

        statusLabel.setText(
            "Tasks: " + total +
            " | Completed: " + completed
        );

        progressBar.setValue(
            percentage
        );

        progressBar.setString(
            percentage + "% Complete"
        );
    }

    // -----------------------------
    // MAIN
    // -----------------------------

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            new TaskCommandCenter();
        });
    }
}
