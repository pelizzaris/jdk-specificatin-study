package com.pelizzaris;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class EvolutionInference {
    public static void main(String[] args) {
        // JDK 5 e 6: Verbosidade extrema (Repetição desnecessária)
        // O tipo deve ser declarado na esquerda e na direita.
        Map<String, List<Integer>> mapaVelho = new HashMap<String, List<Integer>>();

        // JDK 7: Diamond Operator (Inferencia na instanciação)
        // O compilador infere <String, List<Integer>> no lado direito.
        Map<String, List<Integer>> mapaDiamond = new HashMap<>();

        // JDK 10+: Local Variable Type Inference (var)
        // O compilador infere o tipo da variável 'mapaVar' baseando-se no lado direito.
        // A tipagem continua estática: 'mapaVar' É do tipo HashMap<String, List<Integer>>.
        var mapaVar = new HashMap<String, List<Integer>>();

        // Prova de tipagem estática (Isso gera erro de compilação em todas as versões):
        // mapaDiamond.put("chave", "Texto invalido"); // Erro: espera List<Integer>
    }
}
