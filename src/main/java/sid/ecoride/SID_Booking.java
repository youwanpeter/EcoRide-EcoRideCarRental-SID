package sid.ecoride;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class SID_Booking {
    private final String bookingId;
    private final SID_Customer customer;
    private final SID_Vehicle vehicle;
    private final LocalDate startDate;
    private final LocalDate endDate;
    private final int plannedKm;
    private int actualKm;
    private final double deposit = 5000.0;
    private final LocalDateTime createdAt;
    private SID_BookingStatus status;

    public SID_Booking(String bookingId, SID_Customer customer, SID_Vehicle vehicle,
                       LocalDate startDate, LocalDate endDate, int plannedKm) {
        this.bookingId = bookingId;
        this.customer = customer;
        this.vehicle = vehicle;
        this.startDate = startDate;
        this.endDate = endDate;
        this.plannedKm = plannedKm;
        this.actualKm = 0;
        this.createdAt = LocalDateTime.now();
        this.status = SID_BookingStatus.BOOKED;
    }

    public String getBookingId() { return bookingId; }
    public SID_Customer getCustomer() { return customer; }
    public SID_Vehicle getVehicle() { return vehicle; }
    public LocalDate getStartDate() { return startDate; }
    public LocalDate getEndDate() { return endDate; }
    public int getPlannedKm() { return plannedKm; }
    public int getActualKm() { return actualKm; }
    public void setActualKm(int actualKm) { this.actualKm = actualKm; }
    public double getDeposit() { return deposit; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public SID_BookingStatus getStatus() { return status; }
    public void setStatus(SID_BookingStatus status) { this.status = status; }

    public int getTotalDays() {
        // inclusive days: start..end
        return (int) (java.time.temporal.ChronoUnit.DAYS.between(startDate, endDate) + 1);
    }

    @Override
    public String toString() {
        return "Booking %s | %s | Car:%s | %s to %s | %d days | status=%s"
                .formatted(bookingId, customer.getName(), vehicle.getCarId(), startDate, endDate, getTotalDays(), status);
    }
}
