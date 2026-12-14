package hospital.servico;

import hospital.estrutura.Fila;
import hospital.modelo.Paciente;
import hospital.modelo.Prioridade;

public class FilaEspera {
    private final Fila<Paciente> vermelha = new Fila<>();
    private final Fila<Paciente> laranja = new Fila<>();
    private final Fila<Paciente> amarela = new Fila<>();
    private final Fila<Paciente> verde = new Fila<>();
    private final Fila<Paciente> azul = new Fila<>();

    public void inserir(Paciente paciente) {
        if (paciente == null) {
            throw new IllegalArgumentException("O paciente não pode ser nulo.");
        }
        if (paciente.getPrioridade() == null) {
            throw new IllegalArgumentException("O paciente precisa passar pela triagem antes de entrar na fila.");
        }
        filaDa(paciente.getPrioridade()).inserir(paciente);
    }

    public Paciente remover() {
        Fila<Paciente> fila = primeiraFilaComPaciente();
        return fila == null ? null : fila.remover();
    }

    public Paciente proximo() {
        Fila<Paciente> fila = primeiraFilaComPaciente();
        return fila == null ? null : fila.primeiro();
    }

    public Paciente buscar(int prontuario) {
        for (Prioridade prioridade : Prioridade.values()) {
            Paciente encontrado = filaDa(prioridade).buscarPor(paciente -> paciente.getProntuario() == prontuario);
            if (encontrado != null) {
                return encontrado;
            }
        }
        return null;
    }

    public boolean excluir(int prontuario) {
        for (Prioridade prioridade : Prioridade.values()) {
            boolean removido = filaDa(prioridade).excluirPor(paciente -> paciente.getProntuario() == prontuario);
            if (removido) {
                return true;
            }
        }
        return false;
    }

    public String listar() {
        StringBuilder texto = new StringBuilder();
        boolean vazia = true;
        for (Prioridade prioridade : Prioridade.values()) {
            Fila<Paciente> fila = filaDa(prioridade);
            if (!fila.estaVazia()) {
                vazia = false;
                texto.append("Prioridade ").append(prioridade.name())
                        .append(" - ").append(prioridade.getDescricao())
                        .append(" (").append(fila.tamanho()).append(" paciente(s))")
                        .append(System.lineSeparator());
                texto.append(fila.listar());
            }
        }
        if (vazia) {
            return "Fila de espera vazia." + System.lineSeparator();
        }
        return texto.toString();
    }

    public int contarPorPrioridade(Prioridade prioridade) {
        return filaDa(prioridade).tamanho();
    }

    public int tamanho() {
        return vermelha.tamanho()
                + laranja.tamanho()
                + amarela.tamanho()
                + verde.tamanho()
                + azul.tamanho();
    }

    public boolean estaVazia() {
        return tamanho() == 0;
    }

    public void limpar() {
        vermelha.limpar();
        laranja.limpar();
        amarela.limpar();
        verde.limpar();
        azul.limpar();
    }

    private Fila<Paciente> primeiraFilaComPaciente() {
        for (Prioridade prioridade : Prioridade.values()) {
            Fila<Paciente> fila = filaDa(prioridade);
            if (!fila.estaVazia()) {
                return fila;
            }
        }
        return null;
    }

    private Fila<Paciente> filaDa(Prioridade prioridade) {
        switch (prioridade) {
            case VERMELHO:
                return vermelha;
            case LARANJA:
                return laranja;
            case AMARELO:
                return amarela;
            case VERDE:
                return verde;
            case AZUL:
                return azul;
            default:
                throw new IllegalArgumentException("Prioridade inválida.");
        }
    }
}
