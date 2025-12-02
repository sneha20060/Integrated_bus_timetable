public class BusTimetable {
    public static void main(String[] args) {

        String[][] timetable = {
            {"Bus No", "Route", "Departure"},
            {"101", "City Center → Airport", "08:00 AM"},
            {"102", "City Center → Railway Station", "09:15 AM"},
            {"103", "City Center → University", "10:30 AM"}
        };

        System.out.println("=== Integrated Bus Timetable ===");

        for (int i = 0; i < timetable.length; i++) {
            for (int j = 0; j < timetable[i].length; j++) {
                System.out.print(timetable[i][j] + "\t");
            }
            System.out.println();
        }
    }
}
