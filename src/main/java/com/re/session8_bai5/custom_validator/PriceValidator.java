package com.re.session8_bai5.custom_validator;

import com.re.session8_bai5.model.TourDto;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;


public class PriceValidator implements ConstraintValidator<ValidPrice, TourDto> {
    public boolean isValid(TourDto dto, ConstraintValidatorContext context) {
        return dto.getChildPrice() <= dto.getAdultPrice();
    }
}
