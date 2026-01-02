package com.rohan.repositories;

import com.rohan.entities.ToDo;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * @author rohan
 */
@Repository
public interface TodoRepository extends JpaRepository<ToDo, Long> {

     List<ToDo> findByUserEmail(String email);
}
