package java_concepts.oops.abstraction_new;

public abstract class CloudStorage implements Encryptable{
    protected final String bucketName;
    protected double usedSpaceGB;

    public CloudStorage(String bucketName ){
        this.bucketName = bucketName;
        this.usedSpaceGB = 0.0;
    }

    public void showStorageUsage(){
        System.out.println(bucketName +" used: "+usedSpaceGB+" GB");
    }

    public abstract void uploadFile(String fileName , double sizeGB);




}
