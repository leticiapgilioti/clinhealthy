package br.com.clinhealthy2.model;

import java.sql.Time;
import java.util.Objects;

public class Turma {

    private int id;
    private int diaSemana;
    private Time horario;
    private Modalidade modalidade;

    public Turma() {
        this.id = 0;
        this.diaSemana = 0;
        this.horario = null;
        this.modalidade = new Modalidade();
    }

    public Turma(int id, int diaSemana, Time horario, Modalidade modalidade) {
        this.id = id;
        this.diaSemana = diaSemana;
        this.horario = horario;
        this.modalidade = modalidade;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getDiaSemana() {
        return diaSemana;
    }

    public void setDiaSemana(int diaSemana) {
        this.diaSemana = diaSemana;
    }

    public Time getHorario() {
        return horario;
    }

    public void setHorario(Time horario) {
        this.horario = horario;
    }

    public Modalidade getModalidade() {
        return modalidade;
    }

    public void setModalidade(Modalidade modalidade) {
        this.modalidade = modalidade;
    }

    public String getNomeDiaSemana() {
        switch (diaSemana) {
            case 1:
                return "Domingo";
            case 2:
                return "Segunda";
            case 3:
                return "Terça";
            case 4:
                return "Quarta";
            case 5:
                return "Quinta";
            case 6:
                return "Sexta";
            case 7:
                return "Sábado";
            default:
                return "";
        }
    }

    @Override
    public int hashCode() {
        int hash = 7;
        hash = 89 * hash + this.id;
        hash = 89 * hash + this.diaSemana;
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
        final Turma other = (Turma) obj;
        if (this.id != other.id) {
            return false;
        }
        return Objects.equals(this.horario, other.horario);
    }
}
