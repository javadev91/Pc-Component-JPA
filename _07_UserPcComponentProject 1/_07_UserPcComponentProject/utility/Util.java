package com.barisd._07_UserPcComponentProject.utility;

import java.io.File;
import java.io.IOException;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Util {
    //region Renkler
    public static final String ANSI_RESET = "\u001B[0m";
    public static final String ANSI_BLACK = "\u001B[30m";
    public static final String ANSI_RED = "\u001B[31m";
    public static final String ANSI_GREEN = "\u001B[32m";
    public static final String ANSI_YELLOW = "\u001B[33m";
    public static final String ANSI_BLUE = "\u001B[34m";
    public static final String ANSI_PURPLE = "\u001B[35m";
    public static final String ANSI_CYAN = "\u001B[36m";
    public static final String ANSI_WHITE = "\u001B[37m";
    private static Scanner scanner = new Scanner(System.in);

    //endregion


    //region DegerAlma
    public static int intDegerAl(String mesaj, int min, int max) {
        int deger = 0;
        boolean gecerliDeger = false;

        while (!gecerliDeger) {
            try {
                writeMenuItemBlue(mesaj);
                deger = scanner.nextInt();
                scanner.nextLine();

                if (deger >= min && deger <= max) {
                    gecerliDeger = true;
                } else {
                    System.out.println("Lütfen " + min + " ile " + max + " arasında bir değer giriniz.");
                }
            } catch (InputMismatchException e) {
                System.out.println("Lütfen geçerli bir sayı giriniz.");
                scanner.nextLine();
            }
        }

        return deger;
    }

    public static int intDegerAl(String message) {
        while (true) {
            try {
                System.out.print(message);
                int value = scanner.nextInt();
                scanner.nextLine();
                return value;
            } catch (Exception e) {
                System.out.println("Lütfen geçerli bir sayı giriniz.");
                scanner.nextLine();
            }
        }
    }

    public static LocalTime localTimeDegerAl(String message) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm"); // Saat formatı
        while (true) {
            try {
                System.out.print(message);
                String timeString = scanner.nextLine();
                LocalTime time = LocalTime.parse(timeString, formatter); // Formatla geçerli LocalTime'a dönüştür
                return time;
            } catch (Exception e) {
                System.out.println("Lütfen geçerli bir saat giriniz (HH:mm).");
            }
        }
    }

    public static LocalDate localDateDegerAl(String message) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd"); // Tarih formatı
        while (true) {
            try {
                System.out.print(message);
                String dateString = scanner.nextLine();
                LocalDate date = LocalDate.parse(dateString, formatter); // Formatla geçerli LocalDate'a dönüştür
                return date;
            } catch (Exception e) {
                System.out.println("Lütfen geçerli bir tarih giriniz (yyyy-MM-dd).");
            }
        }
    }
    
    public static double doubleDegerAl(String message) {
        while (true) {
            try {
                System.out.print(message);
                double value = scanner.nextDouble();
                scanner.nextLine();
                return value;
            } catch (Exception e) {
                System.out.println("Lütfen geçerli bir sayı giriniz.");
                scanner.nextLine();
            }
        }
    }

    public static String stringDegerAl(String mesaj) {
        String deger = "";
        boolean gecerliDeger = false;

        while (!gecerliDeger) {
            writeMenuItemBlue(mesaj);
            deger = scanner.nextLine().trim();

            if (!deger.isEmpty()) {
                gecerliDeger = true;
            } else {
                System.out.println("Boş değer girilemez. Lütfen tekrar deneyin.");
            }
        }

        return deger;
    }

    //endregion

    //region Renkli Yazdır
    public static void writeMenuItem(String item) {
        System.out.println(ANSI_GREEN + item + ANSI_RESET);
    }

    public static void writeMenuItemRed(String item) {
        System.out.println(ANSI_RED + item + ANSI_RESET);
    }

    public static void writeMenuItemBlue(String item) {
        System.out.print(ANSI_BLUE + item + ANSI_RESET);
    }

    public static void printInColor(String text, String color) {
        System.out.println(color + text + ANSI_RESET);
    }

    public static void printColor(String text, String color) {
        System.out.println(color + text + ANSI_RESET);
    }

    public static void printGreen(String text) {
        System.out.println(ANSI_GREEN + text + ANSI_RESET);
    }

    public static void printRed(String text) {
        System.out.println(ANSI_RED + text + ANSI_RESET);
    }

    public static void printBlue(String text) {
        System.out.println(ANSI_BLUE + text + ANSI_RESET);
    }

    public static void printYellow(String text) {
        System.out.println(ANSI_YELLOW + text + ANSI_RESET);
    }

    public static void printPurple(String text) {
        System.out.println(ANSI_PURPLE + text + ANSI_RESET);
    }

    public static void printCyan(String text) {
        System.out.println(ANSI_CYAN + text + ANSI_RESET);
    }

    public static void printBlack(String text) {
        System.out.println(ANSI_BLACK + text + ANSI_RESET);
    }

    //endregion

    public static void baslikYazdir(String baslik) {
        int satirUzunlugu = 50; // Daha uzun bir satır uzunluğu
        String yildiz = "*";

        // Başlık uzunluğu kontrolleri
        int baslikUzunlugu = baslik.length();

        // Eğer başlık satır uzunluğundan uzunsa kısalt
        if (baslikUzunlugu > satirUzunlugu - 4) { //
            baslik = baslik.substring(0, satirUzunlugu - 7) + "...";
            baslikUzunlugu = baslik.length();
        }

        String ustSatir = yildiz.repeat(satirUzunlugu);
        System.out.println(ANSI_YELLOW + ustSatir);

        int bosluklarToplami = satirUzunlugu - baslikUzunlugu - 2; // 2 tane * için

        // Negatif değer kontrolü
        if (bosluklarToplami < 0) {
            bosluklarToplami = 0;
        }

        // Tek/çift durumu kontrolü
        int solBosluk = bosluklarToplami / 2;
        int sagBosluk = bosluklarToplami - solBosluk;

        String baslikSatiri = yildiz +
                (solBosluk > 0 ? " ".repeat(solBosluk) : "") +
                baslik +
                (sagBosluk > 0 ? " ".repeat(sagBosluk) : "") +
                yildiz;

        System.out.println(baslikSatiri);

        // Alt satır
        System.out.println(ustSatir + ANSI_RESET);
    }

    public static void enteraBas() {
        System.out.println("Ana menü için [Enter] basınız.");
        scanner.nextLine();
    }

    public static void printImage(String imagePath) {
        try {
            // Resim dosyasını okuma
            System.out.println("Geçerli çalışma dizini: " + System.getProperty("user.dir"));

            File file = new File("src\\RestoranRezervasyonSistemi\\util\\Image\\" + imagePath);
            Scanner scanner = new Scanner(file);

            // Resmi satır satır okuma ve terminale yazdırma
            while (scanner.hasNextLine()) {
                System.out.println(scanner.nextLine());
            }

            scanner.close();
        } catch (IOException e) {
            System.out.println("Resim dosyası okunamadı: " + e.getMessage());
        }
    }
}