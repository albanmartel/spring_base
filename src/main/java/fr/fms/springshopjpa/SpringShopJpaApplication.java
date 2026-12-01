package fr.fms.springshopjpa;

import fr.fms.springshopjpa.dao.ArticleRepository;
import fr.fms.springshopjpa.dao.CategoryRepository;
import fr.fms.springshopjpa.entities.Article;
import fr.fms.springshopjpa.entities.Category;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class SpringShopJpaApplication implements CommandLineRunner {
    private final ArticleRepository articleRepository;
    private final CategoryRepository categoryRepository;

    public SpringShopJpaApplication(ArticleRepository articleRepository, CategoryRepository categoryRepository) {
        this.articleRepository = articleRepository;
        this.categoryRepository = categoryRepository;
    }

    public static void main(String[] args) {
        SpringApplication.run(SpringShopJpaApplication.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        categoryRepository.save(new Category("Systèmes d'exploitation"));
        articleRepository.save(new Article("Fenetose 12", "MicroProgramm", 150));
        articleRepository.save(new Article("Void Linux 26", "Linux", 10));
        categoryRepository.save(new Category("Matériel informatique"));
        articleRepository.save(new Article("Souris gamin PRO X2 Superstrike Blanc et Noir", "LogiSketch", 99.99));
        articleRepository.save(new Article("50 x DVD-R - 4.7 Go", "Verbatimes", 21));
        articleRepository.save(new Article("50 x DVD-R - 4.7 Go", "Philippines", 21));
    }

}
