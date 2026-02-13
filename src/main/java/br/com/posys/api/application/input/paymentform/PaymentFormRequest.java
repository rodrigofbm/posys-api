package br.com.posys.api.application.input.paymentform;

import io.swagger.v3.oas.annotations.media.Schema;

import java.time.OffsetDateTime;

import jakarta.validation.constraints.NotBlank;

public class PaymentFormRequest {
    
    @NotBlank
    private String description;

    @Schema(accessMode = Schema.AccessMode.READ_ONLY)
    private Boolean active = Boolean.TRUE;

    @Schema(accessMode = Schema.AccessMode.READ_ONLY)
    private OffsetDateTime createdAt = OffsetDateTime.now();

    public OffsetDateTime getCreatedAt() {
        return createdAt;
    }

    public Boolean getActive() {
        return active;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}
