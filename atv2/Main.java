package org.example.atv2;

public class Main {
    public static void main(String[] args) {
        Pet pet1 = new Pet();
        Pet pet2 = new Pet();

        pet1.setNomePet("Totó");
        pet1.setIdade(12);
        pet1.setRaca("SRD");
        pet1.setPorte(50);
        pet1.setAlimentacao("Pastosa.");

        pet2.setNomePet("Jaspion");
        pet2.setIdade(3);
        pet2.setRaca("SRD");
        pet2.setPorte(20);
        pet2.setAlimentacao("Ração seca.");

        System.out.println("\nNome do pet: " + pet1.getNomePet());
        System.out.println("Idade do pet: " + pet1.getIdade());
        System.out.println("Raça do pet: " + pet1.getRaca());
        System.out.println("Porte do pet: " +pet1.getPorte() +"cm");
        System.out.println("Alimentação: " +pet1.getAlimentacao());

        System.out.println("\nNome do pet: " + pet2.getNomePet());
        System.out.println("Idade do pet: " + pet2.getIdade());
        System.out.println("Raça do pet: " + pet2.getRaca());
        System.out.println("Porte do pet: " +pet2.getPorte() +"cm");
        System.out.println("Alimentação: " +pet2.getAlimentacao());
    }
}
