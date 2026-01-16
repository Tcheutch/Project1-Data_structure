package com.digitallibrary.applibrary.util;

import java.util.Scanner;

public final class ConsoleIO {
    private final Scanner sc = new Scanner(System.in);

    public int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = sc.nextLine();
            try {
                return Integer.parseInt(line.trim());
            } catch (NumberFormatException e) {
                System.out.println("Entrée invalide. Donne un nombre.");
            }
        }
    }

    public String readLine(String prompt) {
        System.out.print(prompt);
        return sc.nextLine();
    }
}
