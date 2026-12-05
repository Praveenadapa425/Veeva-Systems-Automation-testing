package java_concepts.DesignPatterns.singleton;

public class Main {
    public static void main(String[] args) {
        EagarSingleton es = EagarSingleton.getInstance();


        LazySingleton ls = LazySingleton.getInstance();

        LazyWithDoubleChecked lds = LazyWithDoubleChecked.getInstance();



    }
}
