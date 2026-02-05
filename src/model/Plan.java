package model;

import java.time.LocalDate;

public class Plan {

    private int id;
    private String name;
    private double price;
    private int duration;
    private LocalDate createdDate;

    public Plan(int id, String name, double price, int duration) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.duration = duration;
        this.createdDate = LocalDate.now();
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public double getPrice() { return price; }
    public int getDuration() { return duration; }
    public LocalDate getCreatedDate() { return createdDate; }

//    public String toString() {
//        return id + " " + name + " ₹" + price;
//    }
//}

@Override
    public String toString() {
        return id + ". " + name + " | $" + price + " | " + duration  + "months";
    }
}
