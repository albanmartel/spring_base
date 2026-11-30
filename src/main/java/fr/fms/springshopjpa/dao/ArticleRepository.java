package fr.fms.springshopjpa.dao;

import fr.fms.springshopjpa.entities.Article;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ArticleRepository extends JpaRepository<Article, Integer> {
}
