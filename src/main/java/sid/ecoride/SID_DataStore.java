package sid.ecoride;

public class SID_DataStore {
    public static void seed(SID_InventoryService inv) {
        // Categories with rates from brief
        inv.add(new SID_Vehicle("C101", "Toyota Vitz", SID_Category.COMPACT_PETROL, 5000, 100, 50, 0.10, SID_Availability.AVAILABLE));
    

        inv.add(new SID_Vehicle("H201", "Toyota Aqua", SID_Category.HYBRID, 7500, 150, 60, 0.12, SID_Availability.AVAILABLE));
      
        inv.add(new SID_Vehicle("E301", "Nissan Leaf", SID_Category.ELECTRIC, 10000, 200, 40, 0.08, SID_Availability.AVAILABLE));

        inv.add(new SID_Vehicle("L401", "BMW X5", SID_Category.LUXURY_SUV, 15000, 250, 75, 0.15, SID_Availability.AVAILABLE));
    }
}
