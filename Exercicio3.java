package org.example;

public class Exercicio3 {
    public static void main(String[] args) {
        //Descrição de variáveis
        String aluno = "Pedro";
        double primeiraProva = 8.4;
        double segundaProva = 5.1;
        String status;

        //Operadores
        double media = (primeiraProva + segundaProva) / 2;

        if (media > 6.9) {
            status = "aprovado";
        } else if (media <5) {
            status = "reprovado";
        } else {
            status = "Verificação suplementar";
        }


        // Exibindo resultados

        System.out.println("Nome do(a) aluno(a): " + aluno);
        System.out.println("Nota da primeira avaliação: " + primeiraProva);
        System.out.println("Nota da segunda avaliação: " + segundaProva);
        System.out.println("Média: " + media);
        System.out.println("Status: " +status);


    }
}
