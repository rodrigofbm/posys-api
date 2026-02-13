package br.com.posys.api.application.common.validation;

import org.springframework.web.multipart.MultipartFile;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class FileContentTypeValidator implements ConstraintValidator<FileContentType, MultipartFile> {
    private List<String> allowedContentTypes = new ArrayList<>();

    @Override
    public void initialize(FileContentType fileContentType) {
        allowedContentTypes = Arrays.asList(fileContentType.allowed());
    }

    @Override
    public boolean isValid(MultipartFile value, ConstraintValidatorContext context) {
        return value == null || allowedContentTypes.contains(value.getContentType());
    }
}
