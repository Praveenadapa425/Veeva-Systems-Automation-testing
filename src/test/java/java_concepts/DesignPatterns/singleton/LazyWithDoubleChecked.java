package java_concepts.DesignPatterns.singleton;

public class LazyWithDoubleChecked {
    private static LazyWithDoubleChecked instance ;

    private LazyWithDoubleChecked(){}

    public static LazyWithDoubleChecked getInstance() {
        if(instance == null){
            synchronized (LazyWithDoubleChecked.class){
                if(instance == null){
                    return new LazyWithDoubleChecked();
                }
            }
        }
        return instance;
    }
}
