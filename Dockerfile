FROM eclipse-temurin:17-jdk

WORKDIR /app

COPY src ./src

RUN javac src/library/management/system/*.java

HEALTHCHECK CMD java -version || exit 1

CMD ["java", "-cp", "src", "library.management.system.MainApp"]
