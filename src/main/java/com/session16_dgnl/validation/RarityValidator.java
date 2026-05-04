package com.session16_dgnl.validation;

import com.session16_dgnl.model.Rarity;
import org.springframework.stereotype.Component;
import org.springframework.validation.Errors;
import org.springframework.validation.Validator;

@Component
public class RarityValidator implements Validator {
    @Override
    public boolean supports(Class<?> clazz) {
        return Rarity.class.equals(clazz);
    }

    @Override
    public void validate(Object target, Errors errors) {
        Rarity rarity = (Rarity) target;

        if (rarity.getName() == null || rarity.getName().trim().isEmpty()) {
            errors.rejectValue("name", "name.required", "Tên độ hiếm không được để trống");
        } else if (rarity.getName().length() < 3 || rarity.getName().length() > 50) {
            errors.rejectValue("name", "name.length", "Tên độ hiếm phải từ 3-50 ký tự");
        }

        if (rarity.getDropRate() == null || rarity.getDropRate() <= 0) {
            errors.rejectValue("dropRate", "dropRate.invalid", "Tỷ lệ rớt phải lớn hơn 0");
        }
    }
}
