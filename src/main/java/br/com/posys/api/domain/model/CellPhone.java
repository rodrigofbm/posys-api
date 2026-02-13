package br.com.posys.api.domain.model;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

import lombok.Data;

@Data
@Embeddable
public class CellPhone {
    @Column(name = "cell_phone_prefix", nullable = false)
    private Short prefix;
    @Column(name = "cell_phone_ddd", nullable = false)
    private String ddd;
    @Column(name = "cell_phone_number", nullable = false)
    private Long number;
}
