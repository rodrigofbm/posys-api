package br.com.posys.api.core.storage;

import com.amazonaws.regions.Regions;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Component
@ConfigurationProperties("posys.storage")
public class StorageProperties {

    private StorageType type = StorageType.LOCAL;

    private Local local = new Local();
    private S3 s3 = new S3();

    public Local getLocal() {
        return local;
    }

    public void setLocal(Local local) {
        this.local = local;
    }

    public S3 getS3() {
        return s3;
    }

    public void setS3(S3 s3) {
        this.s3 = s3;
    }

    public StorageType getType() {
        return type;
    }

    public void setType(StorageType type) {
        this.type = type;
    }

    public class S3 {
        private String accessKey;
        private String accessKeySecret;
        private String bucketName;
        private String folder;
        private Regions region;

        public String getAccessKey() {
            return accessKey;
        }

        public void setAccessKey(String accessKey) {
            this.accessKey = accessKey;
        }

        public String getAccessKeySecret() {
            return accessKeySecret;
        }

        public void setAccessKeySecret(String accessKeySecret) {
            this.accessKeySecret = accessKeySecret;
        }

        public String getBucketName() {
            return bucketName;
        }

        public void setBucketName(String bucketName) {
            this.bucketName = bucketName;
        }

        public String getFolder() {
            return folder;
        }

        public void setFolder(String folder) {
            this.folder = folder;
        }

        public Regions getRegion() {
            return region;
        }

        public void setRegion(Regions region) {
            this.region = region;
        }
    }

    public class Local {
        private String photosDirectory;

        public String getPhotosDirectory() {
            return photosDirectory;
        }

        public void setPhotosDirectory(String photosDirectory) {
            this.photosDirectory = photosDirectory;
        }
    }

    public enum StorageType {
        LOCAL, S3
    }
}
