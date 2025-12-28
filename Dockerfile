FROM eclipse-temurin:17-jdk

WORKDIR /app

COPY src ./src

RUN javac src/library/management/system/*.java

CMD ["java", "-cp", "src", "library.management.system.MainApp"]
