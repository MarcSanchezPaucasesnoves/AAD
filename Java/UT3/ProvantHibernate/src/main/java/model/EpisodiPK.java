package model;

import java.io.Serializable;

public class EpisodiPK implements Serializable {
    private int temporada;
    private int numero;

    public EpisodiPK() {
    }

    public EpisodiPK(int temporada, int numero) {
        this.temporada = temporada;
        this.numero = numero;
    }

    @Override
    public String toString() {
        return "EpisodiPK{" +
                "temporada=" + temporada +
                ", numero=" + numero +
                '}';
    }
}
