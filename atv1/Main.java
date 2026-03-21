package org.example.atv1;

public class Main {

    public static void main(String[] args) {
        Livro livro1 = new Livro();
        Livro livro2 = new Livro();

        livro1.setTitulo("Algebra");
        livro1.setAutor("Quem");
        livro1.setPaginas(300);
        livro1.setPreco(435.21);

        livro2.setTitulo("Letras");
        livro2.setAutor("Outro");
        livro2.setPaginas(500);
        livro2.setPreco(532.54);

        System.out.println("\nNome do livro: " +livro1.getTitulo());
        System.out.println("Nome do(a) autor(a): " +livro1.getAutor());
        System.out.println("Total de páginas: " +livro1.getPaginas());
        System.out.println("Preço do livro: " +livro1.getPreco());

        System.out.println("\nNome do livro: " +livro2.getTitulo());
        System.out.println("Nome do(a) autor(a): " +livro2.getAutor());
        System.out.println("Total de páginas: " +livro2.getPaginas());
        System.out.println("Preço do livro: " +livro2.getPreco());

    }
}
