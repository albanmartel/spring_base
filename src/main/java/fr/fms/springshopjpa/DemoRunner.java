package fr.fms.springshopjpa;


import fr.fms.springshopjpa.business.ArticleService;
import fr.fms.springshopjpa.entities.Article;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

// To use Logger
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Component
public class DemoRunner implements CommandLineRunner {

    private final ArticleService articleService;

    private static final Logger log = LoggerFactory.getLogger(DemoRunner.class);

    public DemoRunner(ArticleService articleService) {

        this.articleService = articleService;
    }


    /**
     * Callback used to run the bean.
     *
     * @param args incoming main method arguments
     * @throws Exception on error
     */
    @Override
    public void run(String... args) throws Exception {
        articleService.addArticle(
                "Clavier sans fil Azerty Apple Magic Keyboard Blanc ",
                "Apple",
                "Le Magic Keyboard vous garantit une frappe d’un confort et d’une précision remarquables sur Mac ou Apple Vision Pro. Sans fil et rechargeable, il intègre une batterie longue durée et fonctionne environ un mois ou plus entre deux charges. Il s’associe automatiquement à votre Mac, pour que vous puissiez vous mettre au travail sans attendre. Il est doté d’un port USB C et s’accompagne d’un câble de charge USB C tissé qui vous permet de le jumeler et de le recharger en le branchant sur un port USB C de votre Mac.",
                119.00,
                "Matériel informatique"
        );
        log.info("Exercice 1.2");
        log.info("Afficher le premier article de la table Article");
        Article articleUnique = articleService.findById(1);
        log.info(articleUnique.toString());
        log.info("");
        log.info("Afficher tous les articles.");
        for (Article article : articleService.listArticles()) {
            log.info(article.toString());
        }
        log.info("---------------");
        log.info("Exercice 1.3");
        log.info("Afficher tous les articles correspondant à une marque et une description.");
        for (Article article : articleService.findArticlesByBrandAndDescription("Samsung", "sam")) {
            log.info(article.toString());
        }
        log.info("---------------");

                log.info("---------------");
        log.info("Exercice 1.4: Test effacement");

        log.info("");
        log.info("Création d'un nouvel article pour le test d'effacement");

        articleService.addArticle(
                "Clavier sans fil Azerty Apple Magic Keyboard Blanc ",
                "Apple",
                "Le Magic Keyboard vous garantit une frappe d’un confort et d’une précision remarquables sur Mac ou Apple Vision Pro. Sans fil et rechargeable, il intègre une batterie longue durée et fonctionne environ un mois ou plus entre deux charges. Il s’associe automatiquement à votre Mac, pour que vous puissiez vous mettre au travail sans attendre. Il est doté d’un port USB C et s’accompagne d’un câble de charge USB C tissé qui vous permet de le jumeler et de le recharger en le branchant sur un port USB C de votre Mac.",
                119.00,
                "Materiel informatique"
        );

    }
}
