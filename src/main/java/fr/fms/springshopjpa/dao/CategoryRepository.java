package fr.fms.springshopjpa.dao;

import fr.fms.springshopjpa.entities.Category;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface CategoryRepository extends JpaRepository<Category, Integer> {
    // Searches for a category whose name exactly matches the provided value.
    Category findByName(String Name);

    // Searches for a category whose name contains the specified value.
    Category findByNameContains(String Name);

    // Searches for a category by its ID.
    // “Optional” accounts for the case where no category matches.
    Optional<Category> findById(Integer id);

    // Find all By Name alphabetical order
    List<Category> findAllByOrderByNameAsc();

    // Find all By Name reverse alphabetical order
    List<Category> findAllByOrderByNameDesc();

    // return if a corresponding name category exists, case is ignore
    boolean existsByNameIgnoreCase(String name);

    // return the category corresponding to a name, case is ignore in the name
    Optional<Category> findByNameIgnoreCase(String name);
}
