package java_concepts.DesignPatterns.singleton;

public class EagarSingleton {
    private static final EagarSingleton instance = new EagarSingleton();

    private EagarSingleton() {
    }

    public static EagarSingleton getInstance() {
        return instance;
    }
}
