package java_concepts.oops.abstraction_new;

public class Main {
    public static void main(String[] args) {
        CloudStorage s = new AwsS3Storage("Praveen-prod-bucket1");

        s.uploadFile("script1",0.5);
        s.uploadFile("BackUp.zip" , 2.8);
        s.showStorageUsage();
    }
}
