package hospital.estrutura;

class NoLista<T> {
    T valor;
    NoLista<T> proximo;

    NoLista(T valor) {
        this.valor = valor;
    }
}
