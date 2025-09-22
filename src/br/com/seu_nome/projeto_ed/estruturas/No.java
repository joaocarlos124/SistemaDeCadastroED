package br.com.seu_nome.projeto_ed.estruturas;

import br.com.seu_nome.projeto_ed.entidade.Livro;

public class No {
    Livro dado;
    No proximo;

    public No(Livro dado) {
        this.dado = dado;
        this.proximo = null;
    }
}