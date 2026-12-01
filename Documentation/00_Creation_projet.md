## Dans intelliJ

A la racine du projet 

```
./mvnw clean verify
```

## Traces de la création des 2 tables Article et Category

```bash
Hibernate: 
    create table article (
        id integer not null auto_increment,
        brand varchar(255),
        name varchar(255),
        price float(53) not null,
        primary key (id)
    ) engine=InnoDB
Hibernate: 
    create table category (
        id integer not null auto_increment,
        name varchar(255),
        primary key (id)
    ) engine=InnoDB
   ```

## Implémenter un loger

### Procédure : implémenter et utiliser un logger SLF4J en Java

1. **Importer SLF4J** dans la classe cible (`Logger` et `LoggerFactory`).
2. **Déclarer la constante `log**` liée à la classe courante (`private static final Logger log = ...`).
3. **Appeler `log.<niveau>(...)**` dans vos méthodes pour tracer l'exécution (`info`, `debug`, `warn`, `error`).

#### 1. Importer les classes SLF4J

```java
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
```

#### 2. Déclarer le logger dans la classe

```java
private static final Logger log = LoggerFactory.getLogger(MaClasse.class);
```

#### 3. Écrire les messages de log

```java
log.info("Message informatif");
log.info("Valeur : {}", valeur);
log.warn("Avertissement : {}", detail);
log.error("Erreur survenue : {}", raison);
```

*Vérification :* exécutez la classe ; chaque appel affiche l'horodatage, le niveau, le nom de la classe et le message dans la console.

## Implement a MariaDB SQL TEXT column in a Java entity

Add `@Column(columnDefinition = "TEXT")` to `description`. MariaDB will use a `TEXT` column when Hibernate creates the table:

```java
import jakarta.persistence.Column;

// ...

@Column(columnDefinition = "TEXT")
private String description;
```

Keep the field as `String`; Hibernate will store and retrieve it normally. You don’t need `@Lob` for this mapping.

This setting affects schema generation. If the table already exists, update the column in MariaDB yourself or use a database migration, since Hibernate may not alter existing columns automatically. `TEXT` holds up to 65,535 bytes, so the number of characters it can hold depends on the character set. <citation src="5"></citation>

## Diminuer ce qui est afficher dans le console SPRING

__aplications.properties :__
```
spring.jpa.show-sql=false
spring.jpa.properties.hibernate.format_sql=true

# Limiter les logs globaux et garder INFO sur votre package
logging.level.root=WARN
logging.level.org.springframework=WARN
logging.level.org.hibernate=WARN
logging.level.fr.fms.springshopjpa=INFO
spring.main.banner-mode=off
```