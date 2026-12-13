package java_concepts.oops.abstraction_new;

public class AwsS3Storage extends CloudStorage{

    public AwsS3Storage(String bucketName){
        super(bucketName);
    }

    @Override
    public String encrpt(String rawData){
        return "[encrypted: "+rawData + "]";
    }

    @Override
    public void uploadFile(String fileName , double sizeGB){
        logSecurity();
        String safeName = encrpt(fileName);
        usedSpaceGB += sizeGB;
        System.out.println("Uploaded " + safeName + " (" + sizeGB + " GB) to S3 bucket: " + bucketName);
    }
}
