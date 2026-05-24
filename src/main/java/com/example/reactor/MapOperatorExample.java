package com.example.reactor;

import reactor.core.publisher.Flux;

/**
 * map: transforma cada elemento emitido aplicando una función.
 */
public class MapOperatorExample {

    public static void main(String[] args) {
        Flux.just(1, 2, 3, 4, 5)
                .map(item -> item * 2)
                .subscribe(System.out::println);
    }
}
