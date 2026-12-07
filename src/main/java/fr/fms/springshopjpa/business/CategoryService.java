package fr.fms.springshopjpa.business;


import fr.fms.springshopjpa.dao.CategoryRepository;
import fr.fms.springshopjpa.entities.Category;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class CategoryService {

    //Data Access Agreement for the ‘Category’ entity
    @Autowired
    private CategoryRepository categoryRepository;

    public CategoryService(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }

    @Transactional(readOnly = true)
    public List<Category> findAll() {
        return categoryRepository.findAll();
    }

    @Transactional(readOnly = true)
    public List<Category> findAllByOrderByNameAsc() {
        return categoryRepository.findAllByOrderByNameAsc();
    }

    @Transactional(readOnly = true)
    public List<Category> findAllByOrderByNameDesc() {
        return categoryRepository.findAllByOrderByNameDesc();
    }


    @Transactional(readOnly = true)
    public Optional<Category> findById(int id) {
        return categoryRepository.findById(id);
    }
}
