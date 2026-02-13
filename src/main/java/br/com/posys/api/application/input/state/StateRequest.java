package br.com.posys.api.application.input.state;

import java.time.OffsetDateTime;


import jakarta.validation.constraints.NotBlank;
import org.hibernate.validator.constraints.Length;

public class StateRequest {

    @NotBlank
    @Length(min = 3, max = 40)
    private String name;

    private OffsetDateTime createdAt = OffsetDateTime.now();

    public OffsetDateTime getCreatedAt() {
        return createdAt;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}