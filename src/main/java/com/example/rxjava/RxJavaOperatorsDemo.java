package com.example.rxjava;

import io.reactivex.Observable;

/**
 * Demostración encadenada de map, filter, flatMap, merge y zip en un solo flujo.
 */
public class RxJavaOperatorsDemo {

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
        Observable.just(1, 2, 3, 4, 5)
                .map(n -> n * 2)
                .subscribe(System.out::println);
    }

    private static void runFilter() {
        Observable.just(1, 2, 3, 4, 5)
                .filter(n -> n % 2 == 0)
                .subscribe(System.out::println);
    }

    private static void runFlatMap() {
        Observable.just(1, 2, 3)
                .flatMap(n -> Observable.just(n * 10, n * 20))
                .subscribe(System.out::println);
    }

    private static void runMerge() {
        Observable<Integer> odds = Observable.just(1, 3, 5);
        Observable<Integer> evens = Observable.just(2, 4, 6);
        Observable.merge(odds, evens).subscribe(System.out::println);
    }

    private static void runZip() {
        Observable<Integer> numbers = Observable.just(1, 2, 3);
        Observable<String> letters = Observable.just("A", "B", "C");
        Observable.zip(numbers, letters, (n, l) -> n + l)
                .subscribe(System.out::println);
    }
}
