package com.example.reactor;

import reactor.core.publisher.Flux;

/**
 * Demostración encadenada de map, filter, flatMap, merge y zip con Flux.
 */
public class ReactorOperatorsDemo {

    public static void main(String[] args) {
        System.out.println("--- map ---");
        runMap();

        System.out.println("\n--- filter ---");
        runFilter();

        System.out.println("\n--- flatMap ---");
        runFlatMap();

        System.out.println("\n--- merge ---");
        runMerge();

        System.out.println("\n--- zip ---");
        runZip();
    }

    private static void runMap() {
        Flux.just(1, 2, 3, 4, 5)
                .map(n -> n * 2)
                .subscribe(System.out::println);
    }

    private static void runFilter() {
        Flux.just(1, 2, 3, 4, 5)
                .filter(n -> n % 2 == 0)
                .subscribe(System.out::println);
    }

    private static void runFlatMap() {
        Flux.just(1, 2, 3)
                .flatMap(n -> Flux.just(n * 10, n * 20))
                .subscribe(System.out::println);
    }

    private static void runMerge() {
        Flux<Integer> odds = Flux.just(1, 3, 5);
        Flux<Integer> evens = Flux.just(2, 4, 6);
        Flux.merge(odds, evens).subscribe(System.out::println);
    }

    private static void runZip() {
        Flux<Integer> numbers = Flux.just(1, 2, 3);
        Flux<String> letters = Flux.just("A", "B", "C");
        Flux.zip(numbers, letters, (n, l) -> n + l)
                .subscribe(System.out::println);
    }
}
