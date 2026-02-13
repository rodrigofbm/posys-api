package br.com.posys.api.application.input.cellphone;

import jakarta.validation.constraints.NotNull;

public class CellPhoneRequest {
    @NotNull
    private Short prefix;
    @NotNull
    private String ddd;
    @NotNull
    private Long number;

    public String getDdd() {
        return ddd;
    }

    public void setDdd(String ddd) {
        this.ddd = ddd;
    }

    public Long getNumber() {
        return number;
    }

    public void setNumber(Long number) {
        this.number = number;
    }

    public Short getPrefix() {
        return prefix;
    }

    public void setPrefix(Short prefix) {
        this.prefix = prefix;
    }
}
