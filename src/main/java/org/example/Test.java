package org.example;

import org.apache.commons.io.FilenameUtils;

import java.io.BufferedReader;
import java.io.File;
import java.io.InputStreamReader;
import java.util.Scanner;

public class Test {

    public static void printMenu() {
        System.out.println("\n=== Menu ===");
        System.out.println("0. Exit");
        System.out.println("1. Get file extension");
        System.out.println("2. Get absolute path");
        System.out.println("3. Change file");
        System.out.println("4. Get absolute path");
        System.out.println("5. Time");
        System.out.println("6. Coordinates X");
        System.out.println("7. Coordinates Y");
        System.out.println("8. Coordinates Z");
        System.out.println("9. Path traveled");
        System.out.println("10. Moving from the start point");
    }

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        System.out.println("Enter the Path: ");
        String path = br.readLine();
        File file = new File(path);
        while (true) {
//          printMenu();
            System.out.print("Select option >> ");
            String userchoice = br.readLine();

            switch (userchoice) {
                case "0":
                    // exit
                    System.out.println("Program stopped");
                    System.exit(0);
                    break;
                case "1":
                    // extension
                    System.out.println(FilenameUtils.getExtension(path));
                    break;
                case "2":
                    // abs path
                    System.out.println(path);
                    break;
                case "3":
                    // entire file
                    Scanner sc = new Scanner(file);
                    while (sc.hasNextLine()) {
                        System.out.println(sc.nextLine());
                    }
                    break;
                case "4":
                    // change file path
                    // ...
                    break;
                case "5":
                    // time
                default:
                    System.out.println("Invalid option");
                    break;
            }
        }
    }
}