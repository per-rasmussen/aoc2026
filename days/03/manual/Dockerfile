# Byggs från repots rot:
#   docker build -f days/03/manual/Dockerfile -t advent-day03 .
#   docker run --rm -i advent-day03 --part 1 < .private/inputs/03.txt

FROM maven:3.9-eclipse-temurin-25 AS build
WORKDIR /app
COPY days/03/manual/pom.xml .
COPY days/03/manual/src/ ./src/
COPY days/03/manual/tests/ ./tests/
# Kompilerar, kör testerna och paketerar; ett misslyckat test stoppar bygget.
RUN mvn -q package

FROM eclipse-temurin:25-jre
WORKDIR /app
COPY --from=build /app/target/day03.jar ./day03.jar
USER 65532:65532
ENTRYPOINT ["java", "-jar", "day03.jar"]
