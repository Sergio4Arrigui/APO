import java.time.LocalDate;
import java.util.Random;
import java.util.Scanner;

public class RaffleSystem {
    static Scanner scanner = new Scanner(System.in);
    static Random  random = new Random();

    
    static String raffleName;
    static String raffleDescription;
    static double budget;
    static LocalDate eventDate;
    static String status ="CREATED";

    static String[] participants;
    static String[] secretFriend;

    public static void main(String[] args) {
        int option;

        do {
            showMenu();
            option = scanner.nextInt();
            scanner.nextLine();

            switch (option) {
                case 1:
                    registerRaffle();
                    break;
                case 2:
                    registerParticipants();
                    break;
                case 3:
                    showParticipants();
                    break;
                case 4:
                    generateRaffle();
                    break;
                case 5:
                    showSummary();
                    break;
                case 6:
                    System.out.println("Exiting system");
                    break;
                default:
                    System.out.println("Invalid option");
            }

        } while (option != 6);
    }
    
        public static void showMenu() {
        System.out.println("Menu");
        System.out.println("1. Register raffle");
        System.out.println("2. Register participants");
        System.out.println("3. Show participants");
        System.out.println("4. Generate raffle");
        System.out.println("5. Show raffle summary");
        System.out.println("6. Exit");
        System.out.print("Choose an option: ");
    }
    
    public static void registerRaffle(){

    }
    public static void registerParticipants(){

    }
    public static void showParticipants() {

    }
     public static void generateRaffle() {

    }
     public static void showSummary() {

     }
     

}
