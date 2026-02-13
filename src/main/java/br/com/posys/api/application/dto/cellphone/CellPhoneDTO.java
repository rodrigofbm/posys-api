package br.com.posys.api.application.dto.cellphone;

public class CellPhoneDTO {
    private Short prefix;
    private String ddd;
    private Long number;

    public Short getPrefix() {
        return prefix;
    }

    public void setPrefix(Short prefix) {
        this.prefix = prefix;
    }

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
}
