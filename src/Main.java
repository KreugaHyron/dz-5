import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.function.*;
import java.util.stream.*;
public class Main {
    public static void main(String[] args) {
        System.out.println("=== Task 1: Date lambdas ===");
        task1();

        System.out.println("\n=== Task 2: Array-sum lambdas ===");
        task2();

        System.out.println("\n=== Task 3: Cars ===");
        task3();

        System.out.println("\n=== Task 4: TVs ===");
        task4();
    }
    static void task1() {
        IntPredicate isLeap = year -> java.time.Year.isLeap(year);
        System.out.println("2000 is leap: " + isLeap.test(2000));
        System.out.println("1900 is leap: " + isLeap.test(1900));
        System.out.println("2024 is leap: " + isLeap.test(2024));

        BiFunction<LocalDate, LocalDate, Long> daysBetween = (d1, d2) -> ChronoUnit.DAYS.between(d1, d2);
        LocalDate d1 = LocalDate.of(1969, 7, 20);
        LocalDate d2 = LocalDate.of(2026, 2, 7);
        System.out.println("Days between " + d1 + " and " + d2 + " = " + daysBetween.apply(d1, d2));

        BiFunction<LocalDate, LocalDate, Long> fullWeeksBetween = (a, b) -> Math.abs(ChronoUnit.DAYS.between(a, b)) / 7;
        System.out.println("Full weeks between " + d1 + " and " + d2 + " = " + fullWeeksBetween.apply(d1, d2));

        Function<LocalDate, String> dayOfWeek = date -> date.getDayOfWeek().toString();
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("d MMMM uuuu");
        System.out.println(fmt.format(d1) + " -> " + dayOfWeek.apply(d1));

        LocalDate moon = LocalDate.of(1969, 7, 20);
        System.out.println("20 July 1969 is " + dayOfWeek.apply(moon));
    }

    static void task2() {
        int[] arr = { -5, -1, 0, 1, 2, 7, 8, 10, 15, 20 };

        IntPredicate greaterThan10 = x -> x > 10;
        System.out.println("Sum >10: " + sumIf(arr, greaterThan10));

        int A = 0, B = 10;
        IntPredicate notInRange = x -> x < A || x > B;
        System.out.println("Sum not in [" + A + "," + B + "] : " + sumIf(arr, notInRange));

        IntPredicate isPositive = x -> x > 0;
        System.out.println("Sum positive: " + sumIf(arr, isPositive));

        IntPredicate isNegative = x -> x < 0;
        System.out.println("Sum negative: " + sumIf(arr, isNegative));

        IntUnaryOperator square = x -> x * x;
        int transformedSum = sumTransformed(arr, x -> true, square); // transform all elements and sum
        System.out.println("Sum of squares: " + transformedSum);

        int transformedPositiveSum = sumTransformed(arr, isPositive, square);
        System.out.println("Sum of squares of positives: " + transformedPositiveSum);
    }

    static int sumIf(int[] arr, IntPredicate predicate) {
        int sum = 0;
        for (int v : arr) if (predicate.test(v)) sum += v;
        return sum;
    }

    static int sumTransformed(int[] arr, IntPredicate predicate, IntUnaryOperator transformer) {
        int sum = 0;
        for (int v : arr) if (predicate.test(v)) sum += transformer.applyAsInt(v);
        return sum;
    }

    static void task3() {
        List<Car> cars = Arrays.asList(
            new Car("Toyota Corolla", 2010, 8000.0, "red", 1.6, "Ivan Ivanov", "Kyiv, Shevchenko 1", "AB1234"),
            new Car("BMW X5", 2018, 45000.0, "black", 3.0, "Petro Petrenko", "Lviv, Svobody 10", "XJ1789"),
            new Car("Lada Vesta", 2016, 9000.0, "white", 1.8, "Oksana Shevchenko", "Kyiv, Khreshchatyk 5", "KZ1781"),
            new Car("Mercedes C", 2020, 55000.0, "blue", 2.0, "Sergey Bond", "Odesa, Primorska 2", "MH5551"),
            new Car("Hyundai Sonata", 2012, 12000.0, "red", 2.0, "Anna Frank", "Lviv, Ivan Franko 3", "LF0017")
        );

        System.out.println("All cars:");
        cars.forEach(System.out::println);

        String color = "red";
        System.out.println("\nCars with color '" + color + "':");
        cars.stream().filter(c -> c.color.equalsIgnoreCase(color)).forEach(System.out::println);

        double vol = 2.0;
        System.out.println("\nCars with engine volume " + vol + ":");
        cars.stream().filter(c -> Double.compare(c.engineVolume, vol) == 0).forEach(System.out::println);

        double priceThreshold = 10000.0;
        System.out.println("\nCars more expensive than " + priceThreshold + ":");
        cars.stream().filter(c -> c.price > priceThreshold).forEach(System.out::println);

        int fromYear = 2010, toYear = 2018;
        System.out.println("\nCars with year in range [" + fromYear + "," + toYear + "]:");
        cars.stream().filter(c -> c.year >= fromYear && c.year <= toYear).forEach(System.out::println);

        Set<Character> digits = new HashSet<>(Arrays.asList('1','7','8'));
        System.out.println("\nCars whose number contains any of {1,7,8}:");
        cars.stream().filter(c -> containsAnyDigit(c.number, digits)).forEach(System.out::println);

        String city = "Lviv";
        System.out.println("\nCars with owners living in '" + city + "':");
        cars.stream().filter(c -> c.ownerAddress.toLowerCase().contains(city.toLowerCase())).forEach(System.out::println);
    }
    static boolean containsAnyDigit(String str, Set<Character> digits) {
        for (char ch : str.toCharArray()) if (digits.contains(ch)) return true;
        return false;
    }
    static class Car {
        String name;
        int year;
        double price;
        String color;
        double engineVolume;
        String ownerName;
        String ownerAddress;
        String number;
        Car(String name, int year, double price, String color, double engineVolume, String ownerName, String ownerAddress, String number) {
            this.name = name;
            this.year = year;
            this.price = price;
            this.color = color;
            this.engineVolume = engineVolume;
            this.ownerName = ownerName;
            this.ownerAddress = ownerAddress;
            this.number = number;
        }
        @Override
        public String toString() {
            return String.format("%s (%d) price=%.2f color=%s engine=%.1f owner=%s addr=%s number=%s",
                name, year, price, color, engineVolume, ownerName, ownerAddress, number);
        }
    }
    static void task4() {
        List<TV> tvs = Arrays.asList(
            new TV("Model1", 2026, 500.0, 43.0, "LG"),
            new TV("Model2", 2024, 700.0, 55.0, "Samsung"),
            new TV("Model3", 2026, 1200.0, 65.0, "Sony"),
            new TV("Model4", 2023, 300.0, 32.0, "Philips"),
            new TV("Model5", 2026, 1500.0, 75.0, "Samsung"),
            new TV("Model6", 2026, 800.0, 55.0, "LG"),
            new TV("Model7", 2025, 450.0, 43.0, "Hisense"),
            new TV("Model8", 2026, 1600.0, 75.0, "Sony")
        );
        double userAcceptablePrice = 600.0;
        System.out.println("First TV with acceptable price <= " + userAcceptablePrice + ":");
        tvs.stream().filter(t -> t.price <= userAcceptablePrice).findFirst().ifPresentOrElse(
            System.out::println,
            () -> System.out.println("No TV found")
        );
        double diag = 55.0;
        System.out.println("\nTVs with diagonal " + diag + ":");
        tvs.stream().filter(t -> Double.compare(t.diagonal, diag) == 0).forEach(System.out::println);

        String manufacturer = "Samsung";
        System.out.println("\nTVs by manufacturer '" + manufacturer + "':");
        tvs.stream().filter(t -> t.manufacturer.equalsIgnoreCase(manufacturer)).forEach(System.out::println);

        int currentYear = LocalDate.now().getYear();
        System.out.println("\n5 most expensive TVs of current year (" + currentYear + "):");
        tvs.stream().filter(t -> t.year == currentYear)
            .sorted(Comparator.comparingDouble((TV t) -> t.price).reversed())
            .limit(5).forEach(System.out::println);

        double priceThreshold = 700.0;
        System.out.println("\nTVs more expensive than " + priceThreshold + ":");
        tvs.stream().filter(t -> t.price > priceThreshold).forEach(System.out::println);

        System.out.println("\nAll TVs sorted by price ascending:");
        tvs.stream().sorted(Comparator.comparingDouble(t -> t.price)).forEach(System.out::println);

        String knownModel = "ModelF";
        String knownManufacturer = "LG";
        System.out.println("\nFirst 2 cheapest TVs of diagonal " + diag + " with model '" + knownModel + "' and manufacturer '" + knownManufacturer + "':");
        tvs.stream()
            .filter(t -> Double.compare(t.diagonal, diag) == 0 && t.model.equalsIgnoreCase(knownModel) && t.manufacturer.equalsIgnoreCase(knownManufacturer))
            .sorted(Comparator.comparingDouble(t -> t.price))
            .limit(2)
            .forEach(System.out::println);

        OptionalDouble maxDiagOpt = tvs.stream().mapToDouble(t -> t.diagonal).max();
        if (maxDiagOpt.isPresent()) {
            double maxDiag = maxDiagOpt.getAsDouble();
            List<TV> largestDiagTVs = tvs.stream().filter(t -> Double.compare(t.diagonal, maxDiag) == 0).collect(Collectors.toList());
            double avg = largestDiagTVs.stream().mapToDouble(t -> t.price).average().orElse(0);
            System.out.println("\nLargest diagonal = " + maxDiag + ", average price among them = " + avg);
            largestDiagTVs.stream()
                .sorted(Comparator.comparingDouble(t -> Math.abs(t.price - avg)))
                .limit(3)
                .forEach(System.out::println);
        }
    }
    static class TV {
        String model;
        int year;
        double price;
        double diagonal;
        String manufacturer;
        TV(String model, int year, double price, double diagonal, String manufacturer) {
            this.model = model;
            this.year = year;
            this.price = price;
            this.diagonal = diagonal;
            this.manufacturer = manufacturer;
        }
        @Override
        public String toString() {
            return String.format("%s (%d) price=%.2f diag=%.1f manufacturer=%s", model, year, price, diagonal, manufacturer);
        }
    }
}
