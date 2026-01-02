/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.rohan.entities;

import com.rohan.configuration.RepositoryConfiguration;
import java.util.Iterator;
import java.util.Set;
import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;
import org.junit.Assert;
import static org.junit.Assert.assertTrue;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringJUnit4ClassRunner;

/**
 *
 * @author rohan
 */
@RunWith(SpringJUnit4ClassRunner.class)
@SpringBootTest(classes = {RepositoryConfiguration.class})
public class TodoIT {
   
    
    @Test
    public void validateTodoValid() {
        ToDo toDo = new ToDo("rohan22@gmail.com","caption", "description 1", 6);
        ValidatorFactory factory = Validation.buildDefaultValidatorFactory();
        Validator validator = factory.getValidator();
        Set<ConstraintViolation<ToDo>> constraintViolations = validator.validate(toDo);
        assertTrue(constraintViolations.isEmpty());       
    }
    
     @Test
    public void validateTodoInValid() {
        ToDo toDo = new ToDo("rohan22@gmail.com","c", "description 1", 6);
        ValidatorFactory factory = Validation.buildDefaultValidatorFactory();
        Validator validator = factory.getValidator();
        Set<ConstraintViolation<ToDo>> constraintViolations = validator.validate(toDo);

        if (!constraintViolations.isEmpty()) {
            Iterator itr = constraintViolations.iterator();
            while (itr.hasNext()) {
                ConstraintViolation next = (ConstraintViolation)itr.next();
                Assert.assertEquals("size must be between 2 and 256", next.getMessage());
            }
        }
    }
    
    
    
}

