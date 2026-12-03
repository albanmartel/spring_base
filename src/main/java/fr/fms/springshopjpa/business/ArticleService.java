package fr.fms.springshopjpa.business;


import fr.fms.springshopjpa.dao.ArticleRepository;
import fr.fms.springshopjpa.dao.CategoryRepository;
import fr.fms.springshopjpa.entities.Article;
import fr.fms.springshopjpa.entities.Category;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class ArticleService {
    //Data Access Agreement for the ‘Article’ entity
    @Autowired
    private ArticleRepository articleRepository;

    //Data Access Agreement for the ‘Category’ entity
    @Autowired
    private CategoryRepository categoryRepository;

    public ArticleService(ArticleRepository articleRepository, CategoryRepository categoryRepository) {
        this.articleRepository = articleRepository;
        this.categoryRepository = categoryRepository;
    }

    /**
     * Creates an article after checking its name, price, and category.
     *
     * @return the new article ID, or an empty result if the name already exists
     * @throws IllegalArgumentException if the input is invalid or the category is unknown
     */
    public Optional<Integer> addArticle(String name, String brand, String description, Double price, String categoryName) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Article name is required");
        }

        if (price == null || price < 0) {
            throw new IllegalArgumentException("Price must be non-null and non-negative");
        }

        if (articleRepository.existsByNameIgnoreCase(name.trim())) {
            return Optional.empty();
        }

        Category category = null;

        if (categoryName != null && !categoryName.isBlank()){
            String normalizedCategoryName = categoryName.trim();

            category = categoryRepository.findByNameIgnoreCase(normalizedCategoryName)
                    .orElseGet(() -> categoryRepository.save(
                            new Category(normalizedCategoryName)
                    ));
        }

        Article article = new Article(
                name.trim(),
                brand,
                description,
                price,
                category
        );

        Article savedArticle = articleRepository.save(article);
        return Optional.of(savedArticle.getId());
    }
}
