package br.com.posys.api.application.input.product;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.hibernate.validator.constraints.Length;

import java.math.BigDecimal;
import java.time.OffsetDateTime;

public class ProductRequest {
    @NotBlank
    @Length(min = 3, max = 80)
    private String name;
    @NotBlank
    @Length(min = 3, max = 150)
    private String description;
    @NotNull
    private BigDecimal price;
    @NotNull
    private Boolean active;
    private OffsetDateTime createdAt = OffsetDateTime.now();

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public Boolean getActive() {
        return active;
    }

    public void setActive(Boolean active) {
        this.active = active;
    }

    public OffsetDateTime getCreatedAt() {
        return createdAt;
    }
}