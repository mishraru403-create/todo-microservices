package com.rohan.repositories;


import com.rohan.entities.Category;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * @author rohan
 */
@Repository
public interface CategoryRepository  extends JpaRepository<Category, Long>  {
    
}

