package hospital.estrutura;

import java.util.function.Predicate;

public class Fila<T> {
    private NoFila<T> inicio;
    private NoFila<T> fim;
    private int tamanho;

    public void inserir(T valor) {
        if (valor == null) {
            throw new IllegalArgumentException("O valor não pode ser nulo.");
        }
        NoFila<T> novo = new NoFila<>(valor);
        if (fim == null) {
            inicio = novo;
        } else {
            fim.proximo = novo;
        }
        fim = novo;
        tamanho++;
    }

    public void adicionar(T valor) {
        inserir(valor);
    }

    public void enfileirar(T valor) {
        inserir(valor);
    }

    public T remover() {
        if (inicio == null) {
            return null;
        }
        T valor = inicio.valor;
        inicio = inicio.proximo;
        if (inicio == null) {
            fim = null;
        }
        tamanho--;
        return valor;
    }

    public T desenfileirar() {
        return remover();
    }

    public T primeiro() {
        return inicio == null ? null : inicio.valor;
    }

    public T buscar(T valor) {
        return buscarPor(item -> iguais(item, valor));
    }

    public T buscarPor(Predicate<T> criterio) {
        NoFila<T> atual = inicio;
        while (atual != null) {
            if (criterio.test(atual.valor)) {
                return atual.valor;
            }
            atual = atual.proximo;
        }
        return null;
    }

    public boolean excluir(T valor) {
        return excluirPor(item -> iguais(item, valor));
    }

    public boolean excluirPor(Predicate<T> criterio) {
        NoFila<T> anterior = null;
        NoFila<T> atual = inicio;
        while (atual != null) {
            if (criterio.test(atual.valor)) {
                if (anterior == null) {
                    inicio = atual.proximo;
                } else {
                    anterior.proximo = atual.proximo;
                }
                if (atual == fim) {
                    fim = anterior;
                }
                tamanho--;
                return true;
            }
            anterior = atual;
            atual = atual.proximo;
        }
        return false;
    }

    public String listar() {
        if (inicio == null) {
            return "Fila vazia." + System.lineSeparator();
        }
        StringBuilder texto = new StringBuilder();
        NoFila<T> atual = inicio;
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

    private boolean iguais(T primeiro, T segundo) {
        return primeiro == segundo || (primeiro != null && primeiro.equals(segundo));
    }

    @Override
    public String toString() {
        return listar();
    }
}
