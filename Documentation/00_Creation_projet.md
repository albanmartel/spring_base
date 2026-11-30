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