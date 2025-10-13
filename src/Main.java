import java.time.Year;
import java.util.*;
import java.util.stream.Collectors;

public class Main {
    private static final Scanner sc = new Scanner(System.in);
    public static void main(String[] args) {
        System.out.println("2.1 Массивы");
        int[] carYears = new int[50];
        Random random = new Random();

        for (int i = 0; i < carYears.length; i++) {
            carYears[i] = 2000 + random.nextInt(26);
        }
        System.out.println("Все года: " + Arrays.toString(carYears));

        System.out.println("\nМашины после 2015 года:");
        for (int year : carYears) {
            if (year > 2015) {
                System.out.print(year + " ");
            }
        }

        int currentYear = Year.now().getValue();
        double totalAge = 0;
        for (int year : carYears) {
            totalAge += (currentYear - year);
        }
        double averageAge = totalAge / carYears.length;

        System.out.printf("\n\nСредний возраст авто: %.2f лет%n", averageAge);


        System.out.println("2.2 Коллекции");

        List<String> carModels = new ArrayList<>(Arrays.asList(
                "Toyota Camry", "BMW X5", "Tesla", "Honda Civic",
                "Toyota Camry", "Audi A4", "Tesla", "BMW X5",
                "Mercedes C-Class", "Ford Focus", "Honda Civic"
        ));

        System.out.println("Исходный список с дубликатами: " + carModels);

        Set<String> uniqueModels = new HashSet<>(carModels);
        List<String> withoutDuplicates = new ArrayList<>(uniqueModels);

        for (int i = 0; i < withoutDuplicates.size(); i++) {
            if (withoutDuplicates.get(i).contains("Tesla")) {
                withoutDuplicates.set(i, "ELECTRO_CAR");
            }
        }
        withoutDuplicates.sort(Collections.reverseOrder());

        System.out.println("\nПосле удаления дубликатов, замены Tesla и обратной сортировки:");
        System.out.println(withoutDuplicates);

        Set<String> finalCarSet = new TreeSet<>(Collections.reverseOrder());
        finalCarSet.addAll(withoutDuplicates);

        System.out.println("\nФинальный Set :");
        System.out.println(finalCarSet);

        System.out.println("2.3 Equals/hashCode");

        Set<Car> carSet = new HashSet<>();

        Car car1 = new Car("VIN001", "Camry", "Toyota", 2020, 50000, 25000, CarType.SEDAN);
        Car car2 = new Car("VIN002", "X5", "BMW", 2022, 30000, 45000, CarType.SUV);
        Car car3 = new Car("VIN003", "Civic", "Honda", 2019, 60000, 20000, CarType.SEDAN);
        Car car4 = new Car("VIN001", "Corolla", "Toyota", 2018, 80000, 15000, CarType.SEDAN);
        Car car5 = new Car("VIN004", "Model S", "Tesla", 2023, 10000, 60000, CarType.ELECTRIC);

        System.out.println("Добавляем машины в HashSet:");
        System.out.println("car1 добавлен: " + carSet.add(car1));
        System.out.println("car2 добавлен: " + carSet.add(car2));
        System.out.println("car3 добавлен: " + carSet.add(car3));
        System.out.println("car4 (дубликат VIN001) добавлен: " + carSet.add(car4));
        System.out.println("car5 добавлен: " + carSet.add(car5));

        System.out.println("\nМашины в HashSet (дубликаты не добавлены):");
        for (Car car : carSet) {
            System.out.println(car);
        }

        List<Car> carList = new ArrayList<>(carSet);
        Collections.sort(carList);

        System.out.println("\nОтсортированные машины по году выпуска (от новых к старым):");
        for (Car car : carList) {
            System.out.println(car);
        }


        System.out.println("2.4 Stream API");
        List<Car> cars = Arrays.asList(
                new Car("VIN101", "Camry", "Toyota", 2020, 45000, 25000, CarType.SEDAN),
                new Car("VIN102", "X5", "BMW", 2022, 35000, 65000, CarType.SUV),
                new Car("VIN103", "Civic", "Honda", 2019, 28000, 22000, CarType.SEDAN),
                new Car("VIN104", "Corolla", "Toyota", 2021, 55000, 20000, CarType.SEDAN),
                new Car("VIN105", "Model S", "Tesla", 2023, 15000, 80000, CarType.ELECTRIC),
                new Car("VIN106", "A4", "Audi", 2020, 48000, 35000, CarType.SEDAN),
                new Car("VIN107", "C-Class", "Mercedes", 2022, 22000, 45000, CarType.SEDAN),
                new Car("VIN108", "RAV4", "Toyota", 2021, 32000, 28000, CarType.SUV),
                new Car("VIN109", "Model 3", "Tesla", 2023, 8000, 55000, CarType.ELECTRIC),
                new Car("VIN110", "3 Series", "BMW", 2020, 51000, 38000, CarType.SEDAN)
        );

        System.out.println("\n1. Машины с пробегом меньше 50.000 км:");
        List<Car> lowMileageCars = cars.stream()
                .filter(car -> car.getMileage() < 50000)
                .collect(Collectors.toList());
        lowMileageCars.forEach(System.out::println);

        System.out.println("\n2. Машины отсортированные по цене (по убыванию):");
        List<Car> sortedByPriceDesc = cars.stream()
                .sorted(Comparator.comparing(Car::getPrice).reversed())
                .collect(Collectors.toList());
        sortedByPriceDesc.forEach(System.out::println);

        System.out.println("\n Топ-3 самых дорогих машин:");
        cars.stream()
                .sorted(Comparator.comparing(Car::getPrice).reversed())
                .limit(3)
                .forEach(System.out::println);

        System.out.println("\n4. Статистика пробега:");
        double averageMileage = cars.stream()
                .mapToInt(Car::getMileage)
                .average()
                .orElse(0.0);
        System.out.printf("Средний пробег: %.2f км%n", averageMileage);

        System.out.println("\n5. Машины сгруппированные по производителю:");
        Map<String, List<Car>> groupedByManufacturer = cars.stream()
                .collect(Collectors.groupingBy(Car::getManufacturer));
        groupedByManufacturer.forEach((manufacturer, listCar) -> {
            System.out.println(manufacturer + ":");
            listCar.forEach(car -> System.out.println("  " + car));
        });

        System.out.println("Доп. задание");
        CarDealership dealer = new CarDealership();
        while (true) {
            printMenu();
            String choice = sc.nextLine().trim();

            switch (choice) {
                case "1" -> addCarMenu(dealer);
                case "2" -> findByManufacturerMenu(dealer);
                case "3" -> avgPriceByTypeMenu(dealer);
                case "4" -> sortedByYearMenu(dealer);
                case "5" -> statsMenu(dealer);
                case "6" -> printAll(dealer);
                case "0" -> {
                    System.out.println("Выход. Пока!");
                    return;
                }
                default -> System.out.println("Некорректный пункт меню.");
            }
            System.out.println();
        }
    }

    private static void printMenu() {
        System.out.println("""
                МЕНЮ АВТОЦЕНТРА
                1) Добавить машину (проверка дубликатов по VIN)
                2) Найти машины по производителю (Stream)
                3) Средняя цена по типу (SUV, ELECTRIC и др.)
                4) Отсортировать по году (новые -> старые)
                5) Статистика:
                   - Количество машин каждого типа
                   - Самая старая и самая новая машина
                6) Показать всё в наличии
                0) Выход
                Выберите пункт:""");
    }

    private static void addCarMenu(CarDealership dealer) {
        try {
            System.out.print("VIN: ");
            String vin = sc.nextLine().trim();

            System.out.print("Модель: ");
            String model = sc.nextLine().trim();

            System.out.print("Производитель: ");
            String manufacturer = sc.nextLine().trim();

            System.out.print("Год выпуска: ");
            int year = Integer.parseInt(sc.nextLine().trim());

            System.out.print("Пробег (км): ");
            int mileage = Integer.parseInt(sc.nextLine().trim());

            System.out.print("Цена: ");
            double price = Double.parseDouble(sc.nextLine().trim());

            System.out.print("Тип (варианты: " + Arrays.toString(CarType.values()) + "): ");
            CarType type = CarType.valueOf(sc.nextLine().trim().toUpperCase());

            Car car = new Car(vin, model, manufacturer, year, mileage, price, type);
            boolean added = dealer.addCar(car);
            System.out.println(added ? "Машина добавлена." : " Машина с таким VIN уже существует.");
        } catch (Exception e) {
            System.out.println("Ошибка ввода. Проверьте данные и повторите.");
        }
    }

    private static void findByManufacturerMenu(CarDealership dealer) {
        System.out.print("Производитель: ");
        String manufacturer = sc.nextLine();
        List<Car> list = dealer.findByManufacturer(manufacturer);
        if (list.isEmpty()) {
            System.out.println("Ничего не найдено.");
        } else {
            list.forEach(System.out::println);
        }
    }

    private static void avgPriceByTypeMenu(CarDealership dealer) {
        try {
            System.out.print("Тип (варианты: " + Arrays.toString(CarType.values()) + "): ");
            CarType type = CarType.valueOf(sc.nextLine().trim().toUpperCase());
            var avg = dealer.averagePriceByType(type);
            if (avg.isPresent()) {
                System.out.printf("Средняя цена для %s: %.2f%n", type, avg.getAsDouble());
            } else {
                System.out.println("Нет машин данного типа.");
            }
        } catch (Exception e) {
            System.out.println("Некорректный тип.");
        }
    }

    private static void sortedByYearMenu(CarDealership dealer) {
        dealer.sortedByYearDesc().forEach(System.out::println);
    }
    private static void statsMenu(CarDealership dealer) {
        System.out.println("— Количество машин каждого типа:");
        dealer.countByType().forEach((t, cnt) -> System.out.println(t + " : " + cnt));

        System.out.println("— Самая старая машина:");
        dealer.oldestCar().ifPresentOrElse(
                System.out::println,
                () -> System.out.println("Нет данных.")
        );

        System.out.println("— Самая новая машина:");
        dealer.newestCar().ifPresentOrElse(
                System.out::println,
                () -> System.out.println("Нет данных.")
        );
    }
    private static void printAll(CarDealership dealer) {
        var all = dealer.getAll();
        if (all.isEmpty()) System.out.println("Склад пуст.");
        else all.forEach(System.out::println);
    }
}
