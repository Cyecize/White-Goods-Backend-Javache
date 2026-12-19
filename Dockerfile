FROM maven:3.9.12-eclipse-temurin-25-alpine AS builder
WORKDIR /build
COPY pom.xml lombok.config ./
RUN mvn -B -q dependency:go-offline || true
COPY src ./src
RUN mvn -B -q -DskipTests clean package

FROM eclipse-temurin:25-jre-alpine
WORKDIR /app
RUN addgroup -g 1001 -S app && adduser -u 1001 -S app -G app
COPY --from=builder /build/target/white-goods-*.jar /app/white-goods.jar
COPY --from=builder /build/target/lib /app/lib
RUN mkdir -p /app/javache_assets /logs && chown -R app:app /app /logs
USER app
ENV ASSETS_DIR_NAME=../javache_assets \
    VISITOR_LOGS_RELATIVE_LOCATION=../../logs/visitors
WORKDIR /
EXPOSE 8000
ENTRYPOINT ["sh", "-c", "exec java --add-opens java.base/java.time=ALL-UNNAMED --add-opens java.base/java.lang=ALL-UNNAMED --add-opens java.base/java.util=ALL-UNNAMED --add-opens java.base/java.math=ALL-UNNAMED --add-opens java.base/java.text=ALL-UNNAMED $JAVA_OPTS -jar /app/white-goods.jar"]
