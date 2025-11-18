package sid.ecoride;

import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

public class SID_App {
    private final SID_InventoryService inventory = new SID_InventoryService();
    private final SID_BookingService bookingService = new SID_BookingService(inventory);
    private final SID_PricingService pricingService = new SID_PricingService();

    public static void main(String[] args) {
        SID_App app = new SID_App();
        SID_DataStore.seed(app.inventory);
        app.menu();
    }

    private void menu() {
        Scanner sc = new Scanner(System.in);
        System.out.println("EcoRide Car Rental (SID sample)\n");
        while (true) {
            System.out.println("""
1) List Vehicles
2) Add Vehicle
3) Update Vehicle
4) Remove Vehicle
5) Add Booking
6) Search Bookings
7) View Bookings on Date
8) Return Car & Invoice
9) Toggle Vehicle Availability
0) Exit
""");
            System.out.print("Select: ");
            String opt = sc.nextLine().trim();
            try {
                switch (opt) {
                    case "1" -> listVehicles();
                    case "2" -> addVehicle(sc);
                    case "3" -> updateVehicle(sc);
                    case "4" -> removeVehicle(sc);
                    case "5" -> addBooking(sc);
                    case "6" -> searchBookings(sc);
                    case "7" -> listBookingsByDate(sc);
                    case "8" -> returnAndInvoice(sc);
                    case "9" -> toggleAvailability(sc);
                    case "0" -> { System.out.println("Bye!"); return; }
                    default -> System.out.println("Invalid option, try again.");
                }
            } catch (Exception ex) {
                System.out.println("⚠️ Error: " + ex.getMessage());
            }
            System.out.println();
        }
    }

    // ================= VEHICLE MANAGEMENT =================

    private void listVehicles() {
        if (inventory.list().isEmpty()) {
            System.out.println("No vehicles available.");
        } else {
            inventory.list().forEach(v -> System.out.println(v.toString()));
        }
    }

    private void addVehicle(Scanner sc) {
        System.out.println("=== Add New Vehicle ===");
        System.out.print("Car ID: "); String id = sc.nextLine().trim();
        System.out.print("Model: "); String model = sc.nextLine().trim();

        System.out.print("Category (1=COMPACT_PETROL, 2=HYBRID, 3=ELECTRIC, 4=LUXURY_SUV): ");
        int catOpt = Integer.parseInt(sc.nextLine().trim());
        SID_Category category = switch (catOpt) {
            case 1 -> SID_Category.COMPACT_PETROL;
            case 2 -> SID_Category.HYBRID;
            case 3 -> SID_Category.ELECTRIC;
            case 4 -> SID_Category.LUXURY_SUV;
            default -> throw new IllegalArgumentException("Invalid category selection.");
        };

        System.out.print("Daily Rental (LKR): ");
        double rate = Double.parseDouble(sc.nextLine().trim());
        System.out.print("Free KM per Day: ");
        int free = Integer.parseInt(sc.nextLine().trim());
        System.out.print("Extra KM charge (LKR): ");
        double extra = Double.parseDouble(sc.nextLine().trim());
        System.out.print("Tax Rate (%): ");
        double tax = Double.parseDouble(sc.nextLine().trim()) / 100.0;

        SID_Vehicle v = new SID_Vehicle(id, model, category, rate, free, extra, tax, SID_Availability.AVAILABLE);
        inventory.add(v);
        System.out.println("✅ Vehicle added successfully.");
    }

    private void updateVehicle(Scanner sc) {
        System.out.print("Enter Vehicle ID to update: ");
        String id = sc.nextLine().trim();
        SID_Vehicle v = inventory.get(id);
        if (v == null) {
            System.out.println("❌ Vehicle not found!");
            return;
        }
        System.out.println("Editing vehicle: " + v);

        System.out.print("New model (Enter to skip): ");
        String model = sc.nextLine().trim();
        if (!model.isEmpty()) v.setModel(model);

        System.out.print("New daily rental fee (Enter to skip): ");
        String rateStr = sc.nextLine().trim();
        if (!rateStr.isEmpty()) v.setDailyRate(Double.parseDouble(rateStr));

        System.out.print("New free km/day (Enter to skip): ");
        String freeStr = sc.nextLine().trim();
        if (!freeStr.isEmpty()) v.setFreeKmPerDay(Integer.parseInt(freeStr));

        System.out.print("New extra km rate (Enter to skip): ");
        String extraStr = sc.nextLine().trim();
        if (!extraStr.isEmpty()) v.setExtraKmRate(Double.parseDouble(extraStr));

        System.out.print("New tax rate % (Enter to skip): ");
        String taxStr = sc.nextLine().trim();
        if (!taxStr.isEmpty()) v.setTaxRate(Double.parseDouble(taxStr) / 100.0);

        System.out.println("✅ Vehicle updated successfully!");
    }

    private void removeVehicle(Scanner sc) {
        System.out.print("Enter Vehicle ID to remove: ");
        String id = sc.nextLine().trim();
        SID_Vehicle v = inventory.get(id);
        if (v == null) {
            System.out.println("❌ Vehicle not found!");
            return;
        }
        inventory.remove(id);
        System.out.println("✅ Vehicle removed: " + v.getModel());
    }

    // ================= BOOKING MANAGEMENT =================

    private void addBooking(Scanner sc) {
        System.out.print("Customer ID: "); String cid = sc.nextLine().trim();
        System.out.print("Name: "); String name = sc.nextLine().trim();
        System.out.print("NIC/Passport: "); String nic = sc.nextLine().trim();
        System.out.print("Email: "); String email = sc.nextLine().trim();
        System.out.print("Phone: "); String phone = sc.nextLine().trim();
        SID_Customer c = new SID_Customer(cid, name, nic, email, phone);

        System.out.print("Vehicle ID: "); String vid = sc.nextLine().trim();
        System.out.print("Start Date (YYYY-MM-DD): "); LocalDate start = LocalDate.parse(sc.nextLine().trim());
        System.out.print("End Date (YYYY-MM-DD): "); LocalDate end = LocalDate.parse(sc.nextLine().trim());
        System.out.print("Planned Km: "); int km = Integer.parseInt(sc.nextLine().trim());

        SID_Booking b = bookingService.createBooking(c, vid, start, end, km);
        System.out.println("Booked: " + b);
        System.out.println("NOTE: A refundable deposit of LKR 5,000 is recorded at booking.");
    }

    private void searchBookings(Scanner sc) {
        System.out.print("Search by name or booking id: ");
        String q = sc.nextLine().trim();
        List<SID_Booking> res = bookingService.searchByNameOrId(q);
        res.forEach(b -> System.out.println(b.toString()));
        if (res.isEmpty()) System.out.println("No results found.");
    }

    private void listBookingsByDate(Scanner sc) {
        System.out.print("Date (YYYY-MM-DD): ");
        LocalDate date = LocalDate.parse(sc.nextLine().trim());
        List<SID_Booking> res = bookingService.listByDate(date);
        res.forEach(b -> System.out.println(b.toString()));
        if (res.isEmpty()) System.out.println("No bookings on this date.");
    }

    private void returnAndInvoice(Scanner sc) {
        System.out.print("Booking ID: ");
        String id = sc.nextLine().trim();
        SID_Booking b = bookingService.get(id);
        if (b == null) {
            System.out.println("Booking not found!");
            return;
        }

        System.out.print("Actual Km driven: ");
        int actual = Integer.parseInt(sc.nextLine().trim());
        b.setActualKm(actual);
        b.setStatus(SID_BookingStatus.COMPLETED);
        b.getVehicle().release();

        int days = b.getTotalDays();
        SID_PriceBreakdown pb = pricingService.quote(b.getVehicle(), days, actual);
        SID_Invoice inv = new SID_Invoice(b, pb);
        System.out.println(inv.renderText());
    }

    private void toggleAvailability(Scanner sc) {
        System.out.print("Vehicle ID: ");
        String vid = sc.nextLine().trim();
        SID_Vehicle v = inventory.get(vid);
        if (v == null) {
            System.out.println("Vehicle not found!");
            return;
        }

        if (v.getAvailability() == SID_Availability.UNDER_MAINTENANCE) {
            v.setAvailability(SID_Availability.AVAILABLE);
        } else if (v.getAvailability() == SID_Availability.AVAILABLE) {
            v.setAvailability(SID_Availability.UNDER_MAINTENANCE);
        } else if (v.getAvailability() == SID_Availability.RESERVED) {
            System.out.println("Vehicle is reserved by a booking.");
            return;
        }

        System.out.println("New status: " + v.getAvailability());
    }
}
