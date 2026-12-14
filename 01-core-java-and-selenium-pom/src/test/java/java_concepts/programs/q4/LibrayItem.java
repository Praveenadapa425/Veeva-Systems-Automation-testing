package java_concepts.programs.q4;

public abstract class LibrayItem {

    private String id;
    private String title;
    private boolean available;

    public LibrayItem( String id ,String title) {
        this.title = title;
        this.id = id;
        this.available = true;
    }

    public String getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public boolean isAvailable() {
        return available;
    }

    abstract int getLoanDays();

    abstract double calculateFine(int daysLate);

    public void checkOut(){
        available = true;
    }

    public void checkIn(){
        available = false;
    }
}

class Book extends LibrayItem{
    int loanDays = 14;
    int finePerDay = 2;

    public Book(String id, String title) {
        super(id, title);
    }


    @Override
    int getLoanDays() {
        return loanDays;
    }

    @Override
    double calculateFine(int daysLate) {
        return daysLate * finePerDay;
    }
}

class DVD extends LibrayItem{
    int loanDays = 3;
    int finePerDay = 5;

    public DVD(String id, String title) {
        super(id, title);
    }


    @Override
    int getLoanDays() {
        return loanDays;
    }

    @Override
    double calculateFine(int daysLate) {
        return daysLate * finePerDay;
    }
}
class Magzine extends LibrayItem{
    int loanDays = 7;
    int finePerDay =1;

    public Magzine(String id, String title) {
        super(id, title);
    }


    @Override
    int getLoanDays() {
        return loanDays;
    }

    @Override
    double calculateFine(int daysLate) {
        return daysLate * finePerDay;
    }
}