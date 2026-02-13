package br.com.posys.api.core.storage;

import com.amazonaws.auth.AWSStaticCredentialsProvider;
import com.amazonaws.auth.BasicAWSCredentials;
import com.amazonaws.services.s3.AmazonS3;
import com.amazonaws.services.s3.AmazonS3ClientBuilder;
import br.com.posys.api.domain.usecase.FileStorage;
import br.com.posys.api.infra.usecase.LocalFileStorage;
import br.com.posys.api.infra.usecase.S3FileStorage;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class StorageConfig {
    private final StorageProperties storageProperties;

    public StorageConfig(StorageProperties storageProperties) {
        this.storageProperties = storageProperties;
    }

    @Bean
    public AmazonS3 amazonS3() {
        var s3Properties = storageProperties.getS3();
        var credentials = new BasicAWSCredentials(s3Properties.getAccessKey(), s3Properties.getAccessKeySecret());
        return AmazonS3ClientBuilder.standard()
                .withCredentials(new AWSStaticCredentialsProvider(credentials))
                .withRegion(s3Properties.getRegion())
                .build();
    }

    @Bean
    public FileStorage fileStorage() {
        if(storageProperties.getType().equals(StorageProperties.StorageType.LOCAL))
            return new LocalFileStorage(storageProperties);
        else
            return new S3FileStorage(amazonS3(), storageProperties);
    }
}
