package app;

import model.*;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.*;

public class PortalRH {

    private Map<Integer, Funcionario> funcionarios = new HashMap<>();
    private Map<Integer, List<RegistroPonto>> registros = new HashMap<>();

    public void executar() {
        Scanner sc = new Scanner(System.in);
        int opcao;

        do {
            System.out.println("\n===== PORTAL RH =====");
            System.out.println("1 - Criar funcionário");
            System.out.println("2 - Remover funcionário");
            System.out.println("3 - Registrar ponto");
            System.out.println("4 - Listar registros");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opção: ");

            opcao = sc.nextInt();
            sc.nextLine();

            switch (opcao) {
                case 1 -> criarFuncionario(sc);
                case 2 -> removerFuncionario(sc);
                case 3 -> registrarPonto(sc);
                case 4 -> listarRegistros(sc);
                case 0 -> System.out.println("Encerrando sistema...");
                default -> System.out.println("Opção inválida.");
            }

        } while (opcao != 0);

        sc.close();
    }

    private void criarFuncionario(Scanner sc) {

        System.out.print("ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        if (funcionarios.containsKey(id)) {
            System.out.println("ID já existente.");
            return;
        }

        System.out.print("Nome: ");
        String nome = sc.nextLine();

        System.out.println("1-Analista | 2-Assistente | 3-Coordenador | 4-Estagiário | 5-Gerente");
        int tipo = sc.nextInt();
        sc.nextLine();

        Funcionario f = switch (tipo) {
            case 1 -> new Analista(id, nome);
            case 2 -> new Assistente(id, nome);
            case 3 -> new Coordenador(id, nome);
            case 4 -> new Estagiario(id, nome);
            case 5 -> new Gerente(id, nome);
            default -> null;
        };

        if (f == null) {
            System.out.println("Tipo inválido.");
            return;
        }

        funcionarios.put(id, f);
        System.out.println("Funcionário criado com sucesso.");
    }

    private void removerFuncionario(Scanner sc) {

        System.out.print("ID do funcionário: ");
        int id = sc.nextInt();
        sc.nextLine();

        if (!funcionarios.containsKey(id)) {
            System.out.println("Funcionário não encontrado.");
            return;
        }

        funcionarios.remove(id);
        registros.remove(id);
        System.out.println("Funcionário removido.");
    }

    private void registrarPonto(Scanner sc) {

        System.out.print("ID do funcionário: ");
        int id = sc.nextInt();
        sc.nextLine();

        Funcionario f = funcionarios.get(id);
        if (f == null) {
            System.out.println("Funcionário não encontrado.");
            return;
        }

        try {
            System.out.print("Data (AAAA-MM-DD): ");
            LocalDate data = LocalDate.parse(sc.nextLine());

            System.out.print("Entrada (HH:mm): ");
            LocalTime entrada = LocalTime.parse(sc.nextLine());

            System.out.print("Saída (HH:mm): ");
            LocalTime saida = LocalTime.parse(sc.nextLine());

            RegistroPonto r = new RegistroPonto(data, entrada, saida, f);

            registros.computeIfAbsent(id, k -> new ArrayList<>()).add(r);
            System.out.println("Ponto registrado.");

        } catch (Exception e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }

    private void listarRegistros(Scanner sc) {

        System.out.print("ID do funcionário: ");
        int id = sc.nextInt();
        sc.nextLine();

        List<RegistroPonto> lista = registros.get(id);
        if (lista == null || lista.isEmpty()) {
            System.out.println("Nenhum registro encontrado.");
            return;
        }

        for (RegistroPonto r : lista) {
            System.out.println("----------------------------");
            System.out.println("Data: " + r.getData());
            System.out.println("Entrada: " + r.getHoraEntrada());
            System.out.println("Saída: " + r.getHoraSaida());
            System.out.println("Horas: " + r.getHorasTrabalhadas());
            System.out.println("Extras: " + r.getHorasExtras());
        }
    }
}
