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
        categoryRepository.save(new Category("Smartphone"));
        articleRepository.save(new Article("GalaxyS42", "Samsung", 1000));
    }

}
