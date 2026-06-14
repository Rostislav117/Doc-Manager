# Этап 1: Сборка приложения
FROM maven:3.9.6-eclipse-temurin-21 AS build
WORKDIR /app

# Копируем настройки проекта и исходный код
COPY pom.xml .
COPY src ./src

# Собираем свежий JAR-файл, игнорируя тесты для скорости
RUN mvn clean package -DskipTests

# Этап 2: Запуск приложения
FROM eclipse-temurin:21-jre
WORKDIR /app

# Копируем собранный JAR-файл из предыдущего этапа
COPY --from=build /app/target/*.jar app.jar

EXPOSE 8081
ENTRYPOINT ["java", "-jar", "app.jar"]