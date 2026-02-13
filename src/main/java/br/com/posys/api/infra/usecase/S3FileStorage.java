package br.com.posys.api.infra.usecase;

import br.com.posys.api.core.storage.StorageProperties;
import br.com.posys.api.domain.usecase.FileStorage;
import br.com.posys.api.infra.exception.StorageException;
import com.amazonaws.services.s3.AmazonS3;
import com.amazonaws.services.s3.model.CannedAccessControlList;
import com.amazonaws.services.s3.model.DeleteObjectRequest;
import com.amazonaws.services.s3.model.ObjectMetadata;
import com.amazonaws.services.s3.model.PutObjectRequest;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.util.StringUtils;

public class S3FileStorage implements FileStorage {
    private final Logger logger = LoggerFactory.getLogger(S3FileStorage.class);
    private final AmazonS3 amazonS3;
    private final StorageProperties storageProperties;

    public S3FileStorage(AmazonS3 amazonS3, StorageProperties storageProperties) {
        this.amazonS3 = amazonS3;
        this.storageProperties = storageProperties;
    }

    @Override
    public CustomFile get(String fileName) {
        var s3Properties = storageProperties.getS3();
        var filePath = s3Properties.getFolder() + "/" + fileName;
        var url = amazonS3.getUrl(s3Properties.getBucketName(), filePath);
        var myFile = new CustomFile();
        myFile.setUrl(url.toString());

        return myFile;
    }

    @Override
    public void upload(NewFile file) {
        try {
            var s3Properties = storageProperties.getS3();
            var filePath = getFilePath(file.getFileName());
            var metadata = new ObjectMetadata();
            metadata.setContentLength(file.getSize());
            metadata.setContentType(file.getContentType());
            var putObjectRequest = new PutObjectRequest(
                    s3Properties.getBucketName(),
                    filePath,
                    file.getInputStream(),
                    metadata
            ).withCannedAcl(CannedAccessControlList.PublicRead);

            amazonS3.putObject(putObjectRequest);
        } catch (Exception e) {
            logger.error(e.getMessage());
            System.out.println(e.getMessage());;
            throw new StorageException(e.getMessage(), e);
        }
    }

    @Override
    public void remove(String fileName) {
        try {
            var s3Properties = storageProperties.getS3();
            var deleteObjectRequest = new DeleteObjectRequest(s3Properties.getBucketName(), s3Properties.getFolder() + "/" + fileName);

            amazonS3.deleteObject(deleteObjectRequest);
        } catch (Exception e) {
            throw new StorageException("Não foi possível armazenar arquivo", e);
        }
    }

    @Override
    public void replace(String fileToRemove, NewFile newFile) {
        if(StringUtils.hasText(fileToRemove))
            remove(fileToRemove);
        upload(newFile);
    }

    private String getFilePath(String fileName) {
        var s3Properties = storageProperties.getS3();
        return String.format("%s/%s", s3Properties.getFolder(), fileName);
    }
}
