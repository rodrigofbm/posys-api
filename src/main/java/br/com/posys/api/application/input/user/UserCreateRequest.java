package br.com.posys.api.application.input.user;

import java.time.OffsetDateTime;

import br.com.posys.api.application.common.validation.NotNullOrBlank;
import br.com.posys.api.application.input.address.AddressCreateRequest;
import br.com.posys.api.application.input.cellphone.CellPhoneRequest;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import org.hibernate.validator.constraints.Length;

public class UserCreateRequest {

    @NotBlank
    @Length(min = 3, max = 255)
    private String name;

    @Email
    @NotBlank
    @Length(min = 5, max = 255)
    private String email;

    @Length(max = 255)
    private String password;

    @Valid
    @NotNull
    private CellPhoneRequest cellPhone;

    @NotNullOrBlank
    @Length(min = 11, max = 11)
    private String cpf;

    @Valid
    private AddressCreateRequest address;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Boolean getActive() {
        return true;
    }

    public OffsetDateTime getCreatedAt() {
        return OffsetDateTime.now();
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public CellPhoneRequest getCellPhone() {
        return cellPhone;
    }

    public void setCellPhone(CellPhoneRequest cellPhone) {
        this.cellPhone = cellPhone;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public AddressCreateRequest getAddress() {
        return address;
    }

    public void setAddress(AddressCreateRequest address) {
        this.address = address;
    }
}
