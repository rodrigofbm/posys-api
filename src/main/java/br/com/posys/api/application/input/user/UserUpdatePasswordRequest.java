package br.com.posys.api.application.input.user;

import jakarta.validation.constraints.NotBlank;

import org.hibernate.validator.constraints.Length;

public class UserUpdatePasswordRequest {

    @NotBlank
    @Length(min = 5, max = 255)
    private String oldPassword;

    @NotBlank
    @Length(min = 5, max = 255)
    private String newPassword;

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
}
