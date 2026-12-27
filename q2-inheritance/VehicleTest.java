// Name: FREDERICK KWAKU BOADU| Student ID: 22487326 | Question 2: Inheritance

public class VehicleTest {
    public static void main(String[] args) {
        Vehicle[] vehicles = {

            new Trotro("GR-1414-24", 15, 5.00, "Madina - Kantamanto"),
            new Taxi("GW-5678-23", 10.00, true),
            new IntercityBus("GS-9012-22", 45, 25.00, "STC"),
            new VipBus("GT-3456-24", 35, 30.00, "VIP Jeoun", true)
        };

        double km = 20.0;
        System.out.println("=== Transport Fares (" + km + " km Trip) ===");

        for (Vehicle v : vehicles) {
            
            System.out.println(v.getDetails());
            System.out.printf("Fare: GHS %.2f%n%n", v.calculateFare(km));
        }
    }
}