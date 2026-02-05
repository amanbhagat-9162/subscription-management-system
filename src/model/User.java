package model;

import java.time.LocalDate;

public class User {

    private int id;
    private String name;
    private Priority priority;
    private LocalDate createdDate;

    public User(int id, String name, Priority priority) {
        this.id = id;
        this.name = name;
        this.priority = priority;
        this.createdDate = LocalDate.now();
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public Priority getPriority() { return priority; }
    public LocalDate getCreatedDate() { return createdDate; }
    @Override
    public String toString() {
        return "User{id=" + id +
                ", name='" + name + '\'' +
                ", priority=" + priority +
                '}';
    }

}
