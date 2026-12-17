package Oop;

public class Subscription {
    int id;
    String name;
    String category;
    String cycle;
    double price;
    String nextDate;
    String status;
    boolean deleted;

    public Subscription(int id, String name, String category, String cycle,
                        double price, String nextDate, String status, boolean deleted) {
        this.id = id;
        this.name = name;
        this.category = category;
        this.cycle = cycle;
        this.price = price;
        this.nextDate = nextDate;
        this.status = status;
        this.deleted = deleted;
    }
}