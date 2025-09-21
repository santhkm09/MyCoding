package problems.streamAPI;

import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class ParallelStreamExample {
    public static void main(String[] args) {
        List<Integer> numbers = IntStream.range(1, 1_000_000).boxed().collect(Collectors.toList());

        long sum = numbers.parallelStream()
                .mapToLong(Integer::longValue)
                .sum();

        System.out.println("Sum: " + sum);
    }
}
