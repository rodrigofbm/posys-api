package br.com.posys.api.application.input;

import br.com.posys.api.application.common.validation.FileContentType;
import br.com.posys.api.application.common.validation.FileSize;

import jakarta.validation.constraints.NotNull;

import org.springframework.http.MediaType;
import org.springframework.web.multipart.MultipartFile;

public class ProductPhotoRequest {
    @NotNull
    @FileSize(max = "1024KB")
    @FileContentType(allowed = { MediaType.IMAGE_JPEG_VALUE, MediaType.IMAGE_PNG_VALUE })
    private MultipartFile photo;
    //@NotBlank
    private String description;

    public MultipartFile getPhoto() {
        return photo;
    }

    public void setPhoto(MultipartFile photo) {
        this.photo = photo;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}
