import java.util.ArrayList;
import java.util.Scanner;

public class DataRedundancySystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<String> emails = new ArrayList<>();

        emails.add("ram@gmail.com");
        emails.add("sita@gmail.com");

        System.out.println("=== Data Redundancy Removal System ===");

        System.out.print("Enter Email: ");
        String newEmail = sc.nextLine();

        if(emails.contains(newEmail)) {
            System.out.println("Duplicate Data Found!");
            System.out.println("Data Not Added.");
        } else {
            emails.add(newEmail);
            System.out.println("Unique Data Added Successfully!");
        }

        System.out.println("\nStored Records:");

        for(String email : emails) {
            System.out.println(email);
        }

        sc.close();
    }
}