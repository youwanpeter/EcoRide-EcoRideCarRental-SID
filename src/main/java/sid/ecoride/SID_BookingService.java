package sid.ecoride;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

public class SID_BookingService {
    private final Map<String, SID_Booking> bookings = new LinkedHashMap<>();
    private final SID_InventoryService inventory;

    public SID_BookingService(SID_InventoryService inventory) {
        this.inventory = inventory;
    }

    public SID_Booking createBooking(SID_Customer customer, String vehicleId, LocalDate start, LocalDate end, int plannedKm) {
        SID_Vehicle v = inventory.get(vehicleId);
        if (v == null) throw new IllegalArgumentException("Vehicle not found");
        if (!v.isAvailable()) throw new IllegalStateException("Vehicle not available");
        if (start.isBefore(LocalDate.now().plusDays(3))) throw new IllegalStateException("Booking must be at least 3 days in advance");
        String id = "B" + (bookings.size()+1);
        SID_Booking b = new SID_Booking(id, customer, v, start, end, plannedKm);
        bookings.put(id, b);
        v.reserve();
        return b;
    }

    public void cancel(String bookingId) {
        SID_Booking b = bookings.get(bookingId);
        if (b == null) throw new IllegalArgumentException("Booking not found");
        if (b.getCreatedAt().isBefore(LocalDateTime.now().minusDays(2))) {
            throw new IllegalStateException("Cannot cancel after 2 days from reservation");
        }
        b.setStatus(SID_BookingStatus.CANCELLED);
        b.getVehicle().release();
    }

    public List<SID_Booking> listByDate(LocalDate date) {
        return bookings.values().stream()
                .filter(b -> !date.isBefore(b.getStartDate()) && !date.isAfter(b.getEndDate()))
                .collect(Collectors.toList());
    }

    public List<SID_Booking> searchByNameOrId(String q) {
        String s = q.toLowerCase();
        return bookings.values().stream()
                .filter(b -> b.getBookingId().toLowerCase().contains(s) || b.getCustomer().getName().toLowerCase().contains(s))
                .collect(Collectors.toList());
    }

    public SID_Booking get(String id) { return bookings.get(id); }
}
