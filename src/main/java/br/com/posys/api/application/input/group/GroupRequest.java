package br.com.posys.api.application.input.group;

import java.time.OffsetDateTime;

import jakarta.validation.constraints.NotBlank;

import io.swagger.v3.oas.annotations.media.Schema;
import org.hibernate.validator.constraints.Length;

public class GroupRequest {
    @NotBlank
    @Length(min = 3, max = 60)
    private String name;

    @Schema(accessMode = Schema.AccessMode.READ_ONLY)
    private OffsetDateTime createdAt = OffsetDateTime.now();

    @Schema(accessMode = Schema.AccessMode.READ_ONLY)
    private Boolean active = Boolean.TRUE;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public OffsetDateTime getCreatedAt() {
        return createdAt;
    }

    public Boolean getActive() {
        return active;
    }
}
