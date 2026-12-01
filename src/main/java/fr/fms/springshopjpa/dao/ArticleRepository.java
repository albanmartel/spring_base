package fr.fms.springshopjpa.dao;

import fr.fms.springshopjpa.entities.Article;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

public interface ArticleRepository extends JpaRepository<Article, Integer> {

    // Add a new Article
    @Transactional
    default Optional<Integer> addArticle(String name, String brand, String description, double price) {
        if (name == null || brand == null || description == null) {
            return null;
        }
        Article article = new Article();
        article.setName(name);
        article.setBrand(brand);
        article.setDescription(description);
        article.setPrice(price);
        Article saved = save(article);
        return Optional.ofNullable(saved.getId());
    }

    // find all Articles corresponding to a specific brand
    List<Article> findByBrand(String brand);

    // find all Articles corresponding to a brand like something
    List<Article> findByBrandContains(String brandLike);

    // find all Articles corresponding to a brand and a price
    List<Article> findByBrandAndPrice(String brandLike, double price);

    // find all Articles corresponding to a brand and a price greater than
    List<Article> findByBrandAndPriceGreaterThan(String brandLike, double price);

    // find an article by it's id
    Optional<Article> findById(Integer id);

    // find an article by it's name
    Optional<Article> findByName(String name);

    // find all articles containing a specific description and brand
    List<Article> findAllByBrandAndDescriptionContains(String brand, String descriptionLike);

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