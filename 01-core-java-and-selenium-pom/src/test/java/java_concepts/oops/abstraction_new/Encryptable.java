package java_concepts.oops.abstraction_new;

public interface Encryptable {
    abstract String encrpt(String rawData);

    default void logSecurity(){
        System.out.println("256 encrpytion verified");
    }
}
