# Utiliser une image de base Java 17 avec Maven pour la construction
FROM maven:3.8.4-openjdk-17-slim AS build

# Copier le code source dans l'image
COPY src /usr/src/app/src
COPY pom.xml /usr/src/app

# Construire l'application sans exécuter les tests
RUN mvn -f /usr/src/app/pom.xml clean package -DskipTests

# Utiliser l'image Java 17 pour exécuter l'application
FROM openjdk:17-jdk-slim

# Copier le fichier JAR depuis l'étape de construction vers l'image finale
COPY --from=build /usr/src/app/target/paiement-de-ticket-0.0.1-SNAPSHOT.jar /app.jar

# Exposer le port sur lequel l'application s'exécute (si votre application utilise un port différent, modifiez-le ici)
EXPOSE 18000

# Commande pour exécuter l'application avec les paramètres personnalisés pour la base de données PostgreSQL
ENTRYPOINT ["java", "-jar", "/app.jar", "--spring.datasource.url=jdbc:postgresql://31.207.37.61:5432/kartisonline","--spring.datasource.username=postgres", "--spring.datasource.password=paiementbillet"]



