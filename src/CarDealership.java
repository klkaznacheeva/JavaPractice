import java.util.*;
import java.util.stream.Collectors;
public class CarDealership {
    private final List<Car> inventory = new ArrayList<>();

    public boolean addCar(Car car) {
        boolean exists = inventory.stream().anyMatch(c -> c.getVIN().equals(car.getVIN()));
        if (exists) return false;
        inventory.add(car);
        return true;
    }
    public List<Car> findByManufacturer(String manufacturer) {
        String m = manufacturer.trim().toLowerCase();
        return inventory.stream()
                .filter(c -> c.getManufacturer() != null && c.getManufacturer().toLowerCase().equals(m))
                .collect(Collectors.toList());
    }
    public OptionalDouble averagePriceByType(CarType type) {
        return inventory.stream()
                .filter(c -> c.getType() == type)
                .mapToDouble(Car::getPrice)
                .average();
    }
    public List<Car> sortedByYearDesc() {
        return inventory.stream()
                .sorted()
                .collect(Collectors.toList());
    }
    public Map<CarType, Long> countByType() {
        return inventory.stream()
                .collect(Collectors.groupingBy(Car::getType, Collectors.counting()));
    }
    public Optional<Car> oldestCar() {
        return inventory.stream().min(Comparator.comparingInt(Car::getYear));
    }
    public Optional<Car> newestCar() {
        return inventory.stream().max(Comparator.comparingInt(Car::getYear));
    }
    public List<Car> getAll() {
        return Collections.unmodifiableList(inventory);
    }
}
