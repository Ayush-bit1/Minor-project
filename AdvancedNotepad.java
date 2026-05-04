import javax.swing.*;
import java.awt.*;
import java.io.*;

public class AdvancedNotepad extends JFrame {
    JTextArea textArea;
    JPanel sidebar, topBar;
    JButton menuButton, musicIconButton;
    JPopupMenu musicDropdown;
    JLabel titleLabel;
    boolean isSidebarVisible = true;

    // Colors
    Color sidebarBg = new Color(240, 242, 245);
    Color hackerGreen = new Color(0, 255, 0);

    public AdvancedNotepad() {
        setTitle("Adv. Notepad");
        setSize(1200, 800);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // --- TOP BAR ---
        topBar = new JPanel(new BorderLayout());
        topBar.setBackground(Color.WHITE);
        topBar.setPreferredSize(new Dimension(1200, 50));
        topBar.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, Color.LIGHT_GRAY));

        menuButton = new JButton(" ≡ ");
        menuButton.setFont(new Font("Segoe UI", Font.BOLD, 20));
        styleButton(menuButton);

        titleLabel = new JLabel("Notepad");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 16));

        musicIconButton = new JButton("🎵 Music ");
        styleButton(musicIconButton);

        JPanel leftGroup = new JPanel(new FlowLayout(FlowLayout.LEFT, 15, 10));
        leftGroup.setOpaque(false);
        leftGroup.add(menuButton);
        leftGroup.add(titleLabel);

        topBar.add(leftGroup, BorderLayout.WEST);
        topBar.add(musicIconButton, BorderLayout.EAST);
        add(topBar, BorderLayout.NORTH);

        // --- MUSIC DROPDOWN ---
        musicDropdown = new JPopupMenu();
        JMenuItem playItem = new JMenuItem("▶️ Play / Change Song");
        JMenuItem stopItem = new JMenuItem("⏹️ Stop All Music");
        musicDropdown.add(playItem);
        musicDropdown.add(stopItem);

        // --- SIDEBAR ---
        sidebar = new JPanel();
        sidebar.setBackground(sidebarBg);
        sidebar.setPreferredSize(new Dimension(230, 800));
        sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS));

        sidebar.add(Box.createRigidArea(new Dimension(0, 20)));
        addSidebarButton("📄  New File", "New File");
        addSidebarButton("📂  Open File", "Open File");
        addSidebarButton("💾  Save File", "Save File");
        addSidebarButton("🖨️  Print Page", "Print");
        sidebar.add(Box.createVerticalStrut(20));
        addSidebarButton("⚡  Hacker Mode", "Hacker Mode");
        addSidebarButton("🖥️  Normal Mode", "Normal Mode");

        // --- TEXT AREA ---
        textArea = new JTextArea();
        textArea.setFont(new Font("Consolas", Font.PLAIN, 18));
        textArea.setMargin(new Insets(15, 15, 15, 15));
        JScrollPane scrollPane = new JScrollPane(textArea);
        scrollPane.setBorder(null);

        add(sidebar, BorderLayout.WEST);
        add(scrollPane, BorderLayout.CENTER);

        // --- ACTIONS ---
        musicIconButton.addActionListener(e -> musicDropdown.show(musicIconButton, -150, 45));
        
        playItem.addActionListener(e -> {
            JFileChooser chooser = new JFileChooser();
            if (chooser.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) {
                try {
                    Desktop.getDesktop().open(chooser.getSelectedFile());
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(this, "Playback Error");
                }
            }
        });

        menuButton.addActionListener(e -> {
            isSidebarVisible = !isSidebarVisible;
            sidebar.setVisible(isSidebarVisible);
        });

        setVisible(true);
    }

    private void addSidebarButton(String text, String action) {
        JButton btn = new JButton(text);
        btn.setMaximumSize(new Dimension(210, 40));
        btn.setAlignmentX(Component.CENTER_ALIGNMENT);
        btn.addActionListener(e -> handleAction(action));
        sidebar.add(btn);
        sidebar.add(Box.createRigidArea(new Dimension(0, 10)));
    }

    private void styleButton(JButton btn) {
        btn.setBorderPainted(false);
        btn.setContentAreaFilled(false);
        btn.setFocusable(false);
    }

    private void handleAction(String action) {
        if (action.equals("Hacker Mode")) {
            textArea.setBackground(Color.BLACK);
            textArea.setForeground(hackerGreen);
            titleLabel.setText("AdvancedNotepad");
        } else if (action.equals("Normal Mode")) {
            textArea.setBackground(Color.WHITE);
            textArea.setForeground(Color.BLACK);
            titleLabel.setText("Notepad");
        } else if (action.equals("New File")) {
            textArea.setText("");
        } else if (action.equals("Open File")) {
            openFile();
        } else if (action.equals("Save File")) {
            saveFile();
        } else if (action.equals("Print")) {
            try { textArea.print(); } catch (Exception ex) {}
        }
    }

    private void openFile() {
        JFileChooser chooser = new JFileChooser();
        if (chooser.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) {
            try (BufferedReader r = new BufferedReader(new FileReader(chooser.getSelectedFile()))) {
                textArea.read(r, null);
            } catch (Exception ex) {}
        }
    }

    private void saveFile() {
        JFileChooser chooser = new JFileChooser();
        if (chooser.showSaveDialog(this) == JFileChooser.APPROVE_OPTION) {
            try (BufferedWriter w = new BufferedWriter(new FileWriter(chooser.getSelectedFile()))) {
                textArea.write(w);
            } catch (Exception ex) {}
        }
    }

    public static void main(String[] args) {
        try { UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName()); } catch (Exception e) {}
        new AdvancedNotepad();
    }
}