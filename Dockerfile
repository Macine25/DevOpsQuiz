FROM eclipse-temurin:21-jre
WORKDIR /app
COPY build/classes/ /app/classes/
RUN mkdir -p /app/data
VOLUME /app/data
CMD ["java", "-cp", "/app/classes", "Main"]
