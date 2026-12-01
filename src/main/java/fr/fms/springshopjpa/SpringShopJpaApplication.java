package fr.fms.springshopjpa;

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

@SpringBootApplication
public class SpringShopJpaApplication implements CommandLineRunner {
    private final ArticleRepository articleRepository;
    private final CategoryRepository categoryRepository;
    private static final Logger log = LoggerFactory.getLogger(SpringShopJpaApplication.class);

    public SpringShopJpaApplication(ArticleRepository articleRepository, CategoryRepository categoryRepository) {
        this.articleRepository = articleRepository;
        this.categoryRepository = categoryRepository;
    }

    public static void main(String[] args) {
        SpringApplication.run(SpringShopJpaApplication.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        log.info("Application prête, démarrage des traitements...");
        log.info("Insertion de données si nécessaire...");
        if (categoryRepository.count() == 0 && articleRepository.count() == 0) {
            log.info("Database is empty: insert initial data");
            categoryRepository.save(new Category("Systèmes d'exploitation"));
            articleRepository.save(new Article("Fenetose 12", "MicroProgramm", 150));
            articleRepository.save(new Article("Void Linux 26", "Linux", 10));
            categoryRepository.save(new Category("Matériel informatique"));
            articleRepository.save(new Article("Souris gamin PRO X2 Superstrike Blanc et Noir", "LogiSketch", 99.99));
            articleRepository.save(new Article("50 x DVD-R - 4.7 Go", "Verbatimes", 21));
            articleRepository.save(new Article("50 x DVD-R - 4.7 Go", "Philippines", 21));
            articleRepository.save(new Article("S9", "Samsung", 250));
            articleRepository.save(new Article("S8", "Samsung", 250));
            articleRepository.save(new Article("GalaxyTab", "Samsung", 350));
            articleRepository.save(new Article("GalaxyS42", "Samsung", 1000));
            categoryRepository.save(new Category("Librairie"));
            articleRepository.save(new Article("Clavier G413 SL", "LogiSketch", 89.99));
            articleRepository.save(new Article("Programmer en Java avec ChatGPT", "Eyrolles", 34.));
        } else {
            log.info("Data is present in data base : first insert is ignore");
        }
        log.info("Fin de l'application.");
    }
}
