# Wiki : Démarrage sécurisé d'une application Spring Boot avec vérification TCP de la base et chargement `.env`

__Wiki rédigé par l'IA Gemini__

Ce wiki documente la mise en place d'une vérification réseau précoce de la base de données avant l'initialisation JPA/Hibernate, le chargement des variables depuis un fichier `.env`, et la configuration Maven associée.

## 1. Vue d'ensemble du mécanisme

Au démarrage d'une application Spring Boot utilisant Spring Data JPA / Hibernate, la création de l'`EntityManagerFactory` déclenche une tentative de connexion JDBC. Si le serveur de base de données est arrêté, Hibernate peut lever des erreurs tardives (`HHH000247`, `Unable to determine Dialect...`).

Le mécanisme mis en place agit en **trois temps** :

1. **Chargement de `.env` (`Dotenv`)** : les variables locales sont injectées dans les propriétés système (`System.setProperty`) sans écraser les variables d'environnement existantes ou les propriétés JVM.
2. **Initialisation du contexte (`ApplicationContextInitializer`)** : `DbStartUpInitializer` s'exécute avant la création des beans JPA et ouvre une connexion `Socket` TCP (timeout de `2000 ms`) sur `DB_HOST:DB_PORT`.
3. **Arrêt immédiat en cas d'échec** : si la connexion TCP échoue, une `IllegalStateException` est levée, interceptée dans `main(...)`, affichée sur `System.err`, et le processus quitte avec le code `1`.


## 2. Classe `DbStartUpInitializer`

Cette classe vérifie la joignabilité réseau du port de la base avant l'initialisation des beans Spring.

```java
package fr.fms.springshopjpa;

import org.springframework.context.ApplicationContextInitializer;
import org.springframework.context.ConfigurableApplicationContext;

import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.Socket;

public class DbStartUpInitializer implements ApplicationContextInitializer<ConfigurableApplicationContext> {

    @Override
    public void initialize(ConfigurableApplicationContext applicationContext) {
        String dbOS = applicationContext.getEnvironment().getProperty("DB_OS", "MariaDB");
        String host = applicationContext.getEnvironment().getProperty("DB_HOST", "localhost");
        String dbName = applicationContext.getEnvironment().getProperty("DB_Name", "shop");
        int port = Integer.parseInt(applicationContext.getEnvironment().getProperty("DB_PORT", "3306"));

        try (Socket socket = new Socket()) {
            socket.connect(new InetSocketAddress(host, port), 2000);
        } catch (IOException ioException) {
            throw new IllegalStateException(
                    "IMMEDIATE SHUTDOWN: Unable to connect to the " + dbOS + " database named \"" + dbName + "\" on " + host + ":" + port +
                    ". Verify that the " + dbOS + " service is running.",
                    ioException
            );
        }
    }
}
```

### Variables lues par `DbStartUpInitializer`

| Variable | Valeur par défaut | Usage |
| --- | --- | --- |
| `DB_OS` | `MariaDB` | Nom du moteur affiché dans le message d'arrêt |
| `DB_HOST` | `localhost` | Hôte cible de la socket TCP |
| `DB_Name` | `shop` | Nom de la base affiché dans le message d'arrêt *(attention à la casse : `DB_Name` dans le code actuel)* |
| `DB_PORT` | `3306` | Port TCP testé (converti en `int`) |

> **Point d'attention :** `Socket.connect(...)` vérifie qu'un service écoute sur le port TCP indiqué (`host:port`), pas que les identifiants SQL sont valides ni que le schéma `dbName` existe.

## 3. Point d'entrée générique avec `Dotenv` et `SpringApplicationBuilder`

Pour rendre le point d'entrée réutilisable sur n'importe quelle classe principale Spring Boot (`VotreApplication.class`), encapsulez le lancement dans une méthode générique acceptant `Class<?>` (ou `Class<T>`).

```java
package fr.fms.springshopjpa;

import io.github.cdimascio.dotenv.Dotenv;
import org.springframework.boot.builder.SpringApplicationBuilder;

public class SpringBootLauncher {

    public static void launch(Class<?> primarySource, String... args) {
        try {
            Dotenv dotenv = Dotenv.configure()
                    .ignoreIfMissing()
                    .load();

            dotenv.entries().forEach(entry -> {
                if (System.getProperty(entry.getKey()) == null && System.getenv(entry.getKey()) == null) {
                    System.setProperty(entry.getKey(), entry.getValue());
                }
            });

            new SpringApplicationBuilder(primarySource)
                    .initializers(new DbStartUpInitializer())
                    .run(args);
        } catch (Throwable e) {
            System.err.println(e.getMessage());
            System.exit(1);
        }
    }
}
```

### Appel depuis votre classe principale Spring Boot

```java
package fr.fms.springshopjpa;

import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class SpringShopJpaApplication {

    public static void main(String[] args) {
        SpringBootLauncher.launch(SpringShopJpaApplication.class, args);
    }
}
```

## 4. Exemple de fichier `.env` et `application.properties`

### Fichier `.env` (à la racine du projet)

```env
DB_OS=MariaDB
DB_ENGINE=jdbc:mariadb
DB_HOST=localhost
DB_PORT=3306
DB_NAME=<nom base de données>
DB_USERNAME=<nom d'utilisateur>
DB_PASSWORD=<mot de passe de l'utilisateur>
```

### Fichier `src/main/resources/application.properties`

```properties
spring.datasource.url=${DB_ENGINE}://${DB_HOST}:${DB_PORT}/${DB_NAME}
```

## 5. Incorporation de `dotenv-java` dans `pom.xml` et chargement avec Maven

### Ajouter la dépendance dans `pom.xml`

Placez la dépendance `io.github.cdimascio:dotenv-java` à l'intérieur de la balise `<dependencies>` de votre `pom.xml` :

```xml
<dependencies>
    <!-- Autres dépendances (spring-boot-starter-data-jpa, mariadb-java-client, etc.) -->

    <dependency>
        <groupId>io.github.cdimascio</groupId>
        <artifactId>dotenv-java</artifactId>
        <version>3.2.0</version>
    </dependency>
</dependencies>
```

### Charger et résoudre les dépendances avec Maven

1. **En ligne de commande :**
* Télécharger / vérifier les dépendances : `mvn dependency:resolve`
* Forcer la mise à jour depuis les dépôts distants : `mvn test-compile -U`
* *(Si `mvn clean` échoue sous Windows à cause d'un fichier verrouillé dans `target`, fermez les processus utilisant `target` ou exécutez `mvn test-compile -U` sans `clean`.)*


2. **Dans l'IDE (ex. IntelliJ IDEA) :**
* Cliquez sur **Load Maven Changes** (icône de rechargement Maven) ou faites clic droit sur `pom.xml` → **Maven** → **Reload project**.



*Vérification :* la commande Maven se termine avec `BUILD SUCCESS`, le JAR `dotenv-java` est présent dans les dépendances du projet, et l'import `io.github.cdimascio.dotenv.Dotenv` compile sans erreur.