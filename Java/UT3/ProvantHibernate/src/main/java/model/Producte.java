package model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;

import java.util.List;
import java.util.Objects;

@Entity
public class Producte {
    @Id
    private String referencia;
    private String nom;
    private String descripcio;
    @ManyToMany(mappedBy = "productesComprats")
    private List<Usuari> compratPer;

    public Producte() {
    }

    public Producte(String referencia, String nom, String descripcio) {
        this.referencia = referencia;
        this.nom = nom;
        this.descripcio = descripcio;
    }

    public String getReferencia() {
        return referencia;
    }

    public void setReferencia(String referencia) {
        this.referencia = referencia;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getDescripcio() {
        return descripcio;
    }

    public void setDescripcio(String descripcio) {
        this.descripcio = descripcio;
    }

    @Override
    public String toString() {
        return "Producte{" +
                "referencia='" + referencia + '\'' +
                ", nom='" + nom + '\'' +
                ", descripcio='" + descripcio + '\'' +
                '}';
    }

    public List<Usuari> getCompratPer() {
        return compratPer;
    }

    public void setCompratPer(List<Usuari> compratPer) {
        this.compratPer = compratPer;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Producte producte = (Producte) o;
        return Objects.equals(referencia, producte.referencia) && Objects.equals(nom, producte.nom) && Objects.equals(descripcio, producte.descripcio);
    }

    @Override
    public int hashCode() {
        return Objects.hash(referencia, nom, descripcio);
    }
}
