package hospital.servico;

import hospital.estrutura.ArvoreBinariaBusca;
import hospital.modelo.Consulta;
import hospital.modelo.Paciente;
import hospital.modelo.Prioridade;

import java.time.LocalDateTime;

public class Hospital {
    private final ArvoreBinariaBusca<Paciente> pacientes;
    private final FilaEspera filaEspera;
    private int proximoIdConsulta;

    public Hospital() {
        pacientes = new ArvoreBinariaBusca<>();
        filaEspera = new FilaEspera();
        proximoIdConsulta = 1;
    }

    public boolean cadastrarPaciente(Paciente paciente) {
        if (paciente == null) {
            return false;
        }
        return pacientes.inserir(paciente.getProntuario(), paciente);
    }

    public Paciente buscarPaciente(int prontuario) {
        return pacientes.buscar(prontuario);
    }

    public boolean pacienteCadastrado(int prontuario) {
        return pacientes.contem(prontuario);
    }

    public boolean removerPaciente(int prontuario) {
        if (filaEspera.buscar(prontuario) != null) {
            return false;
        }
        return pacientes.remover(prontuario);
    }

    public boolean colocarNaFila(int prontuario, Prioridade prioridade) {
        Paciente paciente = pacientes.buscar(prontuario);
        if (paciente == null || prioridade == null || filaEspera.buscar(prontuario) != null) {
            return false;
        }
        paciente.setPrioridade(prioridade);
        filaEspera.inserir(paciente);
        return true;
    }

    public Paciente chamarProximo() {
        return filaEspera.remover();
    }

    public Consulta registrarConsulta(Paciente paciente, String medico, String especialidade, String diagnostico,
            String observacoes) {
        if (paciente == null) {
            throw new IllegalArgumentException("O paciente não pode ser nulo.");
        }
        Consulta consulta = new Consulta(proximoIdConsulta, LocalDateTime.now(), medico, especialidade, diagnostico,
                observacoes, paciente.getPrioridade());
        proximoIdConsulta++;
        paciente.getHistorico().adicionar(consulta);
        return consulta;
    }

    public boolean removerConsulta(Paciente paciente, int indice) {
        if (paciente == null || indice < 0 || indice >= paciente.getHistorico().tamanho()) {
            return false;
        }
        paciente.getHistorico().remover(indice);
        return true;
    }

    public int totalPacientes() {
        return pacientes.tamanho();
    }

    public int alturaArvore() {
        return pacientes.altura();
    }

    public int totalFila() {
        return filaEspera.tamanho();
    }

    public int totalConsultas() {
        int[] total = { 0 };
        pacientes.percorrerEmOrdem(paciente -> total[0] += paciente.getTotalConsultas());
        return total[0];
    }

    public ArvoreBinariaBusca<Paciente> getPacientes() {
        return pacientes;
    }

    public FilaEspera getFilaEspera() {
        return filaEspera;
    }
}
