import java.awt.BorderLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import javax.swing.*;

public class Lab5_8 {
    public static void main(String[] args) {
        final File[] currentFile = {null}; 

        JFrame frame = new JFrame("เจตนิพัทธ์ มงคลศิลป์ 68160014 n08");
        frame.setSize(500, 300);
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JTextArea textArea = new JTextArea(8, 30);
        JScrollPane scrollPane = new JScrollPane(textArea);
        textArea.setLineWrap(true);
        textArea.setWrapStyleWord(true);

        JMenuBar menubar = new JMenuBar();
        JMenu menufile = new JMenu("File");
        JMenuItem itemnew = new JMenuItem("New");
        JMenuItem itemopen = new JMenuItem("Open");
        JMenuItem itemsave = new JMenuItem("Save");
        JMenuItem itemsaveas = new JMenuItem("Save As");
        JMenuItem itemexit = new JMenuItem("Exit");

        itemnew.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                textArea.setText("");
                currentFile[0] = null;
                frame.setTitle("เจตนิพัทธ์ มงคลศิลป์ 68160014 n08");
            }
        });

        itemopen.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                JFileChooser fileChooser = new JFileChooser();
                if (fileChooser.showOpenDialog(frame) == JFileChooser.APPROVE_OPTION) {
                    File file = fileChooser.getSelectedFile();
                    currentFile[0] = file;
                    try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
                        textArea.setText("");
                        String line;
                        while ((line = reader.readLine()) != null) {
                            textArea.append(line + "\n");
                        }
                        frame.setTitle("Text Editor - " + file.getName());
                    } catch (IOException ex) {
                        JOptionPane.showMessageDialog(frame, "Error reading file", "Error", JOptionPane.ERROR_MESSAGE);
                    }
                }
            }
        });

        itemsave.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                if (currentFile[0] != null) {
                    saveContent(currentFile[0], textArea, frame);
                } else {
                    JFileChooser fileChooser = new JFileChooser();
                    if (fileChooser.showSaveDialog(frame) == JFileChooser.APPROVE_OPTION) {
                        currentFile[0] = fileChooser.getSelectedFile();
                        saveContent(currentFile[0], textArea, frame);
                        frame.setTitle("Text Editor - " + currentFile[0].getName());
                    }
                }
            }
        });

        itemsaveas.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                JFileChooser fileChooser = new JFileChooser();
                if (fileChooser.showSaveDialog(frame) == JFileChooser.APPROVE_OPTION) {
                    currentFile[0] = fileChooser.getSelectedFile();
                    saveContent(currentFile[0], textArea, frame);
                    frame.setTitle("Text Editor - " + currentFile[0].getName());
                }
            }
        });

        itemexit.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                System.exit(0);
            }
        });

        menufile.add(itemnew);
        menufile.add(itemopen);
        menufile.add(itemsave);
        menufile.add(itemsaveas);
        menufile.add(itemexit);
        menubar.add(menufile);

        frame.add(scrollPane, BorderLayout.CENTER);
        frame.add(menubar, BorderLayout.NORTH);
        frame.setVisible(true);
    }

    private static void saveContent(File file, JTextArea textArea, JFrame frame) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(file))) {
            writer.write(textArea.getText());
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(frame, "Error saving file", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}