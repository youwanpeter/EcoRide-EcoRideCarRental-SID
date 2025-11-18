package sid.ecoride;

import java.time.LocalDateTime;
import java.util.concurrent.atomic.AtomicInteger;

public class SID_Invoice {
    private static final AtomicInteger SEQ = new AtomicInteger(1000);
    private final String invoiceNo;
    private final SID_Booking booking;
    private final SID_PriceBreakdown breakdown;
    private final LocalDateTime issuedAt;

    public SID_Invoice(SID_Booking booking, SID_PriceBreakdown breakdown) {
        this.invoiceNo = "INV-" + SEQ.getAndIncrement();
        this.booking = booking;
        this.breakdown = breakdown;
        this.issuedAt = LocalDateTime.now();
    }

    public String renderText() {
        var v = booking.getVehicle();
        StringBuilder sb = new StringBuilder();
        sb.append("===== EcoRide Invoice ").append(invoiceNo).append(" =====\n");
        sb.append("Issued: ").append(issuedAt).append("\n\n");
        sb.append("Customer: ").append(booking.getCustomer().getName()).append(" (").append(booking.getCustomer().getCustomerId()).append(")\n");
        sb.append("Booking: ").append(booking.getBookingId()).append("  ").append(booking.getStartDate()).append(" to ").append(booking.getEndDate())
                .append(" (").append(booking.getTotalDays()).append(" days)\n\n");
        sb.append("Car: ID ").append(v.getCarId()).append("  Model ").append(v.getModel()).append("  Category ").append(v.getCategory()).append("\n");
        sb.append("Daily Rate: LKR ").append(String.format("%.2f", v.getDailyRate())).append("\n\n");

        sb.append("Base Price: LKR ").append(String.format("%.2f", breakdown.basePrice())).append("\n");
        sb.append("Mileage Used: ").append(booking.getActualKm()).append(" km  | Free allowance: ").append(breakdown.freeKmTotal()).append(" km\n");
        sb.append("Extra Km: ").append(breakdown.extraKm()).append("  Charge: LKR ").append(String.format("%.2f", breakdown.extraKmCharge())).append("\n");
        sb.append("Discount: - LKR ").append(String.format("%.2f", breakdown.discount())).append("\n");
        sb.append("Tax: LKR ").append(String.format("%.2f", breakdown.tax())).append("\n");
        sb.append("Subtotal: LKR ").append(String.format("%.2f", breakdown.subtotal())).append("\n");
        sb.append("Deposit handled: - LKR ").append(String.format("%.2f", breakdown.deposit())).append("\n");
        sb.append("FINAL PAYABLE: LKR ").append(String.format("%.2f", breakdown.finalPayable())).append("\n");
        sb.append("===========================================\n");
        return sb.toString();
    }
}
