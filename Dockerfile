
# imagen base con java 17 para ejecutar spring boot
FROM eclipse-temurin:17-jdk

# directorio de trabajo dentro del contenedor
WORKDIR /app

# se copia el jar generado por maven dentro del contenedor
#asegurarse que el jar se llame app.jar o cambiar esta linea
COPY target/app.jar /app/app.jar

# comando que se ejecuta cuando el contenedor arranca
ENTRYPOINT ["java","-jar","/app/app.jar"]
