package com.example.rxjava;

import io.reactivex.Observable;

/**
 * map: transforma cada elemento emitido aplicando una función.
 */
public class MapOperatorExample {

    public static void main(String[] args) {
        Observable.just(1, 2, 3, 4, 5)
                .map(item -> item * 2)
                .subscribe(System.out::println);
    }
}
