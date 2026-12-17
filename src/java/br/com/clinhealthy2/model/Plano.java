package br.com.clinhealthy2.model;

import java.util.Objects;

public class Plano {

    private int id;
    private String descricao;
    private Integer vezesSemana;
    private double preco;
    private Modalidade modalidade;

    public Plano() {
        this.id = 0;
        this.descricao = "";
        this.vezesSemana = null;
        this.preco = 0;
        this.modalidade = new Modalidade();
    }

    public Plano(int id, String descricao, Integer vezesSemana, double preco, Modalidade modalidade) {
        this.id = id;
        this.descricao = descricao;
        this.vezesSemana = vezesSemana;
        this.preco = preco;
        this.modalidade = modalidade;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public Integer getVezesSemana() {
        return vezesSemana;
    }

    public void setVezesSemana(Integer vezesSemana) {
        this.vezesSemana = vezesSemana;
    }

    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {
        this.preco = preco;
    }

    public Modalidade getModalidade() {
        return modalidade;
    }

    public void setModalidade(Modalidade modalidade) {
        this.modalidade = modalidade;
    }

    @Override
    public int hashCode() {
        int hash = 7;
        hash = 89 * hash + this.id;
        hash = 89 * hash + Objects.hashCode(this.descricao);
        return hash;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        final Plano other = (Plano) obj;
        if (this.id != other.id) {
            return false;
        }
        return Objects.equals(this.descricao, other.descricao);
    }
}
