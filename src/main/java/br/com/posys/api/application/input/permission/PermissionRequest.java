package br.com.posys.api.application.input.permission;

import org.hibernate.validator.constraints.Length;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.OffsetDateTime;

public class PermissionRequest {
    @NotBlank
    @Length(min = 3, max = 60)
    private String name;
    @NotNull
    private Boolean active;
    @NotBlank
    @Length(min = 3, max = 80)
    private String description;

    private OffsetDateTime createdAt = OffsetDateTime.now();

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Boolean getActive() {
        return active;
    }

    public void setActive(Boolean active) {
        this.active = active;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public OffsetDateTime getCreatedAt() {
        return createdAt;
    }
}
