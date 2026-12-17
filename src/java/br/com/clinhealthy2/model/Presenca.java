package br.com.clinhealthy2.model;

import java.util.Date;
import java.util.Objects;

public class Presenca {

    private int id;
    private Cliente cliente;
    private Turma turma;
    private Date dataPresenca;
    private boolean presente;

    public Presenca() {
        this.id = 0;
        this.cliente = new Cliente();
        this.turma = new Turma();
        this.dataPresenca = null;
        this.presente = true;
    }

    public Presenca(int id, Cliente cliente, Turma turma, Date dataPresenca, boolean presente) {
        this.id = id;
        this.cliente = cliente;
        this.turma = turma;
        this.dataPresenca = dataPresenca;
        this.presente = presente;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public Turma getTurma() {
        return turma;
    }

    public void setTurma(Turma turma) {
        this.turma = turma;
    }

    public Date getDataPresenca() {
        return dataPresenca;
    }

    public void setDataPresenca(Date dataPresenca) {
        this.dataPresenca = dataPresenca;
    }

    public boolean isPresente() {
        return presente;
    }

    public void setPresente(boolean presente) {
        this.presente = presente;
    }

    @Override
    public int hashCode() {
        int hash = 7;
        hash = 89 * hash + this.id;
        hash = 89 * hash + Objects.hashCode(this.dataPresenca);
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
        final Presenca other = (Presenca) obj;
        if (this.id != other.id) {
            return false;
        }
        return Objects.equals(this.dataPresenca, other.dataPresenca);
    }
}
