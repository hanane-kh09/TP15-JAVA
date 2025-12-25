package com.example.tp;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class ComparateurCompose {
    public static void main(String[] args) {
        List<Parson> parsons = Arrays.asList(
            new Parson("Jean", "Dupont", 30),
            new Parson("Marie", "Martin", 25),
            new Parson("Pierre", "Dupont", 40),
            new Parson("Sophie", "Martin", 35),
            new Parson("Paul", "Dupont", 20)
        );
        
        Comparator<Parson> comparateur = Comparator
            .comparing(Parson::getNom)
            .thenComparing(Parson::getPrenom)
            .thenComparingInt(Parson::getAge);
        
        System.out.println("Liste triée:");
        parsons.stream()
            .sorted(comparateur)
            .forEach(System.out::println);
        
        Comparator<Parson> comparateurVariante = Comparator
            .comparing(Parson::getNom)
            .thenComparing(Parson::getAge, Comparator.reverseOrder());
        
        System.out.println("\nListe triée (variante):");
        parsons.stream()
            .sorted(comparateurVariante)
            .forEach(System.out::println);
    }
}