package fr.fms.springshopjpa.entities;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.Collection;

/**
 * JPA entity representing a product or content category.
 *
 * <p>Acts as the inverse side of the bidirectional {@code Category} - {@code Article}
 * relationship. The foreign key is stored on the {@code article} table via
 * {@link Article#category}.</p>
 */
@Entity
public class Category {

    /**
     * Primary key generated automatically by the database using identity columns.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    /**
     * Display name of the category.
     */
    private String name;

    /**
     * Articles belonging to this category.
     *
     * <p>{@code mappedBy = "category"} delegates ownership of the association to the
     * {@code category} field in {@link Article} so JPA uses a {@code category_id}
     * foreign key column instead of a separate join table.</p>
     *
     * <p>{@code PERSIST} and {@code MERGE} cascades propagate save and update operations
     * from a {@code Category} to its associated {@link Article} entities.</p>
     */
    @OneToMany(mappedBy = "category", cascade = {CascadeType.PERSIST, CascadeType.MERGE})
    private Collection<Article> articles = new ArrayList<>();

    public Category() {
    }

    public Category(String name) {
        this.name = name;
    }

    /**
     * Associates an {@link Article} with this category and keeps both sides of the
     * bidirectional relationship synchronized in memory.
     *
     * @param article the article to add to this category; must not be {@code null}
     */
    public void addArticle(Article article) {
        articles.add(article);
        article.setCategory(this);
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return "Category{" +
                "numéro: " + id +
                ", nom: " + name + '\'' +
                '}';
    }
}
