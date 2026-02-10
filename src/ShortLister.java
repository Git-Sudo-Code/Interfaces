import javax.swing.*;
import java.io.*;
import java.util.Scanner;

public class ShortLister {
    public static void main(String[] args) {
        JFileChooser chooser = new JFileChooser();
        ShortWordFilter filter = new ShortWordFilter();

        try {
            if (chooser.showOpenDialog(null) == JFileChooser.APPROVE_OPTION) {
                File selectedFile = chooser.getSelectedFile();
                Scanner reader = new Scanner(selectedFile);

                System.out.println("Short words (length < 5) in: " + selectedFile.getName());
                System.out.println("-------------------------------------------------");

                while (reader.hasNext()) {
                    String word = reader.next();
                    if (filter.accept(word)) {
                        System.out.println(word);
                    }
                }
                reader.close();
            }
        } catch (FileNotFoundException e) {
            System.out.println("File not found!");
        }
    }
}