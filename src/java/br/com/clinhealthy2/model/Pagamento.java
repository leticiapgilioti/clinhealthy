package br.com.clinhealthy2.model;

import java.util.Date;
import java.util.Objects;

public class Pagamento {

    private int id;
    private Cliente cliente;
    private Plano plano;
    private double valor;
    private Date dataPagamento;
    private String formaPagamento;

    public Pagamento() {
        this.id = 0;
        this.cliente = new Cliente();
        this.plano = new Plano();
        this.valor = 0;
        this.dataPagamento = null;
        this.formaPagamento = "";
    }

    public Pagamento(int id, Cliente cliente, Plano plano, double valor, Date dataPagamento, String formaPagamento) {
        this.id = id;
        this.cliente = cliente;
        this.plano = plano;
        this.valor = valor;
        this.dataPagamento = dataPagamento;
        this.formaPagamento = formaPagamento;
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

    public Plano getPlano() {
        return plano;
    }

    public void setPlano(Plano plano) {
        this.plano = plano;
    }

    public double getValor() {
        return valor;
    }

    public void setValor(double valor) {
        this.valor = valor;
    }

    public Date getDataPagamento() {
        return dataPagamento;
    }

    public void setDataPagamento(Date dataPagamento) {
        this.dataPagamento = dataPagamento;
    }

    public String getFormaPagamento() {
        return formaPagamento;
    }

    public void setFormaPagamento(String formaPagamento) {
        this.formaPagamento = formaPagamento;
    }

    @Override
    public int hashCode() {
        int hash = 7;
        hash = 89 * hash + this.id;
        hash = 89 * hash + Objects.hashCode(this.dataPagamento);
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
        final Pagamento other = (Pagamento) obj;
        if (this.id != other.id) {
            return false;
        }
        return Objects.equals(this.dataPagamento, other.dataPagamento);
    }
}
