package sid.ecoride;

import java.util.*;
import java.util.stream.Collectors;

public class SID_InventoryService {
    private final Map<String, SID_Vehicle> vehicles = new LinkedHashMap<>();

    public void add(SID_Vehicle v) { vehicles.put(v.getCarId(), v); }
    public SID_Vehicle get(String id) { return vehicles.get(id); }
    public Collection<SID_Vehicle> list() { return vehicles.values(); }
    public void remove(String id) { vehicles.remove(id); }

    public List<SID_Vehicle> available() {
        return vehicles.values().stream().filter(SID_Vehicle::isAvailable).collect(Collectors.toList());
    }

    public List<SID_Vehicle> byCategory(SID_Category c) {
        return vehicles.values().stream().filter(v -> v.getCategory()==c).collect(Collectors.toList());
    }
}
