# Imagen base oficial de Temurin 17 (multi-arch)
FROM eclipse-temurin:17-jammy

# Crear grupo y usuario rootless
RUN addgroup --system devopsc && adduser --system --ingroup devopsc admin

# Directorio de la app
WORKDIR /app

# Recibir el jar como argumento
ARG JAR_FILE

# Copiar el jar
COPY ${JAR_FILE} app.jar

# Dar permisos al usuario rootless
RUN chown -R admin:devopsc /app

# Cambiar a usuario rootless
USER admin

# Exponer puerto
EXPOSE 8080

# Ejecutar el jar
ENTRYPOINT ["sh", "-c", "java $JAVA_OPTS -jar /app/app.jar"]
