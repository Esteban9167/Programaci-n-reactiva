package com.example.rxjava;

import io.reactivex.Observable;

/**
 * flatMap: transforma cada elemento en un Observable y aplana la secuencia resultante.
 */
public class FlatMapOperatorExample {

    public static void main(String[] args) {
        Observable.just(1, 2, 3)
                .flatMap(item -> Observable.just(item * 10, item * 20))
                .subscribe(System.out::println);
    }
}
