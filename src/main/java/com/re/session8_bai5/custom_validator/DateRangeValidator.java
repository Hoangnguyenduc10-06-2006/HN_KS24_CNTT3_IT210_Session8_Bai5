package com.re.session8_bai5.custom_validator;

import com.re.session8_bai5.model.TourDto;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;


public class DateRangeValidator implements ConstraintValidator<ValidDateRange, TourDto> {
    public boolean isValid(TourDto dto, ConstraintValidatorContext context) {
        return dto.getEndDate() != null && dto.getStartDate() != null &&
                dto.getEndDate().isAfter(dto.getStartDate());
    }
}
