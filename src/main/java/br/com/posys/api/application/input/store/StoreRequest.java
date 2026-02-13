package br.com.posys.api.application.input.store;

import java.math.BigDecimal;
import java.time.OffsetDateTime;

import br.com.posys.api.application.common.validation.DeliveryFee;
import br.com.posys.api.application.input.address.AddressCreateRequest;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.hibernate.validator.constraints.Length;

public class StoreRequest {
    @NotBlank
    @Length(min = 5, max = 80)
    private String name;

    @DeliveryFee
    private BigDecimal deliveryFee;

    @Valid
    @NotNull
    private AddressCreateRequest address;

    @Schema(accessMode = Schema.AccessMode.READ_ONLY)
    private Boolean active =  Boolean.TRUE;

    @Schema(accessMode = Schema.AccessMode.READ_ONLY)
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

    public BigDecimal getDeliveryFee() {
        return deliveryFee;
    }

    public void setDeliveryFee(BigDecimal deliveryFee) {
        this.deliveryFee = deliveryFee;
    }

    public AddressCreateRequest getAddress() {
        return address;
    }

    public void setAddress(AddressCreateRequest address) {
        this.address = address;
    }

    public Boolean getActive() {
        return active;
    }
}
