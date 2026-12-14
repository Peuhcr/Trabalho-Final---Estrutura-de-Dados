package hospital.modelo;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Consulta {
    private static final DateTimeFormatter FORMATO_DATA = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

    private final int id;
    private final LocalDateTime dataHora;
    private final String medico;
    private final String especialidade;
    private final String diagnostico;
    private final String observacoes;
    private final Prioridade prioridade;

    public Consulta(int id, LocalDateTime dataHora, String medico, String especialidade, String diagnostico,
            String observacoes, Prioridade prioridade) {
        this.id = id;
        this.dataHora = dataHora;
        this.medico = medico;
        this.especialidade = especialidade;
        this.diagnostico = diagnostico;
        this.observacoes = observacoes;
        this.prioridade = prioridade;
    }

    public int getId() {
        return id;
    }

    public LocalDateTime getDataHora() {
        return dataHora;
    }

    public String getMedico() {
        return medico;
    }

    public String getEspecialidade() {
        return especialidade;
    }

    public String getDiagnostico() {
        return diagnostico;
    }

    public String getObservacoes() {
        return observacoes;
    }

    public Prioridade getPrioridade() {
        return prioridade;
    }

    @Override
    public String toString() {
        String prioridadeTexto = prioridade == null ? "Não triado" : prioridade.getDescricao();
        String observacoesTexto = observacoes == null || observacoes.trim().isEmpty() ? "Sem observações" : observacoes;
        return "Consulta #" + id
                + " | " + dataHora.format(FORMATO_DATA)
                + " | Médico: " + medico
                + " | Especialidade: " + especialidade
                + " | Prioridade: " + prioridadeTexto
                + " | Diagnóstico: " + diagnostico
                + " | Observações: " + observacoesTexto;
    }

    @Override
    public boolean equals(Object objeto) {
        if (this == objeto) {
            return true;
        }
        if (!(objeto instanceof Consulta)) {
            return false;
        }
        Consulta outra = (Consulta) objeto;
        return id == outra.id;
    }

    @Override
    public int hashCode() {
        return Integer.hashCode(id);
    }
}
