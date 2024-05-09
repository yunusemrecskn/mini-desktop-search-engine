import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.util.List;

public class MainFrame extends JFrame {
    private JFileChooser fileChooser;
    private JButton loadFilesButton;
    private JButton searchButton;
    private JComboBox<String> traversalMethodComboBox;
    private JTextArea outputTextArea;

    public MainFrame() {
        createComponents();
        createLayout();
        setSize(800, 600);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setTitle("Mini Desktop Search Engine");
    }

    private void createComponents() {
        fileChooser = new JFileChooser();
        fileChooser.setMultiSelectionEnabled(true);

        loadFilesButton = new JButton("Load Files");
        loadFilesButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int returnValue = fileChooser.showOpenDialog(MainFrame.this);
                if (returnValue == JFileChooser.APPROVE_OPTION) {
                    File[] files = fileChooser.getSelectedFiles();
                    // Process the selected files here
                }
            }
        });

        searchButton = new JButton("Search");
        searchButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String searchTerm = JOptionPane.showInputDialog(MainFrame.this, "Enter a search term:");
                // Search the binary search tree for the given word here
            }
        });

        traversalMethodComboBox = new JComboBox<>(new String[]{"Pre-order", "In-order", "Post-order"});

        outputTextArea = new JTextArea();
    }

    private void createLayout() {
        Container contentPane = getContentPane();
        contentPane.setLayout(new BorderLayout());

        JPanel topPanel = new JPanel();
        topPanel.setLayout(new FlowLayout());
        topPanel.add(loadFilesButton);
        topPanel.add(searchButton);
        contentPane.add(topPanel, BorderLayout.NORTH);

        contentPane.add(traversalMethodComboBox, BorderLayout.CENTER);

        JScrollPane scrollPane = new JScrollPane(outputTextArea);
        contentPane.add(scrollPane, BorderLayout.SOUTH);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                MainFrame frame = new MainFrame();
                frame.setVisible(true);
            }
        });
    }
}