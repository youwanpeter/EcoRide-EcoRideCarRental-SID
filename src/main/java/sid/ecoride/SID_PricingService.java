package sid.ecoride;

public class SID_PricingService {
    public SID_PriceBreakdown quote(SID_Vehicle v, int days, int actualKm) {
        days = Math.max(1, days);
        double base = v.getDailyRate() * days;
        int free = v.getFreeKmPerDay() * days;
        int extraKm = Math.max(0, actualKm - free);
        double extra = extraKm * v.getExtraKmRate();
        double discount = (days >= 7) ? 0.10 * base : 0.0;
        double preTax = base + extra - discount;
        double tax = preTax * v.getTaxRate();
        double subtotal = preTax + tax;
        double deposit = 5000.0;
        double finalPayable = Math.max(0, subtotal - deposit);
        return new SID_PriceBreakdown(base, free, extraKm, extra, discount, tax, subtotal, deposit, finalPayable);
    }
}
