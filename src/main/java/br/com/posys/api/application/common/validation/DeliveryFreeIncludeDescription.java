package br.com.posys.api.application.common.validation;

import static java.lang.annotation.ElementType.TYPE;
import static java.lang.annotation.RetentionPolicy.RUNTIME;

import java.lang.annotation.Retention;
import java.lang.annotation.Target;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

@Target(TYPE)
@Retention(RUNTIME)
@Constraint(validatedBy = { DeliveryFreeIncludeDescriptionValidator.class })
public @interface DeliveryFreeIncludeDescription {
    String message() default "descrição obrigatória inválida";

	Class<?>[] groups() default { };

	Class<? extends Payload>[] payload() default { };

    String fieldValue();

    String descriptionField();

    String requiredDescription();
}
