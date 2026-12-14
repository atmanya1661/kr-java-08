public class Main {
    public static void main(String[] args) {
        Delivery delivery = new Delivery();

        try {
            delivery.add(new Parcel("T1", "Moscow", 1000, 50000, false));
            delivery.add(new Parcel("T2", "Moscow", 300, 20000, true));
            delivery.add(new Parcel("T3", "Kazan", 1500, 70000, false));
            delivery.add(new Parcel("T4", "Kazan", 800, 40000, false));
            delivery.add(new Parcel("T5", "Sochi", 2000, 90000, true));
        } catch (IllegalArgumentException e) {
            System.out.println("Error adding parcel: " + e.getMessage());
        }

        try {
            new Parcel("", "Moscow", 100, 100, false);
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid parcel: " + e.getMessage());
        }

        try {
            delivery.add(new Parcel("T1", "Moscow", 500, 30000, false));
        } catch (IllegalArgumentException e) {
            System.out.println("Duplicate: " + e.getMessage());
        }

        System.out.println("All parcels: " + delivery.getAll());
        System.out.println("Find T2: " + delivery.findByTrackNumber("T2"));
        System.out.println("Find T999: " + delivery.findByTrackNumber("T999"));
        System.out.println("Undelivered to Kazan: " + delivery.undeliveredTo("Kazan"));
        System.out.println("Grouped by city: " + delivery.groupByCity());
        System.out.println("Remove T3: " + delivery.remove("T3"));
        System.out.println("Remove T999: " + delivery.remove("T999"));
    }
}