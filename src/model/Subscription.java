package model;

public class Subscription {
    private User user;
    private Plan plan;

    public Subscription(User user,Plan plan) {
        this.user = user;
        this.plan = plan;
    }

    public User getUser() {
        return user;
    }

    public Plan getPlan() {
        return plan;
    }
}

