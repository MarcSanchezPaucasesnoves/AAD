package cat.paucasesnovescifp.spaad.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.IdClass;
import jakarta.persistence.Table;

import java.util.Objects;

@Entity
@Table(name = "especialitats")
@IdClass(EspecialitatPK.class)
public class Especialitat {
    @Id
    private String idCos;
    @Id
    private String idEspecialitat;
    private String descripcio;

    public Especialitat() {
    }

    public Especialitat(String idCos, String idEspecialitat, String descripcio) {
        this.idCos = idCos;
        this.idEspecialitat = idEspecialitat;
        this.descripcio = descripcio;
    }

    public String getIdCos() {
        return idCos;
    }

    public void setIdCos(String idCos) {
        this.idCos = idCos;
    }

    public String getIdEspecialitat() {
        return idEspecialitat;
    }

    public void setIdEspecialitat(String idEspecialitat) {
        this.idEspecialitat = idEspecialitat;
    }

    public String getDescripcio() {
        return descripcio;
    }

    public void setDescripcio(String descripcio) {
        this.descripcio = descripcio;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Especialitat that = (Especialitat) o;
        return Objects.equals(idCos, that.idCos) && Objects.equals(idEspecialitat, that.idEspecialitat) && Objects.equals(descripcio, that.descripcio);
    }

    @Override
    public int hashCode() {
        return Objects.hash(idCos, idEspecialitat, descripcio);
    }

    @Override
    public String toString() {
        return "Especialitat{" +
                "idCos='" + idCos + '\'' +
                ", idEspecialitat='" + idEspecialitat + '\'' +
                ", descripcio='" + descripcio + '\'' +
                '}';
    }
}
