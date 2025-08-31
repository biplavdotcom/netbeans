/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package exam;

/**
 *
 * @author sundippahimlimbu
 */
import java.io.*;

public class ThrowsExample {

    // Method declares it throws IOException
    static void readFile(String fileName) throws IOException {
        FileReader fr = new FileReader(fileName);  // May throw FileNotFoundException (subclass of IOException)
        fr.close();
    }

    public static void main(String[] args) {
        try {
            readFile("nonexistent.txt");  // This file doesn't exist
        } catch (IOException e) {
            System.out.println("Exception caught in main: " + e);
        }
    }
}
