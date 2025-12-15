import java.util.Scanner;

public class CommunityReliefRequestSystem {

    static Scanner sc = new Scanner(System.in);

    static String requesterName;
    static String address;
    static String typeOfHelp;
    static boolean isSubmitted = false;

    public static void main(String[] args) {
        int choice;

        do {
            System.out.println("====================================");
            System.out.println(" COMMUNITY RELIEF REQUEST SYSTEM ");
            System.out.println("====================================");
            System.out.println("1. Submit Help Request");
            System.out.println("2. View Request Details");
            System.out.println("3. Exit");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();
            sc.nextLine(); // clear buffer

            switch (choice) {
                case 1:
                    submitRequest();
                    break;
                case 2:
                    viewRequest();
                    break;
                case 3:
                    System.out.println("Thank you for using the system. Stay safe!");
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.\n");
            }

        } while (choice != 3);
    }

    public static void submitRequest() {
        System.out.print("Enter your full name: ");
        requesterName = sc.nextLine();

        System.out.print("Enter your address: ");
        address = sc.nextLine();

        System.out.println("Type of help needed:");
        System.out.println("1. Food Assistance");
        System.out.println("2. Medical Help");
        System.out.println("3. Emergency Shelter");
        System.out.print("Select option: ");

        int option = sc.nextInt();
        sc.nextLine();

        switch (option) {
            case 1:
                typeOfHelp = "Food Assistance";
                break;
            case 2:
                typeOfHelp = "Medical Help";
                break;
            case 3:
                typeOfHelp = "Emergency Shelter";
                break;
            default:
                typeOfHelp = "Unknown";
        }

        isSubmitted = true;
        System.out.println("\nYour request has been successfully submitted.\n");
    }

    public static void viewRequest() {
        if (!isSubmitted) {
            System.out.println("No request found. Please submit a request first.\n");
            return;
        }

        System.out.println("\n----- RELIEF REQUEST DETAILS -----");
        System.out.println("Name: " + requesterName);
        System.out.println("Address: " + address);
        System.out.println("Type of Help Needed: " + typeOfHelp);
        System.out.println("Status: Pending Review");
        System.out.println("----------------------------------\n");
    }
}
