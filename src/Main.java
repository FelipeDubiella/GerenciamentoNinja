import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {


        Scanner entrada = new Scanner(System.in);

        int numeroMaximoDeNinja = 10;
        ArrayList<Uchiha> listaNinjas = new ArrayList<>();

        int opcao = 0;


        while (opcao != 4) {

            System.out.println("\n===== Menu Ninja =====");
            System.out.println("1. Cadastrar Ninja");
            System.out.println("2. Informações de todos os Ninjas");
            System.out.println("3. Atualizar habilidades especiais");
            System.out.println("4. Sair");
            System.out.print("Escolha uma opção: ");

            opcao = entrada.nextInt();
            entrada.nextLine();


            switch (opcao) {

                case 1:

                    Uchiha novoNinja = new Uchiha();

                    if (listaNinjas.size() < numeroMaximoDeNinja) {
                        System.out.println("Digite o nome do ninja para cadastro: ");
                        novoNinja.nome = entrada.nextLine();

                        System.out.println("Digite a idade do ninja: ");
                        novoNinja.idade = entrada.nextInt();
                        entrada.nextLine();

                        System.out.println("Missão atribuida ao ninja: ");
                        novoNinja.missao = entrada.nextLine();

                        System.out.println("A Dificuldade da missão é: ");
                        novoNinja.nivelDificuldade = entrada.nextLine();

                        System.out.println("Status da Missão: ");
                        novoNinja.statusDaMissao = entrada.nextLine();

                        System.out.print("Habilidade especial: ");
                        novoNinja.habilidadeEspecial = entrada.nextLine();

                        listaNinjas.add(novoNinja);

                        System.out.println("Ninja cadastrado com sucesso");
                    } else {
                        System.out.println("A lista de ninjas esta cheia, impossivel cadastrar um novo ninja");
                    }
                    break;

                case 2:
                    if (listaNinjas.isEmpty()) {
                        System.out.println("Nenhum ninja encontrado");
                    } else {
                        System.out.println("============ Lista de ninjas ============");
                        for (int i = 0; i < listaNinjas.size(); i++) {
                            System.out.println("\nNinja #" + (i + 1));
                            listaNinjas.get(i).mostrarInformacoes();

                        }
                    }
                    break;

                case 3:

                    System.out.println("============ Lista de ninjas ============");
                    for (int i = 0; i < listaNinjas.size(); i++) {
                        System.out.println("\nNinja #" + (i + 1));
                        listaNinjas.get(i).nome();
                    }
                    System.out.println("Digite o número do ninja para atualizar a habilidade especial");
                    int indice = entrada.nextInt() - 1;
                    entrada.nextLine();

                    if (indice >= 0 && indice < listaNinjas.size()) {
                        System.out.print("Nova habilidade especial: ");
                        String novaHabilidade = entrada.nextLine();

                        listaNinjas.get(indice).habilidadeEspecial = novaHabilidade;

                        System.out.println("✅ Habilidade atualizada!");
                    } else {
                        System.out.println("Nenhum ninja cadastrado para alterar a habilidade especial");

                    }

                    break;


                case 4:
                    System.out.println("Estamos saindo o programa...Aguarde");
                    break;

                default:
                    System.out.println("Essa opcao nao é valida.");
                    break;

            }
        }
    }
}

