//package service;
//import util.Database;
//import model.*;
//import java.time.LocalDate;
//import java.util.*;
//public class SubscriptionService {
//    public void addPlan(Plan plan){
//        Database.plans.add(plan);
//        System.out.println("Plan added successfully");
//    }
//    public void bulkCreatePlans(List<Plan> plans) {
//        Database.plans.addAll(plans);
//    }
//    public void bulkDeletePlans(List<Integer> ids) {
//        Database.plans.removeIf(p -> ids.contains(p.getId()));
//    }
//    public List<Plan> getPlansBetweenDates(LocalDate start, LocalDate end) {
//        List<Plan> result = new ArrayList<>();
//        for (Plan p : Database.plans) {
//            if (!p.getCreatedDate().isBefore(start)
//                    && !p.getCreatedDate().isAfter(end)) {
//                result.add(p);
//            }
//        }
//        return result;
//    }
//    public void showPlan(){
//        if(Database.plans.isEmpty()){
//            System.out.println("No Plans available");
//        }
//
//        Database.plans.stream()
//                .forEach(System.out :: println);
////        for(Plan p : Database.plans){
////            System.out.println(p);
////        }
//    }
//    public void subscribe(User user,int planId){
////        for(Plan p : Database.plans){
////            if(p.getId() == planId){
////                Database.subscriptions.add(new Subscription(user,p));
////                System.out.println("Subscription Successfully");
////                return;
////            }
////        }
////        System.out.println("Plan not found");
//        Database.plans.stream()
//                .filter(p->p.getId() == planId)
//                .findFirst()
//                .ifPresentOrElse(
//                        p->{
//                            Database.subscriptions.add(new Subscription(user,p));
//                            System.out.println("Subscription Successfully");
//                        },
//                        ()->System.out.println("Plan Not Found!")
//                );
//    }
//
//    public void cancelSubscription(int userId){
//        Database.subscriptions.removeIf(
//                s -> s.getUser().getId() == userId
//        );
//        System.out.println("Subscription cancelled");
//    }
//    public void showUserSubscription(int userId){
//        boolean found = false;
//        Database.subscriptions.stream()
//                .filter(s->s.getUser().getId() == userId)
//                .peek(s->System.out.println(s.getPlan()))
//                .findAny()
//                .isPresent();
////        for(Subscription s : Database.subscriptions){
////            if(s.getUser().getId() == userId){
////                System.out.println(s.getPlan());
////                found = true;
////            }
////        }
//        if(!found){
//            System.out.println("No active subscription");
//        }
//    }
//
//}
package service;

import model.*;
import util.Database;

import java.time.LocalDate;
import java.util.*;

public class SubscriptionService {

    // BULK CREATE PLANS
    public void bulkCreatePlans(List<Plan> plans) {
        Database.plans.addAll(plans);
    }

    // BULK DELETE
    public void bulkDeletePlans(List<Integer> ids) {
        Database.plans.removeIf(p -> ids.contains(p.getId()));
    }

    // GET PLAN BY USER ID
    public List<Plan> getPlansByUserId(int userId) {
        List<Plan> result = new ArrayList<>();
        for (Subscription s : Database.subscriptions) {
            if (s.getUser().getId() == userId) {
                result.add(s.getPlan());
            }
        }
        return result;
    }

    // PLANS BETWEEN DATES
    public List<Plan> getPlansBetweenDates(LocalDate start, LocalDate end) {
        List<Plan> result = new ArrayList<>();
        for (Plan p : Database.plans) {
            if (!p.getCreatedDate().isBefore(start)
                    && !p.getCreatedDate().isAfter(end)) {
                result.add(p);
            }
        }
        return result;
    }

    // ASC / DESC
    public List<Plan> getPlansSortedByDate(boolean asc) {
        List<Plan> list = new ArrayList<>(Database.plans);

        list.sort((a,b) ->
                asc ? a.getCreatedDate().compareTo(b.getCreatedDate())
                        : b.getCreatedDate().compareTo(a.getCreatedDate())
        );

        return list;
    }
    public List<Plan> getPlansBetweenDatesSorted(
            LocalDate start,
            LocalDate end,
            boolean ascending) {

        List<Plan> result = getPlansBetweenDates(start, end);

        result.sort((p1, p2) -> {
            if (ascending)
                return p1.getCreatedDate().compareTo(p2.getCreatedDate());
            else
                return p2.getCreatedDate().compareTo(p1.getCreatedDate());
        });

        return result;
    }


    // PRIORITY USERS BETWEEN DATES
    public List<User> getPriorityUsers(LocalDate start, LocalDate end) {
        List<User> result = new ArrayList<>();

        for(User u : Database.users) {
            if(u.getPriority() == Priority.HIGH &&
                    !u.getCreatedDate().isBefore(start) &&
                    !u.getCreatedDate().isAfter(end)) {
                result.add(u);
            }
        }
        return result;
    }

    // HIGHEST REVENUE SUBSCRIPTION
    public Subscription highestRevenueSubscription() {
        Subscription best = null;
        double max = 0;

        for(Subscription s : Database.subscriptions) {
            if(s.getPlan().getPrice() > max) {
                max = s.getPlan().getPrice();
                best = s;
            }
        }
        return best;
    }

    // AVERAGE USERS PER SUBSCRIPTION
    public double averageUsersPerSubscription() {

        Set<Integer> users = new HashSet<>();

        for(Subscription s : Database.subscriptions) {
            users.add(s.getUser().getId());
        }

        if(users.size()==0) return 0;

        return (double) Database.subscriptions.size() / users.size();
    }
}
