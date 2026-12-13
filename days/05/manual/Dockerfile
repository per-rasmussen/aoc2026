# Byggs från repots rot:
#   docker build -f days/05/manual/Dockerfile -t advent-day05 .
#   docker run --rm -i advent-day05 --part 1 < .private/inputs/05.txt

FROM maven:3.9-eclipse-temurin-25 AS build
WORKDIR /app
COPY days/05/manual/pom.xml .
COPY days/05/manual/src/ ./src/
COPY days/05/manual/tests/ ./tests/
# Kompilerar, kör testerna och paketerar; ett misslyckat test stoppar bygget.
RUN mvn -q package

FROM eclipse-temurin:25-jre
WORKDIR /app
COPY --from=build /app/target/day05.jar ./day05.jar
USER 65532:65532
ENTRYPOINT ["java", "-jar", "day05.jar"]
