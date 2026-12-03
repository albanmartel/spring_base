package fr.fms.springshopjpa.dao;

import fr.fms.springshopjpa.entities.Article;
import fr.fms.springshopjpa.entities.Category;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

public interface ArticleRepository extends JpaRepository<Article, Integer> {

    // Add a new Article
    @Transactional
    default Optional<Integer> addArticle(String name, String brand, String description, double price, Category category) {
        if (name == null || brand == null || description == null) {
            return Optional.empty();
        }
        Article article = new Article();
        article.setName(name);
        article.setBrand(brand);
        article.setDescription(description);
        article.setPrice(price);
        article.setCategory(category);
        Article saved = save(article);
        return Optional.ofNullable(saved.getId());
    }
    // find all Articles
    List<Article> findAll();

    // find all Articles order by name and alphabetical order
    List<Article> findAllByOrderByNameAsc();

    // find all Articles order by name and reverse alphabetical order
    List<Article> findAllByOrderByNameDesc();

    // find all Articles corresponding to a specific brand
    List<Article> findByBrand(String brand);

    // find all Articles corresponding to a brand like something
    List<Article> findByBrandContains(String brandLike);

    // find all Articles corresponding to a brand and a price
    List<Article> findByBrandAndPrice(String brandLike, double price);

    // find all Articles corresponding to a brand and a price greater than
    List<Article> findByBrandAndPriceGreaterThan(String brandLike, double price);

    // find an article by its id
    Optional<Article> findById(Integer id);

    // find an article by its name
    Optional<Article> findByName(String name);

    // find all articles containing a specific description and brand
    List<Article> findAllByBrandAndDescriptionContains(String brand, String descriptionLike);

    // find all articles corresponding to Category Id
    List<Article> findByCategoryId(Long categoryId);

    // find all articles corresponding to Category Name
    List<Article> findByCategoryName(String name);

    // find all articles corresponding to Category Name ignoring Case
    List<Article> findByCategoryNameIgnoreCase(String name);

    boolean existsByName(String name);

    boolean existsById(Integer id);

    // traditional method for deleting an article
    @Override
    void deleteById(Integer integer);

    // safer method for deleting an article
    @Transactional
    default boolean deleteByIdSafe(Integer id){
        if (!existsById(id)) {
            return false;
        }
        deleteById(id);
        return true;
    }
}