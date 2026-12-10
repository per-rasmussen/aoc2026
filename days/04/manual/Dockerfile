# Byggs från repots rot:
#   docker build -f days/04/manual/Dockerfile -t advent-day04 .
#   docker run --rm -i advent-day04 --part 1 < .private/inputs/04.txt

FROM maven:3.9-eclipse-temurin-25 AS build
WORKDIR /app
COPY days/04/manual/pom.xml .
COPY days/04/manual/src/ ./src/
COPY days/04/manual/tests/ ./tests/
# Kompilerar, kör testerna och paketerar; ett misslyckat test stoppar bygget.
RUN mvn -q package

FROM eclipse-temurin:25-jre
WORKDIR /app
COPY --from=build /app/target/day04.jar ./day04.jar
USER 65532:65532
ENTRYPOINT ["java", "-jar", "day04.jar"]
