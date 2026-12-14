package hospital.estrutura;

import java.util.function.Consumer;

public class ArvoreBinariaBusca<T> {
    private NoArvore<T> raiz;
    private int tamanho;

    public boolean inserir(int chave, T valor) {
        if (valor == null) {
            throw new IllegalArgumentException("O valor não pode ser nulo.");
        }
        if (raiz == null) {
            raiz = new NoArvore<>(chave, valor);
            tamanho++;
            return true;
        }
        NoArvore<T> atual = raiz;
        while (true) {
            if (chave == atual.chave) {
                return false;
            }
            if (chave < atual.chave) {
                if (atual.esquerda == null) {
                    atual.esquerda = new NoArvore<>(chave, valor);
                    tamanho++;
                    return true;
                }
                atual = atual.esquerda;
            } else {
                if (atual.direita == null) {
                    atual.direita = new NoArvore<>(chave, valor);
                    tamanho++;
                    return true;
                }
                atual = atual.direita;
            }
        }
    }

    public T buscar(int chave) {
        NoArvore<T> atual = raiz;
        while (atual != null) {
            if (chave == atual.chave) {
                return atual.valor;
            }
            atual = chave < atual.chave ? atual.esquerda : atual.direita;
        }
        return null;
    }

    public boolean contem(int chave) {
        return buscar(chave) != null;
    }

    public boolean remover(int chave) {
        if (!contem(chave)) {
            return false;
        }
        raiz = remover(raiz, chave);
        tamanho--;
        return true;
    }

    private NoArvore<T> remover(NoArvore<T> no, int chave) {
        if (no == null) {
            return null;
        }
        if (chave < no.chave) {
            no.esquerda = remover(no.esquerda, chave);
            return no;
        }
        if (chave > no.chave) {
            no.direita = remover(no.direita, chave);
            return no;
        }
        if (no.esquerda == null) {
            return no.direita;
        }
        if (no.direita == null) {
            return no.esquerda;
        }
        NoArvore<T> sucessor = menorNo(no.direita);
        no.chave = sucessor.chave;
        no.valor = sucessor.valor;
        no.direita = remover(no.direita, sucessor.chave);
        return no;
    }

    private NoArvore<T> menorNo(NoArvore<T> no) {
        NoArvore<T> atual = no;
        while (atual.esquerda != null) {
            atual = atual.esquerda;
        }
        return atual;
    }

    public String emOrdem() {
        StringBuilder texto = new StringBuilder();
        emOrdem(raiz, texto);
        return texto.toString();
    }

    private void emOrdem(NoArvore<T> no, StringBuilder texto) {
        if (no != null) {
            emOrdem(no.esquerda, texto);
            texto.append(no.valor).append(System.lineSeparator());
            emOrdem(no.direita, texto);
        }
    }

    public String preOrdem() {
        StringBuilder texto = new StringBuilder();
        preOrdem(raiz, texto);
        return texto.toString();
    }

    private void preOrdem(NoArvore<T> no, StringBuilder texto) {
        if (no != null) {
            texto.append(no.valor).append(System.lineSeparator());
            preOrdem(no.esquerda, texto);
            preOrdem(no.direita, texto);
        }
    }

    public String posOrdem() {
        StringBuilder texto = new StringBuilder();
        posOrdem(raiz, texto);
        return texto.toString();
    }

    private void posOrdem(NoArvore<T> no, StringBuilder texto) {
        if (no != null) {
            posOrdem(no.esquerda, texto);
            posOrdem(no.direita, texto);
            texto.append(no.valor).append(System.lineSeparator());
        }
    }

    public String percursos() {
        return "Percurso em ordem" + System.lineSeparator()
                + emOrdem()
                + "Percurso pré-ordem" + System.lineSeparator()
                + preOrdem()
                + "Percurso pós-ordem" + System.lineSeparator()
                + posOrdem();
    }

    public String listar() {
        return emOrdem();
    }

    public void percorrerEmOrdem(Consumer<T> acao) {
        percorrerEmOrdem(raiz, acao);
    }

    private void percorrerEmOrdem(NoArvore<T> no, Consumer<T> acao) {
        if (no != null) {
            percorrerEmOrdem(no.esquerda, acao);
            acao.accept(no.valor);
            percorrerEmOrdem(no.direita, acao);
        }
    }

    public int altura() {
        return altura(raiz);
    }

    private int altura(NoArvore<T> no) {
        if (no == null) {
            return 0;
        }
        int alturaEsquerda = altura(no.esquerda);
        int alturaDireita = altura(no.direita);
        return 1 + Math.max(alturaEsquerda, alturaDireita);
    }

    public int tamanho() {
        return tamanho;
    }

    public boolean estaVazia() {
        return raiz == null;
    }

    public void limpar() {
        raiz = null;
        tamanho = 0;
    }
}
