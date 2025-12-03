# Используем официальный образ OpenJDK 11
FROM openjdk:11-jre-slim

# Устанавливаем рабочую директорию
WORKDIR /app

# Копируем JAR-файл
COPY speedtest-cli.jar /app/

# Устанавливаем переменные окружения по умолчанию
ENV TEST_FILE_URL="https://speedtest.tele2.net/10MB.zip"

# Создаем точку входа, которая будет использовать переменную окружения
ENTRYPOINT ["sh", "-c", "java -jar speedtest-cli.jar --test-file-url=${TEST_FILE_URL}"]

# Метка для образа
LABEL maintainer="Ваше имя <ваш.email@example.com>"
LABEL version="1.0"
LABEL description="SpeedTest CLI утилита для проверки скорости интернета"
