package com.example.tp;

public class LambdaIntro {

	public static void main(String[] args) {
		System.out.println("Bienvenue dans le TP sur les expressions lambda!");

		Calculateur additionClassique = new Calculateur() {
			@Override
			public int calculer(int a, int b) {
				return a + b;
			}
		};

		Calculateur additionLambda = (a, b) -> a + b;

		System.out.println("Addition classique : " + additionClassique.calculer(5, 3));
		System.out.println("Addition lambda : " + additionLambda.calculer(5, 3));
	}
}
