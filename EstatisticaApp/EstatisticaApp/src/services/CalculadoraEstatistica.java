package services;

import java.util.*;

public class CalculadoraEstatistica {

    public static double media(List<Double> dados) {
        return dados.stream().mapToDouble(Double::doubleValue).average().orElse(0.0);
    }

    public static double mediana(List<Double> dados) {
        Collections.sort(dados);
        int n = dados.size();
        if (n % 2 == 0)
            return (dados.get(n/2 - 1) + dados.get(n/2)) / 2.0;
        else
            return dados.get(n/2);
    }

    public static double moda(List<Double> dados) {
        Map<Double, Integer> freq = new HashMap<>();
        for (Double d : dados)
            freq.put(d, freq.getOrDefault(d, 0) + 1);

        return Collections.max(freq.entrySet(), Map.Entry.comparingByValue()).getKey();
    }

    public static double variancia(List<Double> dados) {
        double media = media(dados);
        return dados.stream()
                .mapToDouble(d -> Math.pow(d - media, 2))
                .average()
                .orElse(0.0);
    }

    public static double desvioPadrao(List<Double> dados) {
        return Math.sqrt(variancia(dados));
    }
}