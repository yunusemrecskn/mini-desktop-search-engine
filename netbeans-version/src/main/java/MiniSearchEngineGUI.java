
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;

public class MiniSearchEngineGUI extends JFrame {

    private JFileChooser fileChooser;
    private JButton loadFilesButton, searchButton;
    private JTextField searchField;
    private JTextArea outputArea, htmlTextArea;
    private BinarySearchTree binarySearchTree;

    public MiniSearchEngineGUI() {
        createAndShowGUI();
    }

    private void createAndShowGUI() {
        fileChooser = new JFileChooser();
        loadFilesButton = new JButton("Load Files");
        searchButton = new JButton("Search");
        searchField = new JTextField(15);
        outputArea = new JTextArea(10, 30);
        htmlTextArea = new JTextArea(10, 30);

        loadFilesButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int returnValue = fileChooser.showOpenDialog(MiniSearchEngineGUI.this);
                if (returnValue == JFileChooser.APPROVE_OPTION) {
                    File[] files = fileChooser.getSelectedFiles();
                    binarySearchTree = new BinarySearchTree();
                    for (File file : files) {
                        processHTMLFile(file);
                    }
                    outputArea.setText("HTML dosyaları başarıyla işlendi ve kelime frekansları BinarySearchTree'e eklendi.");
                }
            }
        });

        searchButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (binarySearchTree == null) {
                    outputArea.setText("Önce dosyaları yükleyin.");
                    return;
                }

                String searchTerm = searchField.getText().toLowerCase();
                WordFrequency wordFrequency = binarySearchTree.search(searchTerm);
                if (wordFrequency != null) {
                    outputArea.setText("Word: " + wordFrequency.getWord() + "\nFrequency: " + wordFrequency.getFrequency());
                } else {
                    outputArea.setText("Word not found.");
                }

                htmlTextArea.setText(""); // Önceki içeriği temizle
                htmlTextArea.append(loadHTMLContent()); // HTML içeriğini göster
            }
        });

        JPanel panel = new JPanel(new GridLayout(3, 1));
        panel.add(loadFilesButton);
        panel.add(searchField);
        panel.add(searchButton);

        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.add(panel, BorderLayout.NORTH);
        mainPanel.add(new JScrollPane(outputArea), BorderLayout.CENTER);
        mainPanel.add(new JScrollPane(htmlTextArea), BorderLayout.SOUTH);

        setLayout(new BorderLayout());
        add(mainPanel, BorderLayout.CENTER);

        setTitle("Mini Desktop Search Engine");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(600, 400);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    private void processHTMLFile(File file) {
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] words = line.split("\\s+");
                for (String word : words) {
                    word = word.toLowerCase().replaceAll("[^a-zA-Z]", "");
                    if (!word.isEmpty()) {
                        System.out.println("Adding word: " + word); // Add this print statement
                        WordFrequency wordFrequency = binarySearchTree.search(word);
                        if (wordFrequency != null) {
                            wordFrequency.setFrequency(wordFrequency.getFrequency() + 1);
                        } else {
                            binarySearchTree.insert(new WordFrequency(word, 1));
                        }
                    }
                }
            }
        } catch (IOException ex) {
            ex.printStackTrace();
        }
    }

    private String loadHTMLContent() {
        StringBuilder content = new StringBuilder();
        // Tüm HTML dosyalarının içeriğini birleştir
        File[] files = fileChooser.getSelectedFiles();
        for (File file : files) {
            String fileContent = readHTMLFile(file.getAbsolutePath());
            String textElementContent = extractTextElementContent(fileContent);
            content.append(textElementContent).append("\n");
        }
        return content.toString();
    }

    private String extractTextElementContent(String htmlContent) {
        int startIndex = htmlContent.indexOf("<TEXT>");
        int endIndex = htmlContent.indexOf("</TEXT>");

        if (startIndex != -1 && endIndex != -1) {
            return htmlContent.substring(startIndex + 6, endIndex).replaceAll("\\s+", " ");
        }

        return "";
    }

    private String readHTMLFile(String fileName) {
        StringBuilder content = new StringBuilder();
        try (BufferedReader reader = new BufferedReader(new FileReader(fileName))) {
            String line;
            while ((line = reader.readLine()) != null) {
                content.append(line).append("\n");
            }
        } catch (IOException ex) {
            ex.printStackTrace();
        }

        // Add this block to include the <!DOCTYPE declaration
        try (BufferedReader reader = new BufferedReader(new FileReader(fileName))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.startsWith("<!DOCTYPE")) {
                    content.insert(0, line + "\n");
                    break;
                }
            }
        } catch (IOException ex) {
            ex.printStackTrace();
        }

        return content.toString();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(MiniSearchEngineGUI::new);
    }
}
