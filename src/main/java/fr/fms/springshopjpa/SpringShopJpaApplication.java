package fr.fms.springshopjpa;

// It imports Dotenv to load and read variables from a .env file in Java.

import io.github.cdimascio.dotenv.Dotenv;

import fr.fms.springshopjpa.dao.ArticleRepository;
import fr.fms.springshopjpa.dao.CategoryRepository;
import fr.fms.springshopjpa.entities.Article;
import fr.fms.springshopjpa.entities.Category;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

// To use Logger
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

// Optional is used to represent a value that may or may not be present
import java.util.Optional;

import org.springframework.boot.builder.SpringApplicationBuilder;

/**
 * Main entry point for the Spring Shop JPA application.
 *
 * <p>This class is detected and configured by Spring Boot. By implementing
 * {@link CommandLineRunner}, it can run initialization logic after the
 * application context has been loaded.</p>
 */
@SpringBootApplication
public class SpringShopJpaApplication implements CommandLineRunner {
    private final ArticleRepository articleRepository;
    private final CategoryRepository categoryRepository;
    private static final Logger log = LoggerFactory.getLogger(SpringShopJpaApplication.class);

    public SpringShopJpaApplication(ArticleRepository articleRepository, CategoryRepository categoryRepository) {
        this.articleRepository = articleRepository;
        this.categoryRepository = categoryRepository;
    }

    /**
     * Starts the Spring Boot application.
     *
     * <p>Loads values from a {@code .env} file, if one is available, and adds them
     * as system properties only when the same key is not already defined as a
     * system property or environment variable. Then it launches the application
     * with the database startup initializer.</p>
     *
     * @param args command-line arguments passed to the application
     */
    public static void main(String[] args) {
        try {
            // Configure dotenv to ignore a missing .env file, then load its entries.
            Dotenv dotenv = Dotenv.configure()
                    .ignoreIfMissing()
                    .load();

            // Process each key-value pair loaded from the .env file.
            dotenv.entries().forEach(entry -> {
                // Use the .env value only if neither a Java system property nor
                // an operating-system environment variable already defines this key.
                if (System.getProperty(entry.getKey()) == null
                        && System.getenv(entry.getKey()) == null) {
                    // Make the .env value available as a Java system property.
                    System.setProperty(entry.getKey(), entry.getValue());
                }
            });

            // Build and start the Spring Boot application, registering the
            // database startup initializer before running it with the supplied arguments.
            new SpringApplicationBuilder(SpringShopJpaApplication.class)
                    .initializers(new DbStartUpInitializer())
                    .run(args);

        } catch (Throwable e) {
            // Print the error message to standard error and exit with a failure status.
            System.err.println(e.getMessage());
            System.exit(1);
        }
    }

    /**
     * Executes initialization logic after the Spring application context
     * has been loaded.
     *
     * @param args command-line arguments passed to the application
     * @throws Exception if an error occurs during initialization
     */
    @Override
    public void run(String... args) throws Exception {
        System.out.println("Lancement du run");
        log.info("Application ready, starting processing...");
        log.info("If this hasn't been done yet, Enter data into the database.");
        if (categoryRepository.count() == 0 && articleRepository.count() == 0) {
            log.info("Database is empty: insert initial data");
            Category osCategory = new Category("Systèmes d'exploitation");
            Category hardWareCategory = new Category("Matériel informatique");
            Category smartphoneCategory = new Category("Smartphone");
            Category pcCategory = new Category("PC");
            Category tabletCategory = new Category("Tablette");
            Category bookCategory = new Category("Book");
            categoryRepository.save(osCategory);
            categoryRepository.save(hardWareCategory);
            categoryRepository.save(smartphoneCategory);
            categoryRepository.save(pcCategory);
            categoryRepository.save(tabletCategory);
            categoryRepository.save(bookCategory);

            articleRepository.save(new Article(
                    "Fenetose 12",
                    "MicroProgramm",
                    "Un système dédié aux PC quasi monopole des PC du monde occidental.",
                    150,
                    osCategory
                    )
            );
            articleRepository.save(new Article(
                    "Void Linux 26",
                    "Linux",
                    "Un systèm opensource",
                    10,
                    osCategory
                    )
            );
            articleRepository.save(new Article(
                    "Souris gamin PRO X2 Superstrike Blanc et Noir",
                    "LogiSketch",
                    "Une souris conçue pour la précision : le capteur HERO 2 de cette souris gaming pour PC offre un suivi ",
                    99.99,
                    hardWareCategory
                    )
            );
            articleRepository.save(new Article(
                    "50 x DVD-R - 4.7 Go",
                    "Verbatimes",
                    "La capacité de stockage est de 4,7 Go. Cela correspond à une durée de lecture vidéo de 120 minutes. Vitesse : 1-16x. L'étui compact Slim contient 10 disques vierges. Les disques vierges de Philips ont une durée de vie très élevée pour une expérience utilisateur particulièrement longue.",
                    21,
                    hardWareCategory
                    )
            );
            articleRepository.save(new Article(
                    "50 x DVD-R - 4.7 Go",
                    "Philippines",
                    "La capacité de stockage est de 4,7 Go. Cela correspond à une durée de lecture vidéo de 120 minutes. Vitesse : 1-16x. L'étui compact Slim contient 10 disques vierges. Les disques vierges de Philips ont une durée de vie très élevée pour une expérience utilisateur particulièrement longue.",
                    21,
                    hardWareCategory
                    )
            );
            articleRepository.save(new Article(
                    "S9",
                    "Samsung",
                    "Le Samsung Galaxy S9 est un smartphone Android haut de gamme de type phablette sorti en 2018. Il dispose d'un écran Super AMOLED, d'un appareil photo à double ouverture, d'une batterie de 3 000 mAh et d'un processeur Snapdragon 845 ou Exynos 9810 selon les zones géographiques.",
                    250,
                    smartphoneCategory
                    )
            );
            articleRepository.save(new Article(
                    "S8",
                    "Samsung",
                    "Le Samsung Galaxy S8 est un smartphone Android haut de gamme de type phablette présenté en 2017. Il dispose d'un écran Super AMOLED incurvé de 5,8 pouces, d'un processeur Exynos ou Snapdragon, et d'un appareil photo de 12 Mpx.",
                    250,
                    smartphoneCategory
                    )
            );
            articleRepository.save(new Article(
                    "Galaxy Tab S10",
                    "Samsung",
                    "L’IA accessible à tous\n" +
                            "Des fonctionnalités IA pour retoucher ses photos et faciliter son quotidien, avec Gemini et Entourer pour chercher\n" +
                            "Un design hérité du premium\n" +
                            "Fin, léger et résistant (IP68) pour vous accompagner au quotidien\n" +
                            "Un bel écran immersif de 10.9’’\n" +
                            "Pour profiter de vos films et séries préférés\n" +
                            "Un S Pen inclus\n" +
                            "Pour prendre des notes, vous organiser et libérer votre créativité\n" +
                            "Un écosystème qui vous facilite la vie\n" +
                            "Pour gagner du temps grâce aux interactions intuitives et fluides entre vos appareils Galaxy",
                    649.99,
                    tabletCategory
                    )
            );
            articleRepository.save(new Article(
                    "GalaxyS42",
                    "Samsung",
                    "The Galaxy S4 is Samsung's flagship device for 2013. The S 4 ups the ante of its predecessor thanks to a 5\" 1080p Super AMOLED display (PenTile 441 ppi), a pseudo octa-core Samsung Exynos 5410 or quad-core Qualcomm Snapdragon 600 (depending on region), 2 gigs of RAM, up to 64 gigs of storage",
                    1000,
                    smartphoneCategory
                    )
            );
            articleRepository.save(new Article(
                    "Clavier G413 SL",
                    "LogiSketch",
                    "Le G413 TKL SE est dénué de pavé numérique, pour une performance optimale. Les switchs dignes d'un jeu vidéo offrent un retour d'information subtil au moment de l'actionnement, ce qui est idéal pour prendre des décisions en une fraction de seconde dans les jeux de compétition et les FPS.",
                    89.99,
                    hardWareCategory
                    )
            );
            articleRepository.save(new Article(
                    "Programmer en Java avec ChatGPT",
                    "Eyrolles",
                    "Cet ouvrage a pour objectif d'apprendre aux développeurs Java à utiliser ChatGPT et les API OpenAI pour créer des applications intelligentes. Le livre ne suppose aucune expérience préalable avec ChatGPT ou les API OpenAI",
                    34.00,
                    bookCategory
                    )
            );
            articleRepository.save(new Article(
                    "R510",
                    "Asus",
                    "PC Portable Asus R510 JK-DM083H 15.6''. PC Portable. Modèle du processeur : Intel Core i7. Capacité de stockage : 1000 Go. Taille de l'écran (pouces) : 15,6 \". RAM installée : 8 Go. Remise de 5% pour les adhérents et retrouvez nos caractéristiques détaillées pour faire le bon choix.",
                    2000,
                    pcCategory
                    )
            );
            articleRepository.save(new Article(
                    "F2200X",
                    "MSI",
                    "Processeur Intel® Core™ Ultra 7 255HX. Carte graphique GeForce® pour des performances impressionnantes. Le mode GPU discret (MUX) pousse les performances du GPU à leur niveau le plus haut. De son côté, la technologie MSI Overboost exclusive libère toute la puissance du CPU et du GPU.",
                    1000,
                    pcCategory
                    )
            );
            articleRepository.save(new Article(
                    "ePad",
                    "APPLE",
                    "L'iPad est l'outil idéal pour donner une nouvelle dimension aux contenus créés avec votre iPhone. Tournez des vidéos et prenez des photos sur votre iPhone, puis utilisez le grand écran de votre iPad pour les monter, les retoucher ou encore y ajouter des animations.",
                    1000,
                    pcCategory
                    )
            );
            articleRepository.save(new Article(
                    "iPhone 18",
                    "APPLE",
                    "L'iPhone 18 Pro est conçu pour livrer des performances sans précédent. Jusqu'à 6 heures de lecture vidéo supplé\u00ADmentaires sur l'iPhone 18 Pro Max par rapport à l'iPhone 17 Pro Max 4.",
                    1500,
                    smartphoneCategory
                    )
            );
        } else {
            log.info("Data is present in data base : first insert is ignore");
        }
        log.info("---------------");
        log.info("Exercice 1.2");
        log.info("Afficher le premier article de la table Article");
        Optional<Article> articleUnique = articleRepository.findById(1);
        log.info(articleUnique.toString());
        log.info("");
        log.info("Afficher tous les articles.");
        for (Article article : articleRepository.findAll()) {
            log.info(article.toString());
        }
        log.info("---------------");
        log.info("Exercice 1.3");
        log.info("Afficher tous les articles correspondant à une marque et une description.");
        for (Article article : articleRepository.findAllByBrandAndDescriptionContains("Samsung", "sam")) {
            log.info(article.toString());
        }
        log.info("---------------");
        log.info("Exercice 1.4: Test effacement");

        log.info("");
        log.info("Création d'un nouvel article pour le test d'effacement");

        Optional<Integer> idArticleNouveau = articleRepository.addArticle(
                "Clavier sans fil Azerty Apple Magic Keyboard Blanc ",
                "Apple",
                "Le Magic Keyboard vous garantit une frappe d’un confort et d’une précision remarquables sur Mac ou Apple Vision Pro. Sans fil et rechargeable, il intègre une batterie longue durée et fonctionne environ un mois ou plus entre deux charges. Il s’associe automatiquement à votre Mac, pour que vous puissiez vous mettre au travail sans attendre. Il est doté d’un port USB C et s’accompagne d’un câble de charge USB C tissé qui vous permet de le jumeler et de le recharger en le branchant sur un port USB C de votre Mac.",
                119.00,
                categoryRepository.findByName("Matériel informatique")
        );
        if (idArticleNouveau.isPresent()) {
            log.info("l'article a bien été créé, il a l'id n°" + idArticleNouveau.get().toString() + ".");
            if (articleRepository.deleteByIdSafe(idArticleNouveau.get())) {
                log.info("L'article n°" + idArticleNouveau.get().toString() + " a bien été effacé");
                log.info("Test réussi.");
            } else {
                log.info("L'article n°" + idArticleNouveau.get().toString() + " n'a pas été effacé");
            }

        } else {
            log.info("Pour une raison non connue, l'article n'a pas été créé.");
            log.info("Test échoué.");
        }
        log.info("---------------");
        log.info("Exercice 1.5: Modifier article");
        log.info("---------------");
        Optional<Integer> idArticleTest = articleRepository.addArticle(
                "Clavier sans fil Azerty Apple Magic Keyboard Blanc ",
                "Apple",
                "Le Magic Keyboard vous garantit une frappe d’un confort et d’une précision remarquables sur Mac ou Apple Vision Pro. Sans fil et rechargeable, il intègre une batterie longue durée et fonctionne environ un mois ou plus entre deux charges. Il s’associe automatiquement à votre Mac, pour que vous puissiez vous mettre au travail sans attendre. Il est doté d’un port USB C et s’accompagne d’un câble de charge USB C tissé qui vous permet de le jumeler et de le recharger en le branchant sur un port USB C de votre Mac.",
                119.00,
                categoryRepository.findByName("Matériel informatique")
        );
        if (idArticleTest.isPresent()){
            Integer id = idArticleTest.get();
            Optional<Article> articleAModifier = articleRepository.findById(id);
            log.info(articleAModifier.toString());
            log.info("Modifier la marque de Apple en MacInTosh");
            Article articleTest = articleAModifier.get();
            articleTest.setBrand("MacInTosh");
            log.info(articleTest.toString());
        } else {
            log.info("La création d'un nouvel article a échoué");
        }

        log.info("Exercice 1.6");
        log.info("Afficher les noms de catégories classés par ordre croissant");
        for (Category category : categoryRepository.findAllByOrderByNameAsc()) {
            log.info(category.toString());
        }
        log.info("---------------");
        log.info("Exercice 1.6");
        log.info("Afficher les noms de catégories classés par ordre décroissant");
        for (Category category : categoryRepository.findAllByOrderByNameDesc()) {
            log.info(category.toString());
        }

        log.info("");
        log.info("Afficher tous les articles de la catégorie Smartphone");
        for (Article article: articleRepository.findByCategoryName("Smartphone")) {
            log.info(article.toString());
        }

        log.info("Fin de l'application.");
        System.out.println("Fin du run");
    }
}
