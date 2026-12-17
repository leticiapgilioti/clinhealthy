package br.com.clinhealthy2.model;

import java.util.Objects;

public class Estoque {

    private int id;
    private String nomeItem;
    private String descricao;
    private int quantidade;

    public Estoque() {
        this.id = 0;
        this.nomeItem = "";
        this.descricao = "";
        this.quantidade = 0;
    }

    public Estoque(int id, String nomeItem, String descricao, int quantidade) {
        this.id = id;
        this.nomeItem = nomeItem;
        this.descricao = descricao;
        this.quantidade = quantidade;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNomeItem() {
        return nomeItem;
    }

    public void setNomeItem(String nomeItem) {
        this.nomeItem = nomeItem;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(int quantidade) {
        this.quantidade = quantidade;
    }

    @Override
    public int hashCode() {
        int hash = 7;
        hash = 89 * hash + this.id;
        hash = 89 * hash + Objects.hashCode(this.nomeItem);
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
        final Estoque other = (Estoque) obj;
        if (this.id != other.id) {
            return false;
        }
        return Objects.equals(this.nomeItem, other.nomeItem);
    }
}
