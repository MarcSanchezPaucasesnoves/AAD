package model;

import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;

import java.util.Objects;

@Entity
public class Capitol {
    @EmbeddedId
    private CapitolPK capitolPK;
    private String titol;
    private int minuts;

    public Capitol() {
    }

    public Capitol(CapitolPK capitolPK, String titol, int minuts) {
        this.capitolPK = capitolPK;
        this.titol = titol;
        this.minuts = minuts;
    }

    public CapitolPK getCapitolPK() {
        return capitolPK;
    }

    public void setCapitolPK(CapitolPK capitolPK) {
        this.capitolPK = capitolPK;
    }

    public String getTitol() {
        return titol;
    }

    public void setTitol(String titol) {
        this.titol = titol;
    }

    public int getMinuts() {
        return minuts;
    }

    public void setMinuts(int minuts) {
        this.minuts = minuts;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Capitol capitol = (Capitol) o;
        return minuts == capitol.minuts && Objects.equals(capitolPK, capitol.capitolPK) && Objects.equals(titol, capitol.titol);
    }

    @Override
    public int hashCode() {
        return Objects.hash(capitolPK, titol, minuts);
    }

    @Override
    public String toString() {
        return "Capitol{" +
                "capitolPK=" + capitolPK +
                ", titol='" + titol + '\'' +
                ", minuts=" + minuts +
                '}';
    }
}
