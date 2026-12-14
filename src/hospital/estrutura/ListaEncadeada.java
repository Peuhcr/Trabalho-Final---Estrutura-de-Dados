package hospital.estrutura;

public class ListaEncadeada<T> {
    private NoLista<T> inicio;
    private NoLista<T> fim;
    private int tamanho;

    public void adicionar(T valor) {
        if (valor == null) {
            throw new IllegalArgumentException("O valor não pode ser nulo.");
        }
        NoLista<T> novo = new NoLista<>(valor);
        if (fim == null) {
            inicio = novo;
        } else {
            fim.proximo = novo;
        }
        fim = novo;
        tamanho++;
    }

    public void inserir(T valor) {
        adicionar(valor);
    }

    public void adicionar(int indice, T valor) {
        if (valor == null) {
            throw new IllegalArgumentException("O valor não pode ser nulo.");
        }
        if (indice < 0 || indice > tamanho) {
            throw new IndexOutOfBoundsException("Índice inválido: " + indice);
        }
        if (indice == tamanho) {
            adicionar(valor);
            return;
        }
        NoLista<T> novo = new NoLista<>(valor);
        if (indice == 0) {
            novo.proximo = inicio;
            inicio = novo;
        } else {
            NoLista<T> anterior = inicio;
            for (int i = 0; i < indice - 1; i++) {
                anterior = anterior.proximo;
            }
            novo.proximo = anterior.proximo;
            anterior.proximo = novo;
        }
        tamanho++;
    }

    public T buscar(int indice) {
        validarIndice(indice);
        NoLista<T> atual = inicio;
        for (int i = 0; i < indice; i++) {
            atual = atual.proximo;
        }
        return atual.valor;
    }

    public int buscar(T valor) {
        NoLista<T> atual = inicio;
        int indice = 0;
        while (atual != null) {
            if (atual.valor == valor || (atual.valor != null && atual.valor.equals(valor))) {
                return indice;
            }
            atual = atual.proximo;
            indice++;
        }
        return -1;
    }

    public T remover(int indice) {
        validarIndice(indice);
        NoLista<T> anterior = null;
        NoLista<T> atual = inicio;
        for (int i = 0; i < indice; i++) {
            anterior = atual;
            atual = atual.proximo;
        }
        if (anterior == null) {
            inicio = atual.proximo;
        } else {
            anterior.proximo = atual.proximo;
        }
        if (atual == fim) {
            fim = anterior;
        }
        tamanho--;
        return atual.valor;
    }

    public boolean remover(T valor) {
        int indice = buscar(valor);
        if (indice < 0) {
            return false;
        }
        remover(indice);
        return true;
    }

    public boolean excluir(T valor) {
        return remover(valor);
    }

    public String listar() {
        if (inicio == null) {
            return "Lista vazia." + System.lineSeparator();
        }
        StringBuilder texto = new StringBuilder();
        NoLista<T> atual = inicio;
        int posicao = 1;
        while (atual != null) {
            texto.append(posicao).append("º - ").append(atual.valor).append(System.lineSeparator());
            atual = atual.proximo;
            posicao++;
        }
        return texto.toString();
    }

    public int tamanho() {
        return tamanho;
    }

    public boolean estaVazia() {
        return inicio == null;
    }

    public void limpar() {
        inicio = null;
        fim = null;
        tamanho = 0;
    }

    private void validarIndice(int indice) {
        if (indice < 0 || indice >= tamanho) {
            throw new IndexOutOfBoundsException("Índice inválido: " + indice);
        }
    }

    @Override
    public String toString() {
        return listar();
    }
}
