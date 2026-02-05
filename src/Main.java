import java.util.Scanner;
import model.*;
import service.SubscriptionService;



public class Main {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        SubscriptionService service  = new SubscriptionService();
        User user  = new User(1,"Aman");

        while(true){
            System.out.println("-- Subscription Management System --");
            System.out.println("1 : Add Plans");
            System.out.println("2 : View Plans");
            System.out.println("3 : Subscribe");
            System.out.println("4 : Cancel Subscription");
            System.out.println("5 : View My Subscriptions");
            System.out.println("6 : Exit");

            System.out.println("Enter Choice : ");
            int choice = sc.nextInt();
            switch(choice){
                case 1 :
                    System.out.print("Plan Id : ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.println("Plan Name :");
                    String name = sc.nextLine();

                    System.out.println("Price : ");
                    double price = sc.nextDouble();

                    System.out.print("Duration (months): ");
                    int duration = sc.nextInt();

                    service.addPlan(new Plan(id, name, price, duration));
                    break;

                case 2 :
                    System.out.println("case 2");
                    service.showPlan();
                    break;

                case 3 :
                    System.out.println("Enter Plan IDs : ");
                    int pid = sc.nextInt();
                    service.subscribe(user,pid);
                    break;

                case 4:
                    service.cancelSubscription(user.getId());
                    break;

                case 5:
                    service.showUserSubscription(user.getId());
                    break;

                case 6:
                    System.out.println("Thank you!");
                    System.exit(0);

                default:
                    System.out.println("Invalid choice!");



            }


        }
    }
}
