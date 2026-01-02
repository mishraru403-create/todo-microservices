package com.rohan.validation;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

/**
 * A constraint ToDo validator
 *
 * @author rohan
 */
public class CrossCheckConstraintValidator implements ConstraintValidator<CheckIsValid, ValidEntity> {

    @Override
    public void initialize(CheckIsValid constraintAnnotation) {
    }

    @Override
    public boolean isValid(ValidEntity entity, ConstraintValidatorContext context) {
        return entity.isValid();
    }
}

