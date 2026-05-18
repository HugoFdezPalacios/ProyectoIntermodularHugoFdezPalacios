FROM eclipse-temurin:17-jdk-alpine

WORKDIR /app

# Copiar solo lo necesario primero (cache Docker)
COPY pom.xml .
COPY .mvn .mvn
COPY mvnw .

RUN chmod +x mvnw

# Descargar dependencias (capa cacheable)
RUN ./mvnw dependency:resolve

# Ahora código fuente
COPY src ./src

# Build final
RUN ./mvnw clean package -DskipTests

EXPOSE 8080

CMD ["java", "-jar", "target/rest-0.0.1-SNAPSHOT.jar"]