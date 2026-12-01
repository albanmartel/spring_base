package fr.fms.springshopjpa.dao;

import fr.fms.springshopjpa.entities.Article;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ArticleRepository extends JpaRepository<Article, Integer> {
    // Allow to return all Article corresponding to a specific brand
    List<Article> findByBrand(String brand);
}
