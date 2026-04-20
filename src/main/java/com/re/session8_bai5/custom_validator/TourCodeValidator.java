package com.re.session8_bai5.custom_validator;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;


public class TourCodeValidator implements ConstraintValidator<ValidTourCode, String> {
    private static final String REGEX = "^(VN|INT)_[0-9]{5}$";

    public boolean isValid(String value, ConstraintValidatorContext context) {
        return value != null && value.matches(REGEX);
    }
}
