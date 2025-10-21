FROM eclipse-temurin:17-jre
WORKDIR /app

# Copia o JAR gerado pelo Gradle
COPY build/libs/consumer-app.jar /app/consumer-app.jar

# Expondo porta padrão da aplicação
EXPOSE 8080

# Comando de inicialização
ENTRYPOINT ["java", "-jar", "/app/consumer-app.jar"]
