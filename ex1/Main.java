package org.example.ex1;


//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        // Instanciar uma classe
        Cliente cliente = new Cliente("Marta", 23);

        cliente.setNome("Marta");
        cliente.setIdade(23);

        System.out.println("Nome: " + cliente.getNome());
        System.out.println("Idade: " + cliente.getIdade());

//        cliente.nome = "Marta";
//        cliente.idade = 23;

//        System.out.println("nome: " + cliente.nome);
//        System.out.println("Idade: " + cliente.idade);
    }
}