import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;


public class Lab5_6 {


   public static void main(String[] args) {


       JFrame frame = new JFrame("Save File with JFileChooser");
       frame.setSize(500, 400);
       frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
       JMenuBar menuBar = new JMenuBar();
       JMenu menuFile = new JMenu("File");
       
       JMenuItem itemsave = new JMenuItem("Save");
       JMenuItem itemquit = new JMenuItem("Quit");
       
       menuFile.add(itemsave);
       menuFile.add(itemquit);
       menuBar.add(menuFile);       
       
       JTextArea textArea = new JTextArea();
       JScrollPane scrollPane = new JScrollPane(textArea);
       
       itemsave.addActionListener(new ActionListener() {
           public void actionPerformed(ActionEvent e) {


               JFileChooser fileChooser = new JFileChooser();
               int result = fileChooser.showSaveDialog(frame);


               if (result == JFileChooser.APPROVE_OPTION) {
                   File file = fileChooser.getSelectedFile();


                   try {
                       PrintWriter writer = new PrintWriter(file);
                       writer.write(textArea.getText());
                       writer.close();


                       JOptionPane.showMessageDialog(frame,
                               "Save file successfully.");
                   } catch (IOException ex) {
                       JOptionPane.showMessageDialog(frame,
                               "Error. Unable to save file.");
                   }
               }
           }
       });
       
       itemquit.addActionListener(new ActionListener() {
           public void actionPerformed(ActionEvent e) {
        	   System.exit(0);
           }
       });
  

       frame.setLayout(new BorderLayout());
       frame.add(scrollPane, BorderLayout.CENTER);
       frame.add(menuBar, BorderLayout.NORTH);


       frame.setVisible(true);
   }
}