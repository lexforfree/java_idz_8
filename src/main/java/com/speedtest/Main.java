package com.speedtest;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        SpeedTest speedTest = new SpeedTest("http://82.22.174.18:8000/10MB.bin");
        
        System.out.println("SpeedTest CLI - утилита для проверки скорости интернета");
        printHelp();
        
        while (true) {
            System.out.print("\n> ");
            String command = scanner.nextLine().trim().toLowerCase();
            
            switch (command) {
                case "speedtest":
                    speedTest.runTest();
                    break;
                case "help":
                    printHelp();
                    break;
                case "quit":
                    System.out.println("Завершение работы...");
                    return;
                default:
                    System.out.println("Неизвестная команда. Введите 'help' для справки.");
            }
        }
    }
    
    private static void printHelp() {
        System.out.println("\nДоступные команды:");
        System.out.println("  speedtest - Запустить тест скорости");
        System.out.println("  help      - Показать справку");
        System.out.println("  quit      - Выйти из программы");
    }
}
