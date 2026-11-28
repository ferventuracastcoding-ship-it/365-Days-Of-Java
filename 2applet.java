import java.applet.Applet;
import java.awt.*;
import java.awt.event.*;

public class MissionPlannerApplet extends Applet
        implements ActionListener {

    // Input components
    TextField missionField;
    TextField crewField;
    Choice destinationChoice;

    // Output area
    TextArea output;

    // Buttons
    Button calculateButton;
    Button resetButton;

    public void init() {

        // Set applet background
        setBackground(new Color(15, 20, 35));

        // Use BorderLayout
        setLayout(new BorderLayout(10, 10));

        // --------------------------------
        // TITLE
        // --------------------------------

        Label title = new Label(
                "🚀 MISSION PLANNER",
                Label.CENTER
        );

        title.setFont(
                new Font("Arial", Font.BOLD, 28)
        );

        title.setForeground(Color.CYAN);

        add(title, BorderLayout.NORTH);

        // --------------------------------
        // INPUT PANEL
        // --------------------------------

        Panel inputPanel = new Panel();

        inputPanel.setLayout(
                new GridLayout(4, 2, 8, 8)
        );

        inputPanel.setBackground(
                new Color(25, 30, 50)
        );

        // Mission name
        Label missionLabel =
                new Label("Mission Name:");

        missionLabel.setForeground(Color.WHITE);

        missionField = new TextField();

        // Destination
        Label destinationLabel =
                new Label("Destination:");

        destinationLabel.setForeground(Color.WHITE);

        destinationChoice = new Choice();

        destinationChoice.add("Mars");
        destinationChoice.add("Moon");
        destinationChoice.add("Titan");
        destinationChoice.add("Europa");
        destinationChoice.add("Venus");

        // Crew
        Label crewLabel =
                new Label("Crew Size:");

        crewLabel.setForeground(Color.WHITE);

        crewField = new TextField("4");

        // Buttons
        calculateButton =
                new Button("CALCULATE MISSION");

        resetButton =
                new Button("RESET");

        calculateButton.addActionListener(this);
        resetButton.addActionListener(this);

        // Add components
        inputPanel.add(missionLabel);
        inputPanel.add(missionField);

        inputPanel.add(destinationLabel);
        inputPanel.add(destinationChoice);

        inputPanel.add(crewLabel);
        inputPanel.add(crewField);

        inputPanel.add(calculateButton);
        inputPanel.add(resetButton);

        add(inputPanel, BorderLayout.CENTER);

        // --------------------------------
        // OUTPUT AREA
        // --------------------------------

        output = new TextArea();

        output.setEditable(false);

        output.setBackground(Color.BLACK);
        output.setForeground(Color.GREEN);

        output.setFont(
                new Font("Monospaced", Font.PLAIN, 14)
        );

        add(output, BorderLayout.SOUTH);

        // Initial message
        output.setText(
                "MISSION CONTROL ONLINE\n\n" +
                "Enter your mission information\n" +
                "and press CALCULATE MISSION."
        );
    }

    // --------------------------------
    // BUTTON EVENTS
    // --------------------------------

    public void actionPerformed(ActionEvent e) {

        // Calculate button
        if (e.getSource() == calculateButton) {

            calculateMission();
        }

        // Reset button
        if (e.getSource() == resetButton) {

            missionField.setText("");
            crewField.setText("4");

            destinationChoice.select(0);

            output.setText(
                    "MISSION CONTROL RESET\n\n" +
                    "Ready for a new mission."
            );
        }
    }

    // --------------------------------
    // MISSION CALCULATION
    // --------------------------------

    private void calculateMission() {

        String mission =
                missionField.getText();

        String destination =
                destinationChoice.getSelectedItem();

        int crew;

        // Validate crew size
        try {

            crew = Integer.parseInt(
                    crewField.getText()
            );

        } catch (NumberFormatException e) {

            output.setText(
                    "ERROR:\n" +
                    "Crew size must be a number."
            );

            return;
        }

        // Validate mission name
        if (mission.length() == 0) {

            mission = "Unnamed Mission";
        }

        // Calculate mission score
        int score =
                crew * 10
                + destination.length() * 5;

        // Determine status
        String status;

        if (score >= 80) {

            status = "EXCELLENT";

        } else if (score >= 50) {

            status = "READY";

        } else {

            status = "NEEDS REVIEW";
        }

        // --------------------------------
        // DISPLAY RESULTS
        // --------------------------------

        output.setText(
                "================================\n" +
                "       MISSION CONTROL\n" +
                "================================\n\n" +

                "Mission:      " + mission + "\n" +
                "Destination:  " + destination + "\n" +
                "Crew Size:    " + crew + "\n\n" +

                "Mission Score: " + score + "\n" +
                "Status:        " + status + "\n\n" +

                "SYSTEMS CHECK\n" +
                "--------------------------------\n" +
                "Navigation     [ONLINE]\n" +
                "Life Support   [ONLINE]\n" +
                "Communications [ONLINE]\n" +
                "Mission AI     [ONLINE]\n\n" +

                "MISSION READY."
        );
    }
}
