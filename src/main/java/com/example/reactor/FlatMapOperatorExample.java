package com.example.reactor;

import reactor.core.publisher.Flux;

/**
 * flatMap: transforma cada elemento en un Publisher y aplana la secuencia resultante.
 */
public class FlatMapOperatorExample {

    public static void main(String[] args) {
        Flux.just(1, 2, 3)
                .flatMap(item -> Flux.just(item * 10, item * 20))
                .subscribe(System.out::println);
    }
}
