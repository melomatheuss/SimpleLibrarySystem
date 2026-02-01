package Desafios.sistema_livraria;

import java.time.LocalDate;

public class Livro {

    private Integer id;
    private String titulo;
    private Autor autor;
    private boolean disponivel;
    private LocalDate dataCadastro;
    private LocalDate dataAtualizacao;

    public Livro(Integer id, String titulo, Autor autor) {
        this.id = id;
        this.titulo = titulo;
        this.autor = autor;
        this.disponivel = true;
        this.dataCadastro = LocalDate.now();
        this.dataAtualizacao = LocalDate.now();
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public Autor getAutor() {
        return autor;
    }

    public void setAutor(Autor autor) {
        this.autor = autor;
        this.dataAtualizacao = LocalDate.now();
    }

    public boolean isDisponivel() {
        return disponivel; 
    }

    public void setDisponivel(boolean disponivel) {
        this.disponivel = disponivel;
        this.dataAtualizacao = LocalDate.now();
    }

    public LocalDate getDataCadastro() {
        return dataCadastro;
    }

    public void setDataCadastro(LocalDate data) {
        this.dataCadastro = data;
    }

    public LocalDate getDataAtualizacao() {
        return dataAtualizacao;
    }

    public void setDataAtualizacao(LocalDate dataAtualizada) {
        this.dataAtualizacao = dataAtualizada;
    }

}

/*
 * 
 * Livro
 * 
 * id: Identificador único do livro
 * titulo: Título do livro
 * autor: Autor do livro (objeto do tipo Autor)
 * disponivel: Indica se o livro está disponível para empréstimo
 * dataCadastro: Data que o livro foi cadastrado
 * dataAtualização: Data que o livro foi atualizado
 * 
 * 
 */