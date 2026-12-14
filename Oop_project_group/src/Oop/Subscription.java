package Oop;

import java.time.LocalDate;

public class Subscription {
    String id;
    String name;
    String category;
    String cycle;
    double price;
    LocalDate nextDate;
    String status;
    boolean deleted;

    public Subscription(String id, String name, String category, String cycle,
                        double price, LocalDate nextDate, String status, boolean deleted) {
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