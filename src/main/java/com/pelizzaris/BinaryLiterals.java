package com.pelizzaris;

public class BinaryLiterals {
    static void main() {
        // Literal binário representando o número 5
        int mask = 0b101;

        // Uso de underscores para legibilidade (um milhão)
        long grandeNumero = 1_000_000L;

        // Ponto flutuante com underscores
        double piLong = 3.141_592_653_589_793;

        // Erro de compilação (Exemplo de armadilha):
        // int erro = 0b_101; // Underscore logo após o prefixo 0b
    }
}
