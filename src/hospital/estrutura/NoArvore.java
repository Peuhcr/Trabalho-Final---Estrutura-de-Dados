package hospital.estrutura;

class NoArvore<T> {
    int chave;
    T valor;
    NoArvore<T> esquerda;
    NoArvore<T> direita;

    NoArvore(int chave, T valor) {
        this.chave = chave;
        this.valor = valor;
    }
}
