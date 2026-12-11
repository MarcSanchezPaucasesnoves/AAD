package cat.paucasesnovescifp.spaad.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;

import java.util.Objects;

@Entity
@Table(name = "illes")
public class Illa {
    @Id
    private String idIlla;
    private String nomIlla;

    public Illa() {
    }

    public Illa(String idIlla, String nomIlla) {
        this.idIlla = idIlla;
        this.nomIlla = nomIlla;
    }

    public String getIdIlla() {
        return idIlla;
    }

    public void setIdIlla(String idIlla) {
        this.idIlla = idIlla;
    }

    public String getNomIlla() {
        return nomIlla;
    }

    public void setNomIlla(String nomIlla) {
        this.nomIlla = nomIlla;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Illa illa = (Illa) o;
        return Objects.equals(idIlla, illa.idIlla) && Objects.equals(nomIlla, illa.nomIlla);
    }

    @Override
    public int hashCode() {
        return Objects.hash(idIlla, nomIlla);
    }

    @Override
    public String toString() {
        return "Illa{" +
                "idIlla='" + idIlla + '\'' +
                ", nomIlla='" + nomIlla + '\'' +
                '}';
    }
}
