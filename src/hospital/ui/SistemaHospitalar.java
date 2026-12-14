package hospital.ui;

import hospital.modelo.Consulta;
import hospital.modelo.Paciente;
import hospital.modelo.Prioridade;
import hospital.servico.Hospital;

import java.util.Scanner;

public class SistemaHospitalar {
    private final Scanner scanner;
    private final Hospital hospital;

    public SistemaHospitalar() {
        scanner = new Scanner(System.in);
        hospital = new Hospital();
    }

    public void iniciar() {
        System.out.println("============================================================");
        System.out.println(" SISTEMA DE GESTÃO HOSPITALAR E TRIAGEM");
        System.out.println(" Estrutura de Dados 2026.2 - Tema 02");
        System.out.println("============================================================");
        int opcao;
        do {
            exibirMenuPrincipal();
            opcao = lerInteiro("Escolha uma opção: ");
            switch (opcao) {
                case 1:
                    menuPacientes();
                    break;
                case 2:
                    menuTriagem();
                    break;
                case 3:
                    menuAtendimentos();
                    break;
                case 4:
                    menuRelatorios();
                    break;
                case 0:
                    System.out.println("Encerrando o sistema. Até logo!");
                    break;
                default:
                    System.out.println("Opção inválida. Tente novamente.");
            }
        } while (opcao != 0);
        scanner.close();
    }

    private void exibirMenuPrincipal() {
        System.out.println();
        linha();
        System.out.println("MENU PRINCIPAL");
        linha();
        System.out.println("1 - Pacientes (Árvore Binária de Busca)");
        System.out.println("2 - Triagem e fila de espera (Fila)");
        System.out.println("3 - Atendimentos e histórico (Lista Encadeada)");
        System.out.println("4 - Relatórios e percursos");
        System.out.println("0 - Sair");
    }

    private void menuPacientes() {
        int opcao;
        do {
            System.out.println();
            linha();
            System.out.println("PACIENTES - ÁRVORE BINÁRIA DE BUSCA");
            linha();
            System.out.println("1 - Cadastrar paciente");
            System.out.println("2 - Buscar paciente por prontuário");
            System.out.println("3 - Remover paciente");
            System.out.println("4 - Listar pacientes em ordem");
            System.out.println("5 - Listar pacientes em pré-ordem");
            System.out.println("6 - Listar pacientes em pós-ordem");
            System.out.println("0 - Voltar");
            opcao = lerInteiro("Opção: ");
            switch (opcao) {
                case 1:
                    cadastrarPaciente();
                    break;
                case 2:
                    buscarPaciente();
                    break;
                case 3:
                    removerPaciente();
                    break;
                case 4:
                    exibirListaPacientes("Pacientes em ordem", hospital.getPacientes().emOrdem());
                    break;
                case 5:
                    exibirListaPacientes("Pacientes em pré-ordem", hospital.getPacientes().preOrdem());
                    break;
                case 6:
                    exibirListaPacientes("Pacientes em pós-ordem", hospital.getPacientes().posOrdem());
                    break;
                case 0:
                    break;
                default:
                    System.out.println("Opção inválida. Tente novamente.");
            }
        } while (opcao != 0);
    }

    private void menuTriagem() {
        int opcao;
        do {
            System.out.println();
            linha();
            System.out.println("TRIAGEM E FILA DE ESPERA");
            linha();
            System.out.println("1 - Realizar triagem e entrar na fila");
            System.out.println("2 - Chamar próximo paciente");
            System.out.println("3 - Consultar fila de espera");
            System.out.println("4 - Buscar paciente na fila");
            System.out.println("5 - Remover paciente da fila");
            System.out.println("0 - Voltar");
            opcao = lerInteiro("Opção: ");
            switch (opcao) {
                case 1:
                    realizarTriagem();
                    break;
                case 2:
                    chamarProximoPaciente();
                    break;
                case 3:
                    listarFilaEspera();
                    break;
                case 4:
                    buscarNaFila();
                    break;
                case 5:
                    removerDaFila();
                    break;
                case 0:
                    break;
                default:
                    System.out.println("Opção inválida. Tente novamente.");
            }
        } while (opcao != 0);
    }

    private void menuAtendimentos() {
        int opcao;
        do {
            System.out.println();
            linha();
            System.out.println("ATENDIMENTOS E HISTÓRICO - LISTA ENCADEADA");
            linha();
            System.out.println("1 - Registrar consulta para um paciente");
            System.out.println("2 - Listar histórico de um paciente");
            System.out.println("3 - Remover consulta do histórico");
            System.out.println("0 - Voltar");
            opcao = lerInteiro("Opção: ");
            switch (opcao) {
                case 1:
                    registrarConsultaPorProntuario();
                    break;
                case 2:
                    listarHistoricoPorProntuario();
                    break;
                case 3:
                    removerConsultaDoHistorico();
                    break;
                case 0:
                    break;
                default:
                    System.out.println("Opção inválida. Tente novamente.");
            }
        } while (opcao != 0);
    }

    private void menuRelatorios() {
        int opcao;
        do {
            System.out.println();
            linha();
            System.out.println("RELATÓRIOS E PERCURSOS");
            linha();
            System.out.println("1 - Estatísticas gerais");
            System.out.println("2 - Percursos da árvore");
            System.out.println("3 - Fila por prioridade");
            System.out.println("4 - Todos os históricos");
            System.out.println("0 - Voltar");
            opcao = lerInteiro("Opção: ");
            switch (opcao) {
                case 1:
                    exibirEstatisticas();
                    break;
                case 2:
                    exibirPercursos();
                    break;
                case 3:
                    listarFilaEspera();
                    break;
                case 4:
                    listarTodosOsHistoricos();
                    break;
                case 0:
                    break;
                default:
                    System.out.println("Opção inválida. Tente novamente.");
            }
        } while (opcao != 0);
    }

    private void cadastrarPaciente() {
        int prontuario = lerInteiro("Prontuário: ");
        if (prontuario <= 0) {
            System.out.println("O prontuário deve ser um número positivo.");
            return;
        }
        if (hospital.pacienteCadastrado(prontuario)) {
            System.out.println("Já existe um paciente com o prontuário " + prontuario + ".");
            return;
        }
        String nome = lerTexto("Nome: ");
        String cpf = lerTexto("CPF: ");
        int idade = lerInteiro("Idade: ");
        if (idade < 0) {
            System.out.println("A idade não pode ser negativa.");
            return;
        }
        String telefone = lerTexto("Telefone: ");
        Paciente paciente = new Paciente(prontuario, nome, cpf, idade, telefone);
        if (hospital.cadastrarPaciente(paciente)) {
            System.out.println("Paciente cadastrado com sucesso.");
            System.out.println(paciente);
        } else {
            System.out.println("Não foi possível cadastrar o paciente.");
        }
    }

    private void buscarPaciente() {
        Paciente paciente = localizarPaciente("Prontuário do paciente: ");
        if (paciente == null) {
            return;
        }
        System.out.println(paciente);
        if (hospital.getFilaEspera().buscar(paciente.getProntuario()) != null) {
            System.out.println("Situação: aguardando atendimento na fila de espera.");
        } else {
            System.out.println("Situação: fora da fila de espera.");
        }
    }

    private void removerPaciente() {
        Paciente paciente = localizarPaciente("Prontuário do paciente: ");
        if (paciente == null) {
            return;
        }
        if (hospital.getFilaEspera().buscar(paciente.getProntuario()) != null) {
            System.out.println("Não é possível remover um paciente que está na fila de espera.");
            return;
        }
        if (paciente.getTotalConsultas() > 0
                && !confirmar("O paciente possui " + paciente.getTotalConsultas()
                        + " consulta(s) no histórico. Remover mesmo assim?")) {
            System.out.println("Remoção cancelada.");
            return;
        }
        if (hospital.removerPaciente(paciente.getProntuario())) {
            System.out.println("Paciente removido da árvore com sucesso.");
        } else {
            System.out.println("Não foi possível remover o paciente.");
        }
    }

    private void exibirListaPacientes(String titulo, String conteudo) {
        System.out.println();
        System.out.println(titulo);
        if (conteudo.isEmpty()) {
            System.out.println("Nenhum paciente cadastrado.");
        } else {
            System.out.print(conteudo);
        }
    }

    private void realizarTriagem() {
        Paciente paciente = localizarPaciente("Prontuário do paciente: ");
        if (paciente == null) {
            return;
        }
        if (hospital.getFilaEspera().buscar(paciente.getProntuario()) != null) {
            System.out.println("O paciente já está na fila de espera.");
            return;
        }
        System.out.println("Paciente: " + paciente.getNome());
        Prioridade prioridade = lerPrioridade();
        if (hospital.colocarNaFila(paciente.getProntuario(), prioridade)) {
            System.out.println("Triagem concluída. Paciente inserido na fila com prioridade "
                    + prioridade.name() + " (" + prioridade.getDescricao() + ").");
        } else {
            System.out.println("Não foi possível inserir o paciente na fila.");
        }
    }

    private void chamarProximoPaciente() {
        Paciente paciente = hospital.chamarProximo();
        if (paciente == null) {
            System.out.println("A fila de espera está vazia.");
            return;
        }
        System.out.println();
        System.out.println("Paciente chamado para atendimento:");
        System.out.println(paciente);
        System.out.println("Prioridade da triagem: " + paciente.getPrioridade().name()
                + " (" + paciente.getPrioridade().getDescricao() + ")");
        if (confirmar("Deseja registrar a consulta agora?")) {
            registrarConsulta(paciente);
        } else {
            System.out.println("O paciente saiu da fila sem consulta registrada.");
        }
    }

    private void listarFilaEspera() {
        System.out.println();
        System.out.println("FILA DE ESPERA");
        System.out.print(hospital.getFilaEspera().listar());
    }

    private void buscarNaFila() {
        int prontuario = lerInteiro("Prontuário do paciente: ");
        Paciente paciente = hospital.getFilaEspera().buscar(prontuario);
        if (paciente == null) {
            System.out.println("Paciente não encontrado na fila de espera.");
            return;
        }
        System.out.println("Paciente encontrado na fila:");
        System.out.println(paciente);
    }

    private void removerDaFila() {
        int prontuario = lerInteiro("Prontuário do paciente: ");
        Paciente paciente = hospital.getFilaEspera().buscar(prontuario);
        if (paciente == null) {
            System.out.println("Paciente não encontrado na fila de espera.");
            return;
        }
        System.out.println("Paciente: " + paciente.getNome()
                + " | Prioridade: " + paciente.getPrioridade().name());
        if (!confirmar("Remover o paciente da fila de espera?")) {
            System.out.println("Remoção cancelada.");
            return;
        }
        if (hospital.getFilaEspera().excluir(prontuario)) {
            System.out.println("Paciente removido da fila de espera.");
        } else {
            System.out.println("Não foi possível remover o paciente da fila.");
        }
    }

    private void registrarConsultaPorProntuario() {
        Paciente paciente = localizarPaciente("Prontuário do paciente: ");
        if (paciente == null) {
            return;
        }
        registrarConsulta(paciente);
    }

    private void registrarConsulta(Paciente paciente) {
        System.out.println("Registrando consulta para " + paciente.getNome()
                + " (prontuário " + paciente.getProntuario() + ").");
        String medico = lerTexto("Médico responsável: ");
        String especialidade = lerTexto("Especialidade: ");
        String diagnostico = lerTexto("Diagnóstico: ");
        String observacoes = lerTextoOpcional("Observações (opcional): ");
        Consulta consulta = hospital.registrarConsulta(paciente, medico, especialidade, diagnostico, observacoes);
        System.out.println("Consulta registrada com sucesso no histórico do paciente.");
        System.out.println(consulta);
    }

    private void listarHistoricoPorProntuario() {
        Paciente paciente = localizarPaciente("Prontuário do paciente: ");
        if (paciente == null) {
            return;
        }
        System.out.println();
        System.out.println("HISTÓRICO DE " + paciente.getNome().toUpperCase()
                + " - PRONTUÁRIO " + paciente.getProntuario());
        System.out.print(paciente.getHistorico().listar());
    }

    private void removerConsultaDoHistorico() {
        Paciente paciente = localizarPaciente("Prontuário do paciente: ");
        if (paciente == null) {
            return;
        }
        if (paciente.getHistorico().estaVazia()) {
            System.out.println("O paciente não possui consultas no histórico.");
            return;
        }
        System.out.print(paciente.getHistorico().listar());
        int numero = lerInteiro("Número da consulta para remover: ");
        if (numero < 1 || numero > paciente.getHistorico().tamanho()) {
            System.out.println("Número de consulta inválido.");
            return;
        }
        Consulta consulta = paciente.getHistorico().buscar(numero - 1);
        System.out.println("Consulta selecionada:");
        System.out.println(consulta);
        if (!confirmar("Remover esta consulta do histórico?")) {
            System.out.println("Remoção cancelada.");
            return;
        }
        if (hospital.removerConsulta(paciente, numero - 1)) {
            System.out.println("Consulta removida do histórico.");
        } else {
            System.out.println("Não foi possível remover a consulta.");
        }
    }

    private void exibirEstatisticas() {
        System.out.println();
        System.out.println("ESTATÍSTICAS GERAIS");
        System.out.println("Pacientes cadastrados: " + hospital.totalPacientes());
        System.out.println("Altura da árvore: " + hospital.alturaArvore());
        System.out.println("Pacientes na fila de espera: " + hospital.totalFila());
        for (Prioridade prioridade : Prioridade.values()) {
            System.out.println("  " + prioridade.name() + " (" + prioridade.getDescricao() + "): "
                    + hospital.getFilaEspera().contarPorPrioridade(prioridade));
        }
        System.out.println("Consultas registradas: " + hospital.totalConsultas());
    }

    private void exibirPercursos() {
        System.out.println();
        if (hospital.getPacientes().estaVazia()) {
            System.out.println("Nenhum paciente cadastrado para percorrer.");
            return;
        }
        System.out.print(hospital.getPacientes().percursos());
    }

    private void listarTodosOsHistoricos() {
        System.out.println();
        if (hospital.getPacientes().estaVazia()) {
            System.out.println("Nenhum paciente cadastrado.");
            return;
        }
        System.out.println("TODOS OS HISTÓRICOS");
        hospital.getPacientes().percorrerEmOrdem(paciente -> {
            System.out.println("Paciente: " + paciente.getNome()
                    + " | Prontuário: " + paciente.getProntuario()
                    + " | Consultas: " + paciente.getTotalConsultas());
            System.out.print(paciente.getHistorico().listar());
            System.out.println();
        });
    }

    private Paciente localizarPaciente(String mensagem) {
        int prontuario = lerInteiro(mensagem);
        Paciente paciente = hospital.buscarPaciente(prontuario);
        if (paciente == null) {
            System.out.println("Paciente com prontuário " + prontuario + " não encontrado.");
        }
        return paciente;
    }

    private Prioridade lerPrioridade() {
        System.out.println("Níveis de prioridade da triagem:");
        for (Prioridade prioridade : Prioridade.values()) {
            System.out.println("  " + prioridade.getNivel() + " - " + prioridade.name()
                    + " (" + prioridade.getDescricao() + ")");
        }
        while (true) {
            int nivel = lerInteiro("Nível da triagem: ");
            Prioridade prioridade = Prioridade.porNivel(nivel);
            if (prioridade != null) {
                return prioridade;
            }
            System.out.println("Nível inválido. Informe um número de 1 a 5.");
        }
    }

    private int lerInteiro(String mensagem) {
        while (true) {
            System.out.print(mensagem);
            String linha = proximaLinha().trim();
            try {
                return Integer.parseInt(linha);
            } catch (NumberFormatException erro) {
                System.out.println("Valor inválido. Digite um número inteiro.");
            }
        }
    }

    private String lerTexto(String mensagem) {
        while (true) {
            System.out.print(mensagem);
            String texto = proximaLinha().trim();
            if (!texto.isEmpty()) {
                return texto;
            }
            System.out.println("Este campo não pode ficar vazio.");
        }
    }

    private String lerTextoOpcional(String mensagem) {
        System.out.print(mensagem);
        return proximaLinha().trim();
    }

    private boolean confirmar(String mensagem) {
        while (true) {
            System.out.print(mensagem + " (S/N): ");
            String resposta = proximaLinha().trim().toUpperCase();
            if (resposta.equals("S") || resposta.equals("SIM")) {
                return true;
            }
            if (resposta.equals("N") || resposta.equals("NAO") || resposta.equals("NÃO")) {
                return false;
            }
            System.out.println("Responda com S para sim ou N para não.");
        }
    }

    private void linha() {
        System.out.println("------------------------------------------------------------");
    }

    private String proximaLinha() {
        if (!scanner.hasNextLine()) {
            System.out.println();
            System.out.println("Entrada encerrada. Encerrando o sistema.");
            scanner.close();
            System.exit(0);
        }
        return scanner.nextLine();
    }
}
