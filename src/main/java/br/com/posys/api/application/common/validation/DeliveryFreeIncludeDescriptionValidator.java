package br.com.posys.api.application.common.validation;

import java.math.BigDecimal;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import jakarta.validation.ValidationException;

import org.springframework.beans.BeanUtils;

public class DeliveryFreeIncludeDescriptionValidator implements ConstraintValidator <DeliveryFreeIncludeDescription, Object> {

    private String fieldValue;
    private String descriptionField;
    private String requiredDescription;
    
    @Override
    public void initialize(DeliveryFreeIncludeDescription constraint) {
        this.fieldValue = constraint.fieldValue();
        this.descriptionField = constraint.descriptionField();
        this.requiredDescription = constraint.requiredDescription();
    }

    @Override
    public boolean isValid(Object value, ConstraintValidatorContext context) {
        
        var deliveryFeeValue = (BigDecimal) getPropertyValue(value, fieldValue);
        var descriptionFieldValue = (String) getPropertyValue(value, descriptionField);

        if (deliveryFeeValue != null && BigDecimal.ZERO.compareTo(deliveryFeeValue) == 0) {
            var strings = descriptionFieldValue.split(" ");
            return String.format("%s %s", strings[strings.length -2], strings[strings.length -1]).toLowerCase().contains(requiredDescription.toLowerCase());
        }

        return true;
    }

    private Object getPropertyValue(Object value, String fieldValue) {
        try {
            return BeanUtils
                .getPropertyDescriptor(value.getClass(), fieldValue)
                .getReadMethod().invoke(value);
        } catch (Exception e) {
            throw new ValidationException(e);
        }
    }
}
