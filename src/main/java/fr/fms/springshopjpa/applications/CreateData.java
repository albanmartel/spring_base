package fr.fms.springshopjpa.applications;

import fr.fms.springshopjpa.business.ArticleService;
import fr.fms.springshopjpa.business.CategoryService;
import fr.fms.springshopjpa.dao.ArticleRepository;
import fr.fms.springshopjpa.dao.CategoryRepository;
import fr.fms.springshopjpa.entities.Article;
import fr.fms.springshopjpa.entities.Category;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

// To use Logger
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Component
public class CreateData {

    @Autowired
    private ArticleRepository articleRepository;
    @Autowired
    private CategoryRepository categoryRepository;

    private static final Logger log = LoggerFactory.getLogger(CreateData.class);

    public CreateData(ArticleRepository articleRepository, CategoryRepository categoryRepository) {
        this.articleRepository = articleRepository;
        this.categoryRepository = categoryRepository;
    }

    public void runInit(){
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
    }
}
