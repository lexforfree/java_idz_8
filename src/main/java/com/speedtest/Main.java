package com.speedtest;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        String defaultUrl = "http://82.22.174.18:8000/10MB.bin";
        String cliUrl = parseTestFileUrl(args);

        // Non-interactive mode: URL was provided via CLI, run once and exit
        if (cliUrl != null) {
            SpeedTest speedTest = new SpeedTest(cliUrl);
            System.out.println("SpeedTest CLI - утилита для проверки скорости интернета");
            System.out.println("Используется URL из аргумента командной строки: " + cliUrl);
            speedTest.runTest();
            return;
        }

        // Interactive mode (default)
        Scanner scanner = new Scanner(System.in);
        SpeedTest speedTest = new SpeedTest(defaultUrl);

        System.out.println("SpeedTest CLI - утилита для проверки скорости интернета");
        printHelp();

        while (true) {
            System.out.print("\n> ");
            if (!scanner.hasNextLine()) {
                // No more input (e.g., run without TTY) — exit gracefully
                System.out.println("\nВходные данные недоступны. Завершение работы...");
                return;
            }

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

    private static String parseTestFileUrl(String[] args) {
        if (args == null || args.length == 0) {
            return null;
        }

        for (int i = 0; i < args.length; i++) {
            String arg = args[i];
            if (arg.startsWith("--test-file-url=")) {
                return arg.substring("--test-file-url=".length());
            }
            if (arg.equals("--test-file-url") && i + 1 < args.length) {
                return args[i + 1];
            }
        }
        return null;
    }
}
