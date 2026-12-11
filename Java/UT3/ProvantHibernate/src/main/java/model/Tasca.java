package model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

import java.lang.annotation.ElementType;
import java.util.Objects;

@Entity
public class Tasca {
    @Id
    private char idTasca;
    private String descripcio;
    private int minuts;
    @ManyToOne
    @JoinColumn(name = "usuari", referencedColumnName = "idUsuari")
    private Usuari usuari;

    public Tasca() {
    }

    public Tasca(char idTasca, String descripcio, int minuts, Usuari usuari) {
        this.idTasca = idTasca;
        this.descripcio = descripcio;
        this.minuts = minuts;
        this.usuari = usuari;
    }

    public char getIdTasca() {
        return idTasca;
    }

    public void setIdTasca(char idTasca) {
        this.idTasca = idTasca;
    }

    public String getDescripcio() {
        return descripcio;
    }

    public void setDescripcio(String descripcio) {
        this.descripcio = descripcio;
    }

    public int getMinuts() {
        return minuts;
    }

    public void setMinuts(int minuts) {
        this.minuts = minuts;
    }

    public Usuari getUsuari() {
        return usuari;
    }

    public void setUsuari(Usuari usuari) {
        this.usuari = usuari;
    }


    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Tasca tasca = (Tasca) o;
        return idTasca == tasca.idTasca && minuts == tasca.minuts && Objects.equals(descripcio, tasca.descripcio) && Objects.equals(usuari, tasca.usuari);
    }

    @Override
    public int hashCode() {
        return Objects.hash(idTasca, descripcio, minuts, usuari);
    }

    @Override
    public String toString() {
        return "Tasca{" +
                "idTasca=" + idTasca +
                ", descripcio='" + descripcio + '\'' +
                ", minuts=" + minuts +
                ", usuari=" + usuari +
                '}';
    }
}
