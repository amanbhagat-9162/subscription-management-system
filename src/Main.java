//import java.util.Scanner;
//import model.*;
//import service.SubscriptionService;
//
//
//
//public class Main {
//    public static void main(String[] args){
//        Scanner sc = new Scanner(System.in);
//        SubscriptionService service  = new SubscriptionService();
//        User user  = new User(1,"Aman");
//
//        while(true){
//            System.out.println("-- Subscription Management System --");
//            System.out.println("1 : Add Plans");
//            System.out.println("2 : View Plans");
//            System.out.println("3 : Subscribe");
//            System.out.println("4 : Cancel Subscription");
//            System.out.println("5 : View My Subscriptions");
//            System.out.println("6 : Exit");
//
//            System.out.println("Enter Choice : ");
//            int choice = sc.nextInt();
//            switch(choice){
//                case 1 :
//                    System.out.print("Plan Id : ");
//                    int id = sc.nextInt();
//                    sc.nextLine();
//
//                    System.out.println("Plan Name :");
//                    String name = sc.nextLine();
//
//                    System.out.println("Price : ");
//                    double price = sc.nextDouble();
//
//                    System.out.print("Duration (months): ");
//                    int duration = sc.nextInt();
//
//                    service.addPlan(new Plan(id, name, price, duration));
//                    break;
//
//                case 2 :
//                    System.out.println("case 2");
//                    service.showPlan();
//                    break;
//
//                case 3 :
//                    System.out.println("Enter Plan IDs : ");
//                    int pid = sc.nextInt();
//                    service.subscribe(user,pid);
//                    break;
//
//                case 4:
//                    service.cancelSubscription(user.getId());
//                    break;
//
//                case 5:
//                    service.showUserSubscription(user.getId());
//                    break;
//
//                case 6:
//                    System.out.println("Thank you!");
//                    System.exit(0);
//
//                default:
//                    System.out.println("Invalid choice!");
//
//
//
//            }


//
//
//        }
//    }
//}
import model.*;
import service.SubscriptionService;
import util.Database;

import java.time.LocalDate;
import java.util.*;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        SubscriptionService service = new SubscriptionService();

        // sample users
//        User u1 = new User(1,"Aman",Priority.HIGH);
//        User u2 = new User(2,"Ravi",Priority.MEDIUM);

//        Database.users.add(u1);
//        Database.users.add(u2);

        while(true){

            System.out.println("\n--- Subscription Management System ---");
            System.out.println("1. Bulk Add Plans");
            System.out.println("2. View All Plans");
            System.out.println("3. Subscribe User");
            System.out.println("4. Get Plans By User Id");
            System.out.println("5. Highest Revenue Subscription");
            System.out.println("6. Average Users Per Subscription");
            System.out.println("7. Get Plans Between Dates");
            System.out.println("8. Get Plans Between Dates (ASC/DESC)");
            System.out.println("9. Exit");


            System.out.print("Enter choice: ");
            int choice = sc.nextInt();

            switch(choice){

                // BULK ADD PLANS
                case 1:
                    System.out.print("How many plans to add? ");
                    int n = sc.nextInt();

                    List<Plan> planList = new ArrayList<>();

                    for(int i=0;i<n;i++){
                        System.out.print("Plan Id: ");
                        int id = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Name: ");
                        String name = sc.nextLine();

                        System.out.print("Price: ");
                        double price = sc.nextDouble();

                        System.out.print("Duration: ");
                        int duration = sc.nextInt();

                        planList.add(
                                new Plan(id,name,price,duration)
                        );
                    }

                    service.bulkCreatePlans(planList);
                    System.out.println("Plans added successfully!");
                    break;

                // VIEW PLANS
                case 2:
                    for(Plan p : Database.plans){
                        System.out.println(p);
                    }
                    break;

                // SUBSCRIBE
                case 3:
                    System.out.print("Enter User Id: ");
                    int uid = sc.nextInt();

                    System.out.print("Enter Plan Id: ");
                    int pid = sc.nextInt();

                    User user = null;
                    for(User u : Database.users){
                        if(u.getId()==uid){
                            user = u;
                            break;
                        }
                    }

                    Plan plan = null;
                    for(Plan p : Database.plans){
                        if(p.getId()==pid){
                            plan = p;
                            break;
                        }
                    }

                    if(user!=null && plan!=null){
                        Database.subscriptions.add(
                                new Subscription(
                                        Database.subscriptions.size()+1,
                                        user,
                                        plan
                                )
                        );
                        System.out.println("Subscribed successfully!");
                    } else {
                        System.out.println("User or Plan not found!");
                    }
                    break;

                // GET PLANS BY USER
                case 4:
                    System.out.print("Enter User Id: ");
                    int userId = sc.nextInt();

                    List<Plan> plans =
                            service.getPlansByUserId(userId);

                    for(Plan p: plans){
                        System.out.println(p);
                    }
                    break;

                // HIGHEST REVENUE
                case 5:
                    Subscription s =
                            service.highestRevenueSubscription();

                    if(s!=null){
                        System.out.println(
                                s.getPlan()
                        );
                    } else {
                        System.out.println("No subscriptions");
                    }
                    break;

                // AVERAGE USERS
                case 6:
                    double avg =
                            service.averageUsersPerSubscription();

                    System.out.println("Average: "+avg);
                    break;
                case 7:
                    System.out.print("Enter start date (yyyy-mm-dd): ");
                    String s1 = sc.next();
                    System.out.print("Enter end date (yyyy-mm-dd): ");
                    String s2 = sc.next();

                    LocalDate start = LocalDate.parse(s1);
                    LocalDate end = LocalDate.parse(s2);

                    List<Plan> plansBetween =
                            service.getPlansBetweenDates(start, end);

                    for (Plan p : plansBetween) {
                        System.out.println(p);
                    }
                    break;
                case 8:
                    System.out.print("Enter start date (yyyy-mm-dd): ");
                    String d1 = sc.next();
                    System.out.print("Enter end date (yyyy-mm-dd): ");
                    String d2 = sc.next();

                    System.out.print("Enter order (ASC/DESC): ");
                    String order = sc.next().toUpperCase();

                    boolean asc = order.equals("ASC");

                    LocalDate st = LocalDate.parse(d1);
                    LocalDate en = LocalDate.parse(d2);

                    List<Plan> sortedPlans =
                            service.getPlansBetweenDatesSorted(st, en, asc);

                    for (Plan p : sortedPlans) {
                        System.out.println(p);
                    }
                    break;

                case 9:
                    System.out.println("Thank you!");
                    System.exit(0);

                default:
                    System.out.println("Invalid choice!");
            }
//            System.out.println(Database.users);

        }
    }
}
