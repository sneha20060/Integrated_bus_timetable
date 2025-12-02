import java.util.Scanner;

public class BusSearch {
    public static void main(String[] args) {

        String[] busNumbers = {"101", "102", "103"};
        String[] routes = {
            "City Center to Airport",
            "City Center to Railway Station",
            "City Center to University"
        };
        String[] timings = {"08:00 AM", "09:15 AM", "10:30 AM"};

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter route keyword to search (e.g., Airport): ");
        String keyword = sc.nextLine().toLowerCase();

        boolean found = false;

        System.out.println("\n=== Search Results ===");

        for (int i = 0; i < routes.length; i++) {
            if (routes[i].toLowerCase().contains(keyword)) {
                System.out.println("Bus Number : " + busNumbers[i]);
                System.out.println("Route      : " + routes[i]);
                System.out.println("Departure  : " + timings[i]);
                System.out.println("------------------------------");
                found = true;
            }
        }

        if (!found) {
            System.out.println("No buses found for the given route.");
        }

        sc.close();
    }
}
