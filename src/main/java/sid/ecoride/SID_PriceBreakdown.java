package sid.ecoride;

public record SID_PriceBreakdown(
        double basePrice,
        int freeKmTotal,
        int extraKm,
        double extraKmCharge,
        double discount,
        double tax,
        double subtotal,
        double deposit,
        double finalPayable
) {}
