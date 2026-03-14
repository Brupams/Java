package org.example;

public class Exercicio1 {
    public static void main(String[] args) {
        //Descrição de Variáveis
        String nomeLoja = "Mamão com Açúcar";
        int valorProdutro = 30;
        int parcelas = 5;

        //Operadores
        int valorParcelado = valorProdutro / parcelas;

        //Exibindo resultados
        System.out.println("Loja " +nomeLoja);
        System.out.println("Valor do produto: " +valorProdutro +" reais.");
        System.out.println("Número de parcelas: " +parcelas);
        System.out.println("Valor de cada parcela: " +valorParcelado + " reais.");
    }
}
