package br.com.posys.api.application.input.address;

import br.com.posys.api.application.common.validation.NotNullOrBlank;

import br.com.posys.api.application.input.city.CityRequest;
import jakarta.validation.Valid;
import org.hibernate.validator.constraints.Length;

public class AddressCreateRequest {
    @NotNullOrBlank
    @Length(min = 8, max = 8)
    private String zipcode;
    @NotNullOrBlank
    @Length(min = 8, max = 150)
    private String street;
    @NotNullOrBlank
    @Length(min = 1, max = 10)
    private String number;
    @NotNullOrBlank
    @Length(min = 5, max = 80)
    private String neighborhood;

    @Length(max = 120)
    private String complement;
    @NotNullOrBlank
    @Length(min = 3, max = 20)
    private String state;
    @Valid
    private Long cityId;

    public String getZipcode() {
        return zipcode;
    }

    public void setZipcode(String zipcode) {
        this.zipcode = zipcode;
    }

    public String getStreet() {
        return street;
    }

    public void setStreet(String street) {
        this.street = street;
    }

    public String getNumber() {
        return number;
    }

    public void setNumber(String number) {
        this.number = number;
    }

    public String getNeighborhood() {
        return neighborhood;
    }

    public void setNeighborhood(String neighborhood) {
        this.neighborhood = neighborhood;
    }

    public String getComplement() {
        return complement;
    }

    public void setComplement(String complement) {
        this.complement = complement;
    }

    public String getState() {
        return state;
    }

    public void setState(String state) {
        this.state = state;
    }

    public Long getCityId() {
        return cityId;
    }

    public void setCityId(Long cityId) {
        this.cityId = cityId;
    }
}
