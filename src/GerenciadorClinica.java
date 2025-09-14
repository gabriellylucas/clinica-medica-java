import java.util.Scanner;

public class GerenciadorClinica {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        FilaDeAtendimento fila = new FilaDeAtendimento();
        PilhaHistoricoAtendimentos historico = new PilhaHistoricoAtendimentos();

        boolean executando = true;

        while (executando) {
            System.out.println("\n===================================================");
            System.out.println("1. Adicionar novo paciente à fila");
            System.out.println("2. Atender próximo paciente");
            System.out.println("3. Exibir fila de atendimento");
            System.out.println("4. Exibir histórico de atendimentos");
            System.out.println("5. Sair");
            System.out.println("===================================================");
            System.out.print("Escolha uma opção: ");

            if (!scanner.hasNextInt()) {
                System.out.println("Entrada inválida! Digite um número entre 1 e 5.");
                scanner.nextLine();
                continue;
            }

            int opcao = scanner.nextInt();
            scanner.nextLine(); 

            if (opcao == 1) {
               
                System.out.print("Digite o nome do paciente: ");
                String nome = scanner.nextLine();

                int idade = -1;
                while (idade < 0) {
                    System.out.print("Digite a idade do paciente: ");
                    if (scanner.hasNextInt()) {
                        idade = scanner.nextInt();
                        scanner.nextLine();
                    } else {
                        System.out.println("Idade inválida! Digite um número inteiro.");
                        scanner.nextLine();
                    }
                }

                System.out.print("Digite o sintoma do paciente: ");
                String sintoma = scanner.nextLine();

                Paciente p = new Paciente(nome, idade, sintoma);
                fila.adicionarPaciente(p);

            } else if (opcao == 2) {
              
                if (fila.estaVazia()) {
                    System.out.println("Não há pacientes na fila.");
                } else {
                    Paciente atendido = fila.atenderPaciente();
                    System.out.println("Paciente atendido: " + atendido.exibirInfo());
                    historico.adicionarAoHistorico(atendido);
                }

            } else if (opcao == 3) {
                fila.mostrarFila();

            } else if (opcao == 4) {
                historico.mostrarHistorico();

            } else if (opcao == 5) {
                System.out.println("Encerrando o sistema...");
                executando = false;

            } else {
                System.out.println("Opção inválida! Escolha entre 1 e 5.");
            }
        }

        scanner.close();
    }
}
