FROM python:3.9-slim

WORKDIR /app

# Установка зависимостей
RUN apt-get update && apt-get install -y \
    && rm -rf /var/lib/apt/lists/*

# Создаем тестовый файл (10 МБ)
RUN dd if=/dev/zero of=/app/10MB.bin bs=1M count=10

# Копируем скрипт сервера
COPY server.py /app/

# Открываем порт 8000
EXPOSE 8000

# Запускаем сервер
CMD ["python3", "server.py"]
