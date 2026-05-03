import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Random;

/**
 * MenuUI.java
 * A Java Swing GUI application with a menu bar containing four menu options:
 *   1. Show Date & Time  – Displays the current date and time in the text area.
 *   2. Save to log.txt   – Writes the text area contents to a file named log.txt.
 *   3. Change Background – Sets the frame background to a fixed random green hue
 *                          (generated once per program execution; hex shown in label).
 *   4. Exit              – Terminates the program.
 *
 * Author : Connor (Lightbearer77)
 * Course : CSC372
 */
public class MenuUI extends JFrame {

    // ── UI Components ──────────────────────────────────────────────────────────
    private final JTextArea textArea;
    private final JPanel    mainPanel;

    // ── Random green hue chosen ONCE per program run ───────────────────────────
    private final Color randomGreenColor;

    // ── Constructor ────────────────────────────────────────────────────────────
    public MenuUI() {
        super("Menu UI Application");

        // Generate the random green hue exactly once at startup
        randomGreenColor = generateRandomGreen();

        // ── Window settings ────────────────────────────────────────────────────
        setSize(650, 430);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // ── Build the menu bar ─────────────────────────────────────────────────
        JMenuBar menuBar = new JMenuBar();
        JMenu    menu    = new JMenu("Menu");
        menu.setFont(new Font("SansSerif", Font.BOLD, 13));

        // Option 1 – Show Date & Time
        JMenuItem showDateTimeItem = new JMenuItem("1. Show Date & Time");
        showDateTimeItem.addActionListener(e -> showDateTime());

        // Option 2 – Save to log.txt
        JMenuItem saveLogItem = new JMenuItem("2. Save to log.txt");
        saveLogItem.addActionListener(e -> saveToLog());

        // Option 3 – Change Background Color (shows hex of the fixed random green)
        String hexColor = colorToHex(randomGreenColor);
        JMenuItem changeColorItem = new JMenuItem("3. Change Background Color (" + hexColor + ")");
        changeColorItem.addActionListener(e -> changeBackgroundColor());

        // Option 4 – Exit
        JMenuItem exitItem = new JMenuItem("4. Exit");
        exitItem.addActionListener(e -> exitProgram());

        menu.add(showDateTimeItem);
        menu.add(saveLogItem);
        menu.add(changeColorItem);
        menu.addSeparator();
        menu.add(exitItem);
        menuBar.add(menu);
        setJMenuBar(menuBar);

        // ── Build the main panel ───────────────────────────────────────────────
        mainPanel = new JPanel(new BorderLayout(5, 5));
        mainPanel.setBackground(Color.WHITE);
        mainPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // Label above the text area
        JLabel label = new JLabel("Output:");
        label.setFont(new Font("SansSerif", Font.BOLD, 13));
        mainPanel.add(label, BorderLayout.NORTH);

        // Scrollable text area
        textArea = new JTextArea();
        textArea.setFont(new Font("Monospaced", Font.PLAIN, 13));
        textArea.setEditable(false);
        textArea.setBackground(new Color(245, 245, 245));
        textArea.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY));
        JScrollPane scrollPane = new JScrollPane(textArea);
        mainPanel.add(scrollPane, BorderLayout.CENTER);

        // Status bar at the bottom
        JLabel statusBar = new JLabel(" Ready");
        statusBar.setFont(new Font("SansSerif", Font.ITALIC, 11));
        statusBar.setForeground(Color.GRAY);
        mainPanel.add(statusBar, BorderLayout.SOUTH);

        add(mainPanel);
        setVisible(true);
    }

    // ── Menu Option 1 – Show current date and time ─────────────────────────────
    private void showDateTime() {
        LocalDateTime      now       = LocalDateTime.now();
        DateTimeFormatter  formatter = DateTimeFormatter.ofPattern("EEEE, MMMM dd, yyyy  hh:mm:ss a");
        String             entry     = "[Date & Time] " + now.format(formatter);
        textArea.append(entry + "\n");
        textArea.setCaretPosition(textArea.getDocument().getLength()); // scroll to bottom
    }

    // ── Menu Option 2 – Write text area contents to log.txt ───────────────────
    private void saveToLog() {
        String content = textArea.getText().trim();
        if (content.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                "The text box is empty – nothing to save.",
                "Nothing to Save",
                JOptionPane.WARNING_MESSAGE);
            return;
        }
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("log.txt", true))) {
            writer.write(content);
            writer.newLine();
            JOptionPane.showMessageDialog(this,
                "Contents saved to log.txt successfully!",
                "Saved",
                JOptionPane.INFORMATION_MESSAGE);
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(this,
                "Error writing to log.txt:\n" + ex.getMessage(),
                "File Error",
                JOptionPane.ERROR_MESSAGE);
        }
    }

    // ── Menu Option 3 – Apply the fixed random green hue ──────────────────────
    private void changeBackgroundColor() {
        mainPanel.setBackground(randomGreenColor);
        // Keep the text area readable by using a slightly lighter tint
        textArea.setBackground(randomGreenColor.brighter());
        mainPanel.repaint();
    }

    // ── Menu Option 4 – Exit ───────────────────────────────────────────────────
    private void exitProgram() {
        int confirm = JOptionPane.showConfirmDialog(this,
            "Are you sure you want to exit?",
            "Exit",
            JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            System.exit(0);
        }
    }

    // ── Helpers ────────────────────────────────────────────────────────────────

    /**
     * Generates a random shade of green.
     * Red and Blue channels are kept low (0–99); Green channel is high (150–255).
     */
    private Color generateRandomGreen() {
        Random rand  = new Random();
        int    red   = rand.nextInt(100);          // 0 – 99
        int    green = rand.nextInt(106) + 150;    // 150 – 255
        int    blue  = rand.nextInt(100);          // 0 – 99
        return new Color(red, green, blue);
    }

    /** Converts a Color to its HTML hex string, e.g. #2AC83F */
    private String colorToHex(Color color) {
        return String.format("#%02X%02X%02X",
            color.getRed(), color.getGreen(), color.getBlue());
    }

    // ── Entry point ────────────────────────────────────────────────────────────
    public static void main(String[] args) {
        SwingUtilities.invokeLater(MenuUI::new);
    }
}
