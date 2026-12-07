package fr.fms.springshopjpa.business;


import fr.fms.springshopjpa.dao.ArticleRepository;
import fr.fms.springshopjpa.dao.CategoryRepository;
import fr.fms.springshopjpa.entities.Article;
import fr.fms.springshopjpa.entities.Category;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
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
    @Transactional
    public Integer addArticle(String name, String brand, String description, Double price, String categoryName) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Article name is required");
        }

        if (price == null || price < 0) {
            throw new IllegalArgumentException("Price must be non-null and non-negative");
        }

        String normalizedName = name.trim();
        if (articleRepository.existsByNameIgnoreCase(normalizedName)) {
            Article searchArticle = articleRepository.findByNameIgnoreCase(normalizedName);
            return searchArticle.getId();
        }

        Category category = null;
        if (categoryName != null && !categoryName.isBlank()) {
            String normalizedCategoryName = categoryName.trim();
            // Searches for the existing category (returns the entity found, or null if not found)
            category = categoryRepository.findByNameIgnoreCase(normalizedCategoryName);
        }

        Article article = new Article(
                normalizedName,
                brand != null ? brand.trim() : null,
                description != null ? description.trim() : null,
                price,
                //Existing category if found, otherwise null
                category
        );

        try{
                    Article savedArticle = articleRepository.save(article);
        System.out.println("Article n°" + savedArticle.getId());
        return savedArticle.getId();
        } catch (DataAccessException ex) {
            throw ex;
        }

    }

    // return a list of Articles
    @Transactional(readOnly = true)
    public List<Article> listArticles() {
        return articleRepository.findAll();
    }

    // return a list of Articles in alphabetic order or riverse
    @Transactional(readOnly = true)
    public List<Article> findAllSorted(String orderDirection) {
        if (orderDirection.equals("asc")) {
            return articleRepository.findAllByOrderByNameAsc();
        }

        return articleRepository.findAllByOrderByNameDesc();
    }

    // return an article or null obtain with id
    @Transactional(readOnly = true)
    public Article findById(Integer id) {
        Article article;
        if (id == null || id <= 0) {
            throw new IllegalArgumentException("Article id is required");
        } else {
            Optional<Article> searchArticle = articleRepository.findById(id);
            if (searchArticle.isPresent()) {
                article = searchArticle.get();
            } else {
                article = null;
            }
        }

        return article;
    }

    // return an article or null obtain with name
    @Transactional(readOnly = true)
    public Article findByName(String name) {
        Article article;
        if (name == null || name.isEmpty()) {
            throw new IllegalArgumentException("Article id is required");
        } else {
            article = articleRepository.findByName(name);
        }

        return article;
    }

    // return find an article by its name containing a motive ignoring case
    @Transactional(readOnly = true)
    public Article findNameContains(String name) {
        Article article;
        if (name == null || name.isEmpty()) {
            throw new IllegalArgumentException("Article id is required");
        } else {
            article = articleRepository.findByNameIgnoreCase(name);
        }

        return article;
    }

    // return find alls articles corresponding to brand and an extract of description
    @Transactional(readOnly = true)
    public List<Article> findArticlesByBrandAndDescription(String brand, String descriptionLike) {
        List<Article> articles;
        if (brand.isEmpty() || descriptionLike.isEmpty()) {
            throw new IllegalArgumentException("brand or descriptionLike are required");
        } else {
            articles = articleRepository.findAllByBrandAndDescriptionContains(brand, descriptionLike);
        }

        return articles;
    }

    // safer method for deleting an article
    @Transactional
    public boolean deleteArticle(Integer id) {
        return articleRepository.deleteByIdSafe(id);
    }

    // safer method for update or modify an article
    @Transactional
    public Article updateArticle(Article article) {
        return articleRepository.save(article);
    }

    // safer
    @Transactional
    public List<Article> findAllByCategory(String categoryPartName){
        Category category = categoryRepository.findByNameContains(categoryPartName);
        return articleRepository.findByCategoryNameIgnoreCase(category.getName());
    }
}
