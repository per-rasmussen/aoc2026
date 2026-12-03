# Byggs från repots rot:
#   docker build -f days/01/manual/Dockerfile -t advent-day01 .
#   docker run --rm -i advent-day01 --part 1 < .private/inputs/01.txt

FROM maven:3.9-eclipse-temurin-25 AS build
WORKDIR /app
COPY days/01/manual/pom.xml .
COPY days/01/manual/src/ ./src/
COPY days/01/manual/tests/ ./tests/
# Kompilerar, kör testerna och paketerar; ett misslyckat test stoppar bygget.
RUN mvn -q package

FROM eclipse-temurin:25-jre
WORKDIR /app
COPY --from=build /app/target/day01.jar ./day01.jar
USER 65532:65532
ENTRYPOINT ["java", "-jar", "day01.jar"]
