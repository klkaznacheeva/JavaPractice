import java.util.function.Predicate;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.Random;
import java.util.Arrays;
public class Main {
    public static void main(String[] args) {
        System.out.println("---Задание 1.1 Лямбда выражение для интерфейса Printable---");
        Printable printable = () -> System.out.println("Лямбда-выражение работает!");
        printable.print();

        System.out.println("---Задание 1.2 Проверка пустой строки---");

        Predicate<String> validString =
                ((Predicate<String>) str -> str != null)
                        .and(str -> !str.isEmpty());
        String s1 = null;
        String s2 = "";
        String s3 = "Java";

        System.out.println("s1 → " + validString.test(s1));
        System.out.println("s2 → " + validString.test(s2));
        System.out.println("s3 → " + validString.test(s3));

        System.out.println("---Задание 1.3 Проверка строки---");

        System.out.println("Проверка NOT_NULL_AND_NOT_EMPTY:");
        System.out.println("  'Java' → " + PredicateExamples.NOT_NULL_AND_NOT_EMPTY.test("Java"));
        System.out.println("  '' → " + PredicateExamples.NOT_NULL_AND_NOT_EMPTY.test(""));
        System.out.println("  null → " + PredicateExamples.NOT_NULL_AND_NOT_EMPTY.test(null));

        System.out.println("\nПроверка STARTS_J_OR_N_ENDS_A:");
        System.out.println("  'JAVA' → " + PredicateExamples.STARTS_J_OR_N_ENDS_A.test("JAVA"));
        System.out.println("  'NOVA' → " + PredicateExamples.STARTS_J_OR_N_ENDS_A.test("NOVA"));
        System.out.println("  'MIKA' → " + PredicateExamples.STARTS_J_OR_N_ENDS_A.test("MIKA"));

        System.out.println("---Задание 1.4 Лямбда выражение для HeavyBox---");

        HeavyBox heavyBox = new HeavyBox(25);
        Consumer<HeavyBox> ship = b ->
                System.out.println("Отгрузили ящик с весом " + b.getWeight());

        Consumer<HeavyBox> send = b ->
                System.out.println("Отправляем ящик с весом " + b.getWeight());

        Consumer<HeavyBox> process = ship.andThen(send);
        process.accept(heavyBox);

        System.out.println("---Задание 1.5 Лямбда для Function---");
        Function<Integer, String> checkNumber = n -> {
            if (n > 0) return "Положительное число";
            else if (n < 0) return "Отрицательное число";
            else return "Ноль";
        };

        System.out.println(checkNumber.apply(10));
        System.out.println(checkNumber.apply(-7));
        System.out.println(checkNumber.apply(0));

        System.out.println("---Задание 1.6 Лямбда для Supplier---");

        Supplier<Integer> randomSupplier = () -> new Random().nextInt(11);
        for (int i = 0; i < 5; i++) {
            System.out.println("Случайное число: " + randomSupplier.get());
        }

        System.out.println("---Задание 2.1 Кастомная аннотация @DeprecatedEx---");
        System.out.println("--- Проверка аннотации @DeprecatedEx ---");
        DeprecatedExInspector.inspect(OldService.class);

        System.out.println("---Задание 2.2 Кастомная сериализация в JSON с аннотацией @JsonField ---");
        Person p = new Person(
                "Иван",
                17,
                true,
                Arrays.asList("java", "oop", "school"),
                "debug-only"
        );

        String json = JsonSerializer.toJson(p);
        System.out.println(json);
    }
}