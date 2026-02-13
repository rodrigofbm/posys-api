package br.com.posys.api.application.dto.user;

import br.com.posys.api.application.dto.cellphone.CellPhoneDTO;

public class UserDTO {
    private Long id;
    private String name;
    private String email;
    private CellPhoneDTO cellPhone;
    private String cpf;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public CellPhoneDTO getCellPhone() {
        return cellPhone;
    }

    public void setCellPhone(CellPhoneDTO cellPhone) {
        this.cellPhone = cellPhone;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }
}
