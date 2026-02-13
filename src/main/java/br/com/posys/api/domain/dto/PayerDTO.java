package br.com.posys.api.domain.dto;

import jakarta.validation.constraints.NotNull;

public class PayerDTO {
    @NotNull
    private String firstName;

    @NotNull
    private String lastName;

    @NotNull
    private String email;

    @NotNull
    private String payerCpf;

    public PayerDTO() {
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPayerCpf() {
        return payerCpf;
    }

    public void setPayerCpf(String payerCpf) {
        this.payerCpf = payerCpf;
    }
}
