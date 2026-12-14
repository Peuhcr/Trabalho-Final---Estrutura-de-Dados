package hospital.modelo;

public enum Prioridade {
    VERMELHO(1, "Emergência"),
    LARANJA(2, "Muito urgente"),
    AMARELO(3, "Urgente"),
    VERDE(4, "Pouco urgente"),
    AZUL(5, "Não urgente");

    private final int nivel;
    private final String descricao;

    Prioridade(int nivel, String descricao) {
        this.nivel = nivel;
        this.descricao = descricao;
    }

    public int getNivel() {
        return nivel;
    }

    public String getDescricao() {
        return descricao;
    }

    public static Prioridade porNivel(int nivel) {
        for (Prioridade prioridade : values()) {
            if (prioridade.nivel == nivel) {
                return prioridade;
            }
        }
        return null;
    }

    @Override
    public String toString() {
        return descricao;
    }
}
