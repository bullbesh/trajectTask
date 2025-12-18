package org.example;

import java.util.Scanner;


public class Time {
    // Scanner scanner = new Scanner(new File("src/main/resources/traject1.txt"));
    private String input;
    Scanner s = new Scanner(System.in);

    public void setTime(String input) {
        this.input = input;
    }

    public String getTime() {
        return input;
    }
}
