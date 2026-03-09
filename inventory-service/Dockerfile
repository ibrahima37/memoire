# Image de base Java
FROM eclipse-temurin:17-jdk

# Répertoire de travail
WORKDIR /app

# Copier le jar généré par Maven
COPY target/*.jar app.jar

# Commande de lancement
ENTRYPOINT ["java","-jar","/app/app.jar"]
