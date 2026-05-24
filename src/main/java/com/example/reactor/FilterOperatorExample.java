package com.example.reactor;

import reactor.core.publisher.Flux;

/**
 * filter: emite solo los elementos que cumplen una condición.
 */
public class FilterOperatorExample {

    public static void main(String[] args) {
        Flux.just(1, 2, 3, 4, 5)
                .filter(item -> item % 2 == 0)
                .subscribe(System.out::println);
    }
}
