package br.com.clinhealthy2.model;

import java.util.Objects;

public class Modalidade {

    private int id;
    private String nomeModalidade;

    public Modalidade() {
        this.id = 0;
        this.nomeModalidade = "";
    }

    public Modalidade(int id, String nomeModalidade) {
        this.id = id;
        this.nomeModalidade = nomeModalidade;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNomeModalidade() {
        return nomeModalidade;
    }

    public void setNomeModalidade(String nomeModalidade) {
        this.nomeModalidade = nomeModalidade;
    }

    @Override
    public int hashCode() {
        int hash = 7;
        hash = 89 * hash + this.id;
        hash = 89 * hash + Objects.hashCode(this.nomeModalidade);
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
        final Modalidade other = (Modalidade) obj;
        if (this.id != other.id) {
            return false;
        }
        return Objects.equals(this.nomeModalidade, other.nomeModalidade);
    }
}
