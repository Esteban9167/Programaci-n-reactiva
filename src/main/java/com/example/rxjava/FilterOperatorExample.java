package com.example.rxjava;

import io.reactivex.Observable;

/**
 * filter: emite solo los elementos que cumplen una condición.
 */
public class FilterOperatorExample {

    public static void main(String[] args) {
        Observable.just(1, 2, 3, 4, 5)
                .filter(item -> item % 2 == 0)
                .subscribe(System.out::println);
    }
}
