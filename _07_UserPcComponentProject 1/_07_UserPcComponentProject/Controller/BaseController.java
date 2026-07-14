package com.barisd._07_UserPcComponentProject.Controller;

import java.util.Scanner;

import static com.barisd._07_UserPcComponentProject.utility.Util.ANSI_RED;
import static com.barisd._07_UserPcComponentProject.utility.Util.ANSI_RESET;

public abstract class BaseController implements AutoCloseable {
    private final Scanner scanner;

    public BaseController() {
        this.scanner = new Scanner(System.in);
    }
    protected String readString(String prompt) {
        String deger = "";
        boolean gecerliDeger = false;

        while (!gecerliDeger) {
            System.out.println(prompt);
            deger = scanner.nextLine().trim();

            if (!deger.isEmpty()) {
                gecerliDeger = true;
            } else {
                System.out.println("Boş değer girilemez. Lütfen tekrar deneyin.");
            }
        }
        return deger;
    }
    protected int readInt(String title) {
        System.out.print(title + " ");

        while (true) {
            try {
                if (scanner.hasNextInt()) {
                    int value = scanner.nextInt();
                    scanner.nextLine();
                    return value;
                }
                printErrorMessage("Geçersiz giriş! Lütfen sadece sayı giriniz.");
                System.out.print(title + " ");
                scanner.nextLine();
            } catch (Exception e) {
                printErrorMessage("Terminalden değer alırken hata meydana geldi.");
                scanner.nextLine();
            }
        }
    }
    protected void printErrorMessage(String message) {
        System.out.println(ANSI_RED + message + ANSI_RESET);
    }

    @Override
    public void close() {
        scanner.close();
    }
}