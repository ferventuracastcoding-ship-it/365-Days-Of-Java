import javax.swing.*;
import java.awt.*;

public class SwingExample {

    public static void main(String[] args) {

        // Create the main window
        JFrame frame = new JFrame("Java Swing Example");

        // Set the window size
        frame.setSize(400, 250);

        // Close the program when the window is closed
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Create a panel
        JPanel panel = new JPanel();

        // Create a label
        JLabel label = new JLabel("Click the button!");

        // Create a button
        JButton button = new JButton("Click Me");

        // Add an action to the button
        button.addActionListener(e -> {
            label.setText("Button clicked!");
        });

        // Add components to the panel
        panel.add(label);
        panel.add(button);

        // Add the panel to the window
        frame.add(panel);

        // Make the window visible
        frame.setVisible(true);
    }
}
