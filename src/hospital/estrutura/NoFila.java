package hospital.estrutura;

class NoFila<T> {
    T valor;
    NoFila<T> proximo;

    NoFila(T valor) {
        this.valor = valor;
    }
}
