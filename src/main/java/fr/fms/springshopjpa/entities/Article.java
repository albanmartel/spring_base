package fr.fms.springshopjpa.entities;

import jakarta.persistence.*;

import java.io.Serializable;

/**
 * JPA entity representing an article assigned to a single {@link Category}.
 *
 * <p>Acts as the owning side of the relationship because it holds the {@code @ManyToOne}
 * reference and the {@code category_id} join column.</p>
 */
@Entity
public class Article implements Serializable {

    /**
     * Primary key generated automatically by the database using identity columns.
     */
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Integer id;

    /**
     * Name of the article.
     */
    private String name;

    /**
     * Brand of the article.
     */
    private String brand;

    /**
     * Description of the article
     * Specific annotation to ask hibernate to have a TEXT SQL type in the column
     */
    @Column(columnDefinition = "TEXT")
    private String description;

    /**
     * Price of Article
     */
    private double price;

    /**
     * Category to which this article belongs.
     *
     * <p>Uses {@link FetchType#LAZY} so the category is loaded only when accessed,
     * and maps to the {@code category_id} foreign key column in the {@code article} table.</p>
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "category_id")
    private Category category;

    public Article() {
    }

    public Article(String name, String brand, String description, double price, Category category) {
        this.name = name;
        this.brand = brand;
        this.description = description;
        this.price = price;
        this.category = category;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public Category getCategory() {
        return category;
    }

    /**
     * Sets the category for this article (owning side of the relationship).
     *
     * @param category the category to assign, or {@code null} to unassign
     */
    public void setCategory(Category category) {
        this.category = category;
    }

    @Override
    public String toString() {
        return " [Article numéro: " + id + "; nom: " + name + "; description: " + description + "; marque: " + brand + "; prix: " + price + "]";
    }
}