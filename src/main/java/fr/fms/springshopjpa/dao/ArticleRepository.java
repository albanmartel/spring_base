package fr.fms.springshopjpa.dao;

import fr.fms.springshopjpa.entities.Article;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ArticleRepository extends JpaRepository<Article, Integer> {
    // find all Articles corresponding to a specific brand
    List<Article> findByBrand(String brand);

    // find all Articles corresponding to a brand like something
    List<Article> findByBrandContains(String brandLike);

    // find all Articles corresponding to a brand and a price
    List<Article> findByBrandAndPrice(String brandLike, double price);

    // find all Articles corresponding to a brand and a price greater than
    List<Article> findByBrandAndPriceGreaterThan(String brandLike, double price);

    // find an article by it's id
    Article findById(int id);

    // find an article by it's name
    Article findByName(String name);

    // find all articles containing a specific description and brand
    List<Article> findAllByBrandAndDescriptionContains(String brand, String descriptionLike);
}