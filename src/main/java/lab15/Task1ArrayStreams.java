package lab15;

import java.util.Arrays;
import java.util.IntSummaryStatistics;
import java.util.OptionalInt;
import java.util.concurrent.ThreadLocalRandom;

public class Task1ArrayStreams {

    public static void main(String[] args) {
        int[] numbers = ThreadLocalRandom.current()
                .ints(10, 1, 101) // upper bound is exclusive, so 101 includes 100
                .toArray();

        System.out.print("Array elements: ");
        Arrays.stream(numbers).forEach(n -> System.out.print(n + " "));
        System.out.println();

        OptionalInt max = Arrays.stream(numbers).max();
        OptionalInt min = Arrays.stream(numbers).min();

        System.out.println("Largest element: " + max.orElseThrow());
        System.out.println("Smallest element: " + min.orElseThrow());

        IntSummaryStatistics stats = Arrays.stream(numbers).summaryStatistics();
        System.out.println("Stats -> Min: " + stats.getMin() + ", Max: " + stats.getMax());
    }
}
