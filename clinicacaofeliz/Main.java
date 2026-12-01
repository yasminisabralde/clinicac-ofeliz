import dao.PetDAO;
import model.Pet;

import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        PetDAO petDAO = new PetDAO();
        int opcao = 0;

        while (opcao != 3) {
            System.out.println("\n=== CLÍNICA CÃO FELIZ ===");
            System.out.println("[1] Cadastrar Pet");
            System.out.println("[2] Listar Pets");
            System.out.println("[3] Sair");
            System.out.print("Escolha uma opção: ");

            try {
                opcao = Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Digite apenas números!");
                continue;
            }

            switch (opcao) {
                case 1:
                    System.out.print("Nome do pet: ");
                    String nome = sc.nextLine();

                    System.out.print("Raça: ");
                    String raca = sc.nextLine();

                    System.out.print("Idade: ");
                    int idade;
                    try {
                        idade = Integer.parseInt(sc.nextLine());
                    } catch (NumberFormatException e) {
                        System.out.println("Idade inválida. Cadastro cancelado.");
                        break;
                    }

                    Pet pet = new Pet(nome, raca, idade);
                    petDAO.salvar(pet);
                    System.out.println("Pet cadastrado com sucesso!");
                    break;

                case 2:
                    List<Pet> pets = petDAO.listar();
                    if (pets.isEmpty()) {
                        System.out.println("Nenhum pet cadastrado.");
                    } else {
                        System.out.println("\n--- Pets cadastrados ---");
                        for (Pet p : pets) {
                            System.out.println(p.getId() + " | " + p.getNome()
                                    + " | " + p.getRaca()
                                    + " | " + p.getIdade() + " ano(s)");
                        }
                    }
                    break;

                case 3:
                    System.out.println("Encerrando o sistema. Até logo!");
                    break;

                default:
                    System.out.println("Opção inválida!");
            }
        }

        sc.close();
    }
}