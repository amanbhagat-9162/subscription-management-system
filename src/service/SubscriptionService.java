package service;
import util.Database;
import model.*;

public class SubscriptionService {
    public void addPlan(Plan plan){
        Database.plans.add(plan);
        System.out.println("Plan added succesfully");
    }
    public void showPlan(){
        if(Database.plans.isEmpty()){
            System.out.println("No Plans available");
        }
        for(Plan p : Database.plans){
            System.out.println(p);
        }
    }
    public void subscribe(User user,int planId){
        for(Plan p : Database.plans){
            if(p.getId() == planId){
                Database.subscriptions.add(new Subscription(user,p));
                System.out.println("Subcription Successfully");
                return;
            }
        }
        System.out.println("Plan not found");
    }
    public void cancelSubscription(int userId){
        Database.subscriptions.removeIf(
                s -> s.getUser().getId() == userId
        );
        System.out.println("Subscription cancelled");
    }
    public void showUserSubscription(int userId){
        boolean found = false;
        for(Subscription s : Database.subscriptions){
            if(s.getUser().getId() == userId){
                System.out.println(s.getPlan());
                found = true;
            }
        }
        if(!found){
            System.out.println("No active subscription");
        }
    }

}
