import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.nio.file.Files;

public class FileSizeCalculator extends JFrame implements ActionListener {

    JButton chooseButton;
    JTextArea resultArea;

    public FileSizeCalculator() {
        setTitle("File Size Calculator");
        setSize(500, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        chooseButton = new JButton("Choose File");
        resultArea = new JTextArea();
        resultArea.setEditable(false);

        add(chooseButton, BorderLayout.NORTH);
        add(new JScrollPane(resultArea), BorderLayout.CENTER);

        chooseButton.addActionListener(this);

        setLocationRelativeTo(null); // center screen
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        JFileChooser fileChooser = new JFileChooser();
        int option = fileChooser.showOpenDialog(this);

        if (option == JFileChooser.APPROVE_OPTION) {
            File file = fileChooser.getSelectedFile();

            try {
                long fileSizeBytes = file.length();
                double fileSizeKB = fileSizeBytes / 1024.0;

                String content = new String(Files.readAllBytes(file.toPath()));

                int charCount = content.length();

                String[] words = content.trim().split("\\s+");
                int wordCount = words.length;

                String longestWord = "";
                int totalWordLength = 0;

                for (String word : words) {
                    totalWordLength += word.length();
                    if (word.length() > longestWord.length()) {
                        longestWord = word;
                    }
                }

                double avgWordLength = wordCount > 0 ? 
                        (double) totalWordLength / wordCount : 0;

                resultArea.setText(
                        "File Name: " + file.getName() + "\n" +
                        "File Size: " + String.format("%.2f", fileSizeKB) + " KB\n\n" +
                        "Word Count: " + wordCount + "\n" +
                        "Character Count: " + charCount + "\n" +
                        "Longest Word: " + longestWord + "\n" +
                        "Average Word Length: " + String.format("%.2f", avgWordLength)
                );

            } catch (IOException ex) {
                resultArea.setText("Error reading file.");
            }
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new FileSizeCalculator();
        });
    }
}