package com.speedtest;

import java.io.BufferedInputStream;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.time.Duration;
import java.time.Instant;

public class SpeedTest {
    private final String fileUrl;
    private static final int BUFFER_SIZE = 8192; // 8KB buffer

    public SpeedTest(String fileUrl) {
        this.fileUrl = fileUrl;
    }

    public void runTest() {
        System.out.println("Запуск теста скорости...");
        
        try {
            URL url = new URL(fileUrl);
            HttpURLConnection connection = (HttpURLConnection) url.openConnection();
            connection.setRequestMethod("GET");
            connection.setConnectTimeout(5000);
            connection.setReadTimeout(30000);

            long fileSize = connection.getContentLengthLong();
            if (fileSize < 0) {
                System.out.println("Не удалось определить размер файла. Продолжаем тест...");
                fileSize = 10 * 1024 * 1024; // Предполагаем размер 10 МБ, если не удалось определить
            }

            System.out.println("Размер тестового файла: " + formatFileSize(fileSize));
            System.out.println("Идёт загрузка...");

            Instant start = Instant.now();
            long totalBytesRead = downloadFile(connection);
            Instant end = Instant.now();

            if (totalBytesRead > 0) {
                double durationInSeconds = Duration.between(start, end).toMillis() / 1000.0;
                double speedMbps = (totalBytesRead * 8) / (durationInSeconds * 1024 * 1024); // в Мбит/с
                double speedMBps = totalBytesRead / (durationInSeconds * 1024 * 1024); // в МБ/с

                System.out.println("\nРезультаты теста:");
                System.out.printf("Скорость загрузки: %.2f МБ/с (%.2f Мбит/с)%n", speedMBps, speedMbps);
                System.out.printf("Время загрузки: %.2f сек%n", durationInSeconds);
                System.out.printf("Загружено: %s%n", formatFileSize(totalBytesRead));
            }

        } catch (IOException e) {
            System.out.println("Ошибка: не удалось подключиться к серверу. Проверьте подключение к интернету.");
        }
    }

    private long downloadFile(HttpURLConnection connection) throws IOException {
        long totalBytesRead = 0;
        byte[] buffer = new byte[BUFFER_SIZE];
        int bytesRead;

        try (BufferedInputStream in = new BufferedInputStream(connection.getInputStream())) {
            while ((bytesRead = in.read(buffer, 0, BUFFER_SIZE)) != -1) {
                totalBytesRead += bytesRead;
            }
        }
        return totalBytesRead;
    }

    private String formatFileSize(long bytes) {
        if (bytes < 1024) {
            return bytes + " байт";
        } else if (bytes < 1024 * 1024) {
            return String.format("%.2f КБ", bytes / 1024.0);
        } else {
            return String.format("%.2f МБ", bytes / (1024.0 * 1024.0));
        }
    }
}
