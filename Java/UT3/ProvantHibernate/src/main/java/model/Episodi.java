package model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.IdClass;
import jakarta.persistence.Table;

import java.util.Objects;

@Entity
@Table(name = "CAPITOL")
@IdClass(EpisodiPK.class)
public class Episodi {
    @Id
    private int temporada;
    @Id
    private int numero;
    private String titol;
    private int minuts;

    public Episodi() {
    }

    public Episodi(int temporada, int numero, String titol, int minuts) {
        this.temporada = temporada;
        this.numero = numero;
        this.titol = titol;
        this.minuts = minuts;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Episodi episodi = (Episodi) o;
        return temporada == episodi.temporada && numero == episodi.numero && minuts == episodi.minuts && Objects.equals(titol, episodi.titol);
    }

    @Override
    public int hashCode() {
        return Objects.hash(temporada, numero, titol, minuts);
    }

    @Override
    public String toString() {
        return "Episodi{" +
                "temporada=" + temporada +
                ", numero=" + numero +
                ", titol='" + titol + '\'' +
                ", minuts=" + minuts +
                '}';
    }
}
