package ui;

import java.io.FileNotFoundException;

public class Main {
    public static void main(String[] args) {
        try {
            new CollectionApp();
        } catch (FileNotFoundException e) {
            System.out.println("\nCannot run application: file not found");
        }
    }
}
