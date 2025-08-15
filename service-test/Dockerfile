# Usamos una imagen de OpenJDK 21 como base
FROM eclipse-temurin:21-jdk-alpine

# Directorio de la app dentro del contenedor
WORKDIR /app

# Copiamos el jar generado por Maven al contenedor
COPY target/service-test-0.0.1-SNAPSHOT.jar app.jar

# Exponemos el puerto en el que corre la app
EXPOSE 8080

# Comando para ejecutar la app
ENTRYPOINT ["java","-jar","app.jar"]