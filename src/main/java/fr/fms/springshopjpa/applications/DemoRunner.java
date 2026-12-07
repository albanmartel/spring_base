package fr.fms.springshopjpa.applications;


import fr.fms.springshopjpa.business.ArticleService;
import fr.fms.springshopjpa.business.CategoryService;
import fr.fms.springshopjpa.entities.Article;
import fr.fms.springshopjpa.entities.Category;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

// To use Logger
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Component
public class DemoRunner {

    private final ArticleService articleService;

    private final CategoryService categoryService;

    private static final Logger log = LoggerFactory.getLogger(DemoRunner.class);

    /**
     * Injection of repositories via the constructor.
     *
     * @param articleService article service
     * @param categoryService category service
     */
    public DemoRunner(ArticleService articleService, CategoryService categoryService) {

        this.articleService = articleService;
        this.categoryService = categoryService;
    }


    /**
     * Callback used to run the bean.
     *
     * @param args incoming main method arguments
     * @throws Exception on error
     */
    public void runTests(String... args) throws Exception {
        log.info("---------------");
        log.info("--- Run DemoRunner ---------");
        log.info("---------------");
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

        Integer articleId = articleService.addArticle(
                "Clavier sans fil Azerty Apple Magic Keyboard Blanc ",
                "Apple",
                "Le Magic Keyboard vous garantit une frappe d’un confort et d’une précision remarquables sur Mac ou Apple Vision Pro. Sans fil et rechargeable, il intègre une batterie longue durée et fonctionne environ un mois ou plus entre deux charges. Il s’associe automatiquement à votre Mac, pour que vous puissiez vous mettre au travail sans attendre. Il est doté d’un port USB C et s’accompagne d’un câble de charge USB C tissé qui vous permet de le jumeler et de le recharger en le branchant sur un port USB C de votre Mac.",
                119.00,
                "Materiel informatique"
        );

        log.info("l'article n°" + articleId + ".");

        if (articleService.deleteArticle(articleId)) {
            log.info("L'article n°" + articleId + " a bien été effacé");
            log.info("Test réussi.");
        } else {
            log.info("Pour une raison non connue, l'article n'a pas été effacé.");
            log.info("Test échoué.");
        }
        log.info("---------------");
        log.info("---------------");
        log.info("Exercice 1.5: Modifier article");
        log.info("---------------");
        log.info("");
        log.info("Création article de test");
        Integer articleIdTest = articleService.addArticle(
                "Clavier sans fil Azerty Apple Magic Keyboard Blanc ",
                "Apple",
                "Le Magic Keyboard vous garantit une frappe d’un confort et d’une précision remarquables sur Mac ou Apple Vision Pro. Sans fil et rechargeable, il intègre une batterie longue durée et fonctionne environ un mois ou plus entre deux charges. Il s’associe automatiquement à votre Mac, pour que vous puissiez vous mettre au travail sans attendre. Il est doté d’un port USB C et s’accompagne d’un câble de charge USB C tissé qui vous permet de le jumeler et de le recharger en le branchant sur un port USB C de votre Mac.",
                119.00,
                "Materiel informatique"
        );
        Article articleTest = articleService.findById(articleIdTest);
        log.info("Afficher la marque de l'article de test " + articleTest.getBrand() + ".");
        articleTest.setBrand("Macintosh");
        articleTest = articleService.updateArticle(articleTest);
        log.info("Afficher l'article modifier");
        log.info(articleTest.toString());
        log.info("Afficher le champ marque modifié: " + articleTest.getBrand() + ".");
        articleService.deleteArticle(articleTest.getId());
        log.info("---------------");
        log.info("Exercice 1.6");
        log.info("Afficher les noms de catégories classés par ordre croissant");
        for (Category category : categoryService.findAllByOrderByNameAsc()) {
            log.info(category.toString());
        }
        log.info("---------------");
        log.info("Exercice 1.6");
        log.info("Afficher les noms de catégories classés par ordre décroissant");
        for (Category category : categoryService.findAllByOrderByNameDesc()) {
            log.info(category.toString());
        }

        log.info("");
        log.info("Afficher tous les articles de la catégorie Smartphone");
        for (Article article : articleService.findAllByCategory("Smartphone")) {
            log.info(article.toString());
        }
        log.info("---------------");
        log.info("Fin de l'application.");
        System.out.println("Fin du run");

    }
}
