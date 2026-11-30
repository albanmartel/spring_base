package fr.fms.springshopjpa.dao;

import fr.fms.springshopjpa.entities.Category;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryRepository extends JpaRepository<Category, Integer> {
}
