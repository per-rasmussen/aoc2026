# Byggs från repots rot:
#   docker build -f days/02/manual/Dockerfile -t advent-day02 .
#   docker run --rm -i advent-day02 --part 1 < .private/inputs/02.txt

FROM maven:3.9-eclipse-temurin-25 AS build
WORKDIR /app
COPY days/02/manual/pom.xml .
COPY days/02/manual/src/ ./src/
COPY days/02/manual/tests/ ./tests/
# Kompilerar, kör testerna och paketerar; ett misslyckat test stoppar bygget.
RUN mvn -q package

FROM eclipse-temurin:25-jre
WORKDIR /app
COPY --from=build /app/target/day02.jar ./day02.jar
USER 65532:65532
ENTRYPOINT ["java", "-jar", "day02.jar"]
