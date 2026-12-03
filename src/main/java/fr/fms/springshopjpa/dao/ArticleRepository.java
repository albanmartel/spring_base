package fr.fms.springshopjpa.dao;

import fr.fms.springshopjpa.entities.Article;
import fr.fms.springshopjpa.entities.Category;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

public interface ArticleRepository extends JpaRepository<Article, Integer> {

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

    // find an article by its name
    Article findByName(String name);

    // find an article by its name containing a motive ignoring case
    Article findByNameIgnoreCase(String name);

    // find all articles containing a specific description and brand
    List<Article> findAllByBrandAndDescriptionContains(String brand, String descriptionLike);

    // find all articles corresponding to Category Id
    List<Article> findByCategoryId(Long categoryId);

    // find all articles corresponding to Category Name
    List<Article> findByCategoryName(String name);

    // find all articles corresponding to Category Name ignoring Case
    List<Article> findByCategoryNameIgnoreCase(String name);

    // return if article with this name exists
    boolean existsByName(String name);

    // return if article with this name exists, the case is ignoring in the name
    boolean existsByNameIgnoreCase(String name);

    // test if Article corresponding to Id exists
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