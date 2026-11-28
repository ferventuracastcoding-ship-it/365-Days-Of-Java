import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class SquareGUI extends JFrame {

    // Text field for entering the side length
    JTextField sideField;

    // Labels for displaying results
    JLabel areaLabel;
    JLabel perimeterLabel;

    public SquareGUI() {

        // Window settings
        setTitle("Square Calculator");
        setSize(500, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Main panel
        JPanel panel = new JPanel();
        panel.setLayout(new BorderLayout(10, 10));

        // Title
        JLabel title = new JLabel("SQUARE CALCULATOR", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 24));

        panel.add(title, BorderLayout.NORTH);

        // Input panel
        JPanel inputPanel = new JPanel();

        inputPanel.add(new JLabel("Side Length:"));

        sideField = new JTextField(10);
        inputPanel.add(sideField);

        JButton calculateButton = new JButton("Calculate");
        inputPanel.add(calculateButton);

        panel.add(inputPanel, BorderLayout.CENTER);

        // Results panel
        JPanel resultsPanel = new JPanel();
        resultsPanel.setLayout(new GridLayout(3, 1));

        areaLabel = new JLabel("Area: ");
        perimeterLabel = new JLabel("Perimeter: ");

        resultsPanel.add(areaLabel);
        resultsPanel.add(perimeterLabel);

        panel.add(resultsPanel, BorderLayout.SOUTH);

        // Button event
        calculateButton.addActionListener(new ActionListener() {

            public void actionPerformed(ActionEvent e) {

                try {

                    // Get side length
                    double side = Double.parseDouble(sideField.getText());

                    // Calculate area
                    double area = side * side;

                    // Calculate perimeter
                    double perimeter = 4 * side;

                    // Display results
                    areaLabel.setText("Area: " + area);
                    perimeterLabel.setText("Perimeter: " + perimeter);

                } catch (NumberFormatException ex) {

                    JOptionPane.showMessageDialog(
                        SquareGUI.this,
                        "Please enter a valid number.",
                        "Input Error",
                        JOptionPane.ERROR_MESSAGE
                    );
                }
            }
        });

        // Add panel to window
        add(panel);

        // Show window
        setVisible(true);
    }

    public static void main(String[] args) {

        // Start the GUI
        SwingUtilities.invokeLater(() -> {
            new SquareGUI();
        });
    }
}
