package model;

import java.time.LocalDate;

public class Subscription {

    private int id;
    private User user;
    private Plan plan;
    private LocalDate startDate;
    private LocalDate endDate;

    public Subscription(int id, User user, Plan plan) {
        this.id = id;
        this.user = user;
        this.plan = plan;
        this.startDate = LocalDate.now();
        this.endDate = startDate.plusMonths(plan.getDuration());
    }

    public User getUser() { return user; }
    public Plan getPlan() { return plan; }
}
