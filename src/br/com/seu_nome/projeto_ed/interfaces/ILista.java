package br.com.seu_nome.projeto_ed.interfaces;

import br.com.seu_nome.projeto_ed.entidade.Livro;

public interface ILista {
    void inserir(Livro livro);
    Livro remover(int id);
    Livro buscarPorId(int id);
    Livro buscarPorNome(String nome);
    void listarTodos();
}