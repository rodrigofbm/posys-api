package br.com.posys.api.application.input.user;

import br.com.posys.api.application.common.validation.NotNullOrBlank;
import br.com.posys.api.application.input.address.AddressCreateRequest;
import br.com.posys.api.application.input.cellphone.CellPhoneRequest;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import org.hibernate.validator.constraints.Length;

public class UserUpdateRequest {
    @NotBlank
    @Length(min = 3, max = 255)
    private String name;

    @Valid
    @NotNull
    private CellPhoneRequest cellPhone;

    @Valid
    private AddressCreateRequest address;

    @NotNullOrBlank
    @Length(min = 11, max = 11)
    private String cpf;

    private String oldPassword;

    private String newPassword;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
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

    public String getOldPassword() {
        return oldPassword;
    }

    public void setOldPassword(String oldPassword) {
        this.oldPassword = oldPassword;
    }

    public String getNewPassword() {
        return newPassword;
    }

    public void setNewPassword(String newPassword) {
        this.newPassword = newPassword;
    }

    public AddressCreateRequest getAddress() {
        return address;
    }

    public void setAddress(AddressCreateRequest address) {
        this.address = address;
    }
}
