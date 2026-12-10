package model;

import jakarta.persistence.Embeddable;

import java.io.Serializable;

@Embeddable
public class CapitolPK implements Serializable {
    private int temporada;
    private int numero;

    public CapitolPK() {
    }

    public CapitolPK(int temporada, int numero) {
        this.temporada = temporada;
        this.numero = numero;
    }

    public int getTemporada() {
        return temporada;
    }

    public void setTemporada(int temporada) {
        this.temporada = temporada;
    }

    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    @Override
    public String toString() {
        return "CapitolPK{" +
                "temporada=" + temporada +
                ", numero=" + numero +
                '}';
    }
}
