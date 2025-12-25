package com.example.tp;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;

public class Memoizer {

	public static void main(String[] args) {
		final Function<Integer, Long>[] fibonacci = new Function[1];

		fibonacci[0] = n -> {
			if (n <= 1)
				return (long) n;
			System.out.println("Calcul de fibonacci(" + n + ")");
			return fibonacci[0].apply(n - 1) + fibonacci[0].apply(n - 2);
		};

		final Function<Integer, Long>[] fibMemo = new Function[1];

		fibMemo[0] = memoize(n -> {
			if (n <= 1)
				return (long) n;
			System.out.println("Calcul de fibonacci(" + n + ")");
			return fibMemo[0].apply(n - 1) + fibMemo[0].apply(n - 2);
		});

		System.out.println("Version non-memoized:");
		long start = System.currentTimeMillis();
		System.out.println("fibonacci(10) = " + fibonacci[0].apply(10));
		System.out.println("Temps: " + (System.currentTimeMillis() - start) + " ms");

		System.out.println("\nVersion memoized:");
		start = System.currentTimeMillis();
		System.out.println("fibonacci(10) = " + fibMemo[0].apply(10));
		System.out.println("Temps: " + (System.currentTimeMillis() - start) + " ms");

		System.out.println("\nDeuxième appel memoized:");
		start = System.currentTimeMillis();
		System.out.println("fibonacci(10) = " + fibMemo[0].apply(10));
		System.out.println("Temps: " + (System.currentTimeMillis() - start) + " ms");
	}

	public static <T, R> Function<T, R> memoize(Function<T, R> function) {
		Map<T, R> cache = new ConcurrentHashMap<>();
		return input -> cache.computeIfAbsent(input, function);
	}
}
