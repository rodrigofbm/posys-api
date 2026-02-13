package br.com.posys.api.domain.model;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.Data;

@Data
@Embeddable
public class Address {
    @Column(name = "address_zipcode")
    private String zipcode;
    @Column(name = "address_street")
    private String street;
    @Column(name = "address_number")
    private String number;
    @Column(name = "address_neighborhood")
    private String neighborhood;
    @Column(name = "address_complement")
    private String complement;

    @ManyToOne
    @JoinColumn(name = "address_city_id")
    private City city;
}
