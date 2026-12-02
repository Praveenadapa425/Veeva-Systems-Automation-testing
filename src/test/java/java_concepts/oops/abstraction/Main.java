package java_concepts.oops.abstraction;

public class Main {
    public static void main(String[] args) {
        Parent son = new Son();
        son.carrer();


        Daughter daughter = new Daughter();
        daughter.carrer();

        Son s2 = new Son();
        s2.carrer();
    }
}
