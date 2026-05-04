package com.session16_dgnl.validation;

import com.session16_dgnl.model.GameItem;
import org.springframework.stereotype.Component;
import org.springframework.validation.Errors;
import org.springframework.validation.Validator;
import java.time.LocalDate;

@Component
public class GameItemValidator implements Validator {
    @Override
    public boolean supports(Class<?> clazz) {
        return GameItem.class.equals(clazz);
    }

    @Override
    public void validate(Object target, Errors errors) {
        GameItem gameItem = (GameItem) target;

        if (gameItem.getItemName() == null || gameItem.getItemName().trim().isEmpty()) {
            errors.rejectValue("itemName", "itemName.required", "Tên vật phẩm không được để trống");
        } else if (gameItem.getItemName().length() < 5 || gameItem.getItemName().length() > 150) {
            errors.rejectValue("itemName", "itemName.length", "Tên vật phẩm phải từ 5-150 ký tự");
        }

        if (gameItem.getGameTitle() == null || gameItem.getGameTitle().trim().isEmpty()) {
            errors.rejectValue("gameTitle", "gameTitle.required", "Tên game không được để trống");
        }

        if (gameItem.getDropDate() != null && gameItem.getDropDate().isAfter(LocalDate.now())) {
            errors.rejectValue("dropDate", "dropDate.future", "Ngày nhận không được là ngày trong tương lai");
        }

        if (gameItem.getMarketPrice() == null || gameItem.getMarketPrice() <= 0) {
            errors.rejectValue("marketPrice", "marketPrice.invalid", "Giá thị trường phải lớn hơn 0");
        }
    }
}
