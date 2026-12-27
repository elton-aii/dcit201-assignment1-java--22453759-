public class VehicleTest {

    public static void main(String[] args) {

        Vehicle[] vehicles = {

            new Trotro("GR-1234-24", 15, 5.00,
                    "Madina to Accra"),

            new Taxi("GR-5678-25", 10.00,
                    true),

            new IntercityBus("AS-2345-24", 45, 30.00,
                    "STC"),

            new VipBus("GR-9876-25", 30, 50.00,
                    "VIP Jeoun", true)
        };

        System.out.println("===== TRANSPORT FARE SYSTEM =====");

        for (Vehicle vehicle : vehicles) {

            System.out.println("\n" + vehicle.getDetails());

            System.out.printf("Fare for 20 km: GHS %.2f%n",
                    vehicle.calculateFare(20));
        }
    }
}
