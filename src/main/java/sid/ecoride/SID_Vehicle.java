package sid.ecoride;

public class SID_Vehicle {
    private final String carId;
    private String model;
    private SID_Category category;
    private double dailyRate;
    private int freeKmPerDay;
    private double extraKmRate;
    private double taxRate;
    private SID_Availability availability;

    public SID_Vehicle(String carId, String model, SID_Category category, double dailyRate,
                       int freeKmPerDay, double extraKmRate, double taxRate, SID_Availability availability) {
        this.carId = carId;
        this.model = model;
        this.category = category;
        this.dailyRate = dailyRate;
        this.freeKmPerDay = freeKmPerDay;
        this.extraKmRate = extraKmRate;
        this.taxRate = taxRate;
        this.availability = availability;
    }

    public String getCarId() { return carId; }
    public String getModel() { return model; }
    public SID_Category getCategory() { return category; }
    public double getDailyRate() { return dailyRate; }
    public int getFreeKmPerDay() { return freeKmPerDay; }
    public double getExtraKmRate() { return extraKmRate; }
    public double getTaxRate() { return taxRate; }
    public SID_Availability getAvailability() { return availability; }

    public void setModel(String model) { this.model = model; }
    public void setCategory(SID_Category category) { this.category = category; }
    public void setDailyRate(double dailyRate) { this.dailyRate = dailyRate; }
    public void setFreeKmPerDay(int freeKmPerDay) { this.freeKmPerDay = freeKmPerDay; }
    public void setExtraKmRate(double extraKmRate) { this.extraKmRate = extraKmRate; }
    public void setTaxRate(double taxRate) { this.taxRate = taxRate; }
    public void setAvailability(SID_Availability availability) { this.availability = availability; }

    public boolean isAvailable() { return availability == SID_Availability.AVAILABLE; }
    public void reserve() { this.availability = SID_Availability.RESERVED; }
    public void release() { this.availability = SID_Availability.AVAILABLE; }

    @Override
    public String toString() {
        return "%s | %s | %s | Rate LKR %.2f | Free %d km/day | Extra LKR %.2f/km | Tax %.0f%% | %s"
                .formatted(carId, model, category, dailyRate, freeKmPerDay, extraKmRate, taxRate*100, availability);
    }
}
