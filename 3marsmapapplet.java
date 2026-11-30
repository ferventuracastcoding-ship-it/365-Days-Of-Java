import java.applet.Applet;
import java.awt.*;
import java.awt.event.*;

public class MarsMapApplet extends Applet
        implements ActionListener, MouseListener {

    // -----------------------------
    // GUI COMPONENTS
    // -----------------------------

    Button roverButton;
    Button baseButton;
    Button routeButton;
    Button resetButton;

    // -----------------------------
    // MAP STATE
    // -----------------------------

    boolean showRover = true;
    boolean showBase = true;
    boolean showRoute = true;

    // Rover position
    int roverX = 430;
    int roverY = 330;

    // -----------------------------
    // INITIALIZE APPLET
    // -----------------------------

    public void init() {

        setBackground(Color.BLACK);

        setLayout(new BorderLayout());

        // Create control panel
        Panel controls = new Panel();

        controls.setBackground(
            new Color(35, 35, 35)
        );

        roverButton =
            new Button("ROVER");

        baseButton =
            new Button("BASE");

        routeButton =
            new Button("ROUTE");

        resetButton =
            new Button("RESET");

        controls.add(roverButton);
        controls.add(baseButton);
        controls.add(routeButton);
        controls.add(resetButton);

        add(
            controls,
            BorderLayout.NORTH
        );

        // Button events
        roverButton.addActionListener(this);
        baseButton.addActionListener(this);
        routeButton.addActionListener(this);
        resetButton.addActionListener(this);

        // Mouse events
        addMouseListener(this);
    }

    // -----------------------------
    // DRAW MARS MAP
    // -----------------------------

    public void paint(Graphics g) {

        super.paint(g);

        // -------------------------
        // TITLE
        // -------------------------

        g.setColor(Color.WHITE);

        g.setFont(
            new Font("Arial", Font.BOLD, 24)
        );

        g.drawString(
            "MARS SURFACE MAP",
            20,
            75
        );

        // -------------------------
        // MAP AREA
        // -------------------------

        int mapX = 20;
        int mapY = 100;
        int mapWidth = 720;
        int mapHeight = 400;

        // Mars surface
        g.setColor(
            new Color(150, 65, 40)
        );

        g.fillRect(
            mapX,
            mapY,
            mapWidth,
            mapHeight
        );

        // -------------------------
        // TERRAIN
        // -------------------------

        drawTerrain(g);

        // -------------------------
        // COORDINATE GRID
        // -------------------------

        drawGrid(
            g,
            mapX,
            mapY,
            mapWidth,
            mapHeight
        );

        // -------------------------
        // LOCATIONS
        // -------------------------

        drawLocations(g);

        // -------------------------
        // ROUTE
        // -------------------------

        if (showRoute) {

            drawRoute(g);
        }

        // -------------------------
        // ROVER
        // -------------------------

        if (showRover) {

            drawRover(g);
        }

        // -------------------------
        // BASE
        // -------------------------

        if (showBase) {

            drawBase(g);
        }

        // -------------------------
        // LEGEND
        // -------------------------

        drawLegend(g);
    }

    // -----------------------------
    // TERRAIN
    // -----------------------------

    private void drawTerrain(Graphics g) {

        // Dark regions
        g.setColor(
            new Color(110, 45, 30)
        );

        g.fillOval(
            60,
            170,
            180,
            90
        );

        g.fillOval(
            500,
            140,
            180,
            100
        );

        g.fillOval(
            250,
            380,
            220,
            70
        );

        // Light regions
        g.setColor(
            new Color(190, 90, 55)
        );

        g.fillOval(
            300,
            130,
            130,
            70
        );

        g.fillOval(
            550,
            300,
            120,
            80
        );

        // Craters
        drawCrater(g, 180, 180, 45);
        drawCrater(g, 350, 240, 60);
        drawCrater(g, 590, 210, 40);
        drawCrater(g, 270, 350, 50);
        drawCrater(g, 650, 410, 35);
        drawCrater(g, 100, 400, 55);
    }

    // -----------------------------
    // CRATER
    // -----------------------------

    private void drawCrater(
            Graphics g,
            int x,
            int y,
            int size) {

        g.setColor(
            new Color(90, 35, 25)
        );

        g.fillOval(
            x,
            y,
            size,
            size / 2
        );

        g.setColor(
            new Color(180, 80, 50)
        );

        g.drawOval(
            x,
            y,
            size,
            size / 2
        );
    }

    // -----------------------------
    // GRID
    // -----------------------------

    private void drawGrid(
            Graphics g,
            int x,
            int y,
            int width,
            int height) {

        g.setColor(
            new Color(220, 130, 100)
        );

        // Vertical lines
        for (int i = 0; i <= 8; i++) {

            int lineX =
                x + (width / 8) * i;

            g.drawLine(
                lineX,
                y,
                lineX,
                y + height
            );
        }

        // Horizontal lines
        for (int i = 0; i <= 4; i++) {

            int lineY =
                y + (height / 4) * i;

            g.drawLine(
                x,
                lineY,
                x + width,
                lineY
            );
        }
    }

    // -----------------------------
    // LOCATIONS
    // -----------------------------

    private void drawLocations(Graphics g) {

        g.setFont(
            new Font("Arial", Font.BOLD, 13)
        );

        // Olympus Mons
        g.setColor(Color.YELLOW);

        g.fillOval(
            130,
            145,
            12,
            12
        );

        g.setColor(Color.WHITE);

        g.drawString(
            "Olympus Mons",
            145,
            155
        );

        // Valles Marineris
        g.setColor(Color.YELLOW);

        g.fillOval(
            470,
            260,
            12,
            12
        );

        g.setColor(Color.WHITE);

        g.drawString(
            "Valles Marineris",
            485,
            270
        );

        // Gale Crater
        g.setColor(Color.YELLOW);

        g.fillOval(
            310,
            320,
            12,
            12
        );

        g.setColor(Color.WHITE);

        g.drawString(
            "Gale Crater",
            325,
            330
        );
    }

    // -----------------------------
    // ROUTE
    // -----------------------------

    private void drawRoute(Graphics g) {

        g.setColor(Color.CYAN);

        g.drawLine(
            430,
            330,
            500,
            300
        );

        g.drawLine(
            500,
            300,
            560,
            340
        );

        g.drawLine(
            560,
            340,
            620,
            300
        );
    }

    // -----------------------------
    // ROVER
    // -----------------------------

    private void drawRover(Graphics g) {

        // Rover body
        g.setColor(Color.LIGHT_GRAY);

        g.fillRect(
            roverX,
            roverY,
            45,
            20
        );

        // Rover wheels
        g.setColor(Color.BLACK);

        g.fillOval(
            roverX + 5,
            roverY + 15,
            12,
            12
        );

        g.fillOval(
            roverX + 30,
            roverY + 15,
            12,
            12
        );

        // Antenna
        g.setColor(Color.WHITE);

        g.drawLine(
            roverX + 22,
            roverY,
            roverX + 22,
            roverY - 20
        );

        g.fillOval(
            roverX + 19,
            roverY - 23,
            7,
            7
        );

        // Label
        g.drawString(
            "ROVER-01",
            roverX - 5,
            roverY - 30
        );
    }

    // -----------------------------
    // BASE
    // -----------------------------

    private void drawBase(Graphics g) {

        int x = 600;
        int y = 380;

        // Base building
        g.setColor(Color.WHITE);

        g.fillRect(
            x,
            y,
            70,
            40
        );

        // Roof
        g.setColor(Color.YELLOW);

        g.fillPolygon(
            new int[] {
                x - 10,
                x + 35,
                x + 80
            },

            new int[] {
                y,
                y - 30,
                y
            },

            3
        );

        // Door
        g.setColor(Color.BLACK);

        g.fillRect(
            x + 28,
            y + 20,
            15,
            20
        );

        // Label
        g.setColor(Color.WHITE);

        g.drawString(
            "MARS BASE",
            x - 5,
            y + 60
        );
    }

    // -----------------------------
    // LEGEND
    // -----------------------------

    private void drawLegend(Graphics g) {

        g.setColor(Color.WHITE);

        g.setFont(
            new Font("Arial", Font.PLAIN, 14)
        );

        g.drawString(
            "Legend:",
            20,
            530
        );

        g.setColor(Color.CYAN);

        g.drawString(
            "Route",
            80,
            530
        );

        g.setColor(Color.YELLOW);

        g.drawString(
            "Location",
            140,
            530
        );

        g.setColor(Color.WHITE);

        g.drawString(
            "Click the map to move Rover-01",
            240,
            530
        );
    }

    // -----------------------------
    // BUTTON EVENTS
    // -----------------------------

    public void actionPerformed(
            ActionEvent e) {

        if (e.getSource() == roverButton) {

            showRover = !showRover;

            repaint();
        }

        else if (e.getSource() == baseButton) {

            showBase = !showBase;

            repaint();
        }

        else if (e.getSource() == routeButton) {

            showRoute = !showRoute;

            repaint();
        }

        else if (e.getSource() == resetButton) {

            roverX = 430;
            roverY = 330;

            showRover = true;
            showBase = true;
            showRoute = true;

            repaint();
        }
    }

    // -----------------------------
    // MOUSE EVENTS
    // -----------------------------

    public void mouseClicked(MouseEvent e) {

        // Move rover to clicked location
        if (e.getY() > 100 &&
            e.getY() < 500) {

            roverX = e.getX() - 20;
            roverY = e.getY() - 10;

            repaint();
        }
    }

    public void mousePressed(MouseEvent e) {}
    public void mouseReleased(MouseEvent e) {}
    public void mouseEntered(MouseEvent e) {}
    public void mouseExited(MouseEvent e) {}
}
